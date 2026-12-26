package centurion.companions;

import basemod.ReflectionHacks;
import centurion.actions.CompanionAttackAction;
import centurion.powers.CompanionPower;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.esotericsoftware.spine.AnimationState;
import com.megacrit.cardcrawl.actions.IntentFlashAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.helpers.TipHelper;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import java.util.ArrayList;

// An ally that stands behind the player and acts on its own at the end of each turn. CompanionPower owns it.
// It extends AbstractMonster for the base game's sprite, intent and power code, but is never added to the room's
// monsters, so nothing can target it and it has no health.
public abstract class AbstractCompanion extends AbstractMonster {

    private static final float DISTANCE = 190.0F;
    private static final ReflectionHacks.RMethod RENDER_VFX_BEHIND = ReflectionHacks.privateMethod(AbstractMonster.class, "renderIntentVfxBehind", SpriteBatch.class);
    private static final ReflectionHacks.RMethod RENDER_INTENT = ReflectionHacks.privateMethod(AbstractMonster.class, "renderIntent", SpriteBatch.class);
    private static final ReflectionHacks.RMethod RENDER_VFX_AFTER = ReflectionHacks.privateMethod(AbstractMonster.class, "renderIntentVfxAfter", SpriteBatch.class);
    private static final ReflectionHacks.RMethod RENDER_DAMAGE = ReflectionHacks.privateMethod(AbstractMonster.class, "renderDamageRange", SpriteBatch.class);
    private static final ReflectionHacks.RMethod RENDER_NAME = ReflectionHacks.privateMethod(AbstractMonster.class, "renderName", SpriteBatch.class);

    // Companions with loaded sprites, so those of earlier fights can be freed.
    private static final ArrayList<AbstractCompanion> loaded = new ArrayList<>();

    protected final boolean upgraded;
    protected final String[] TEXT; // see the companion powers in DefaultMod-Power-Strings.json
    private final String idleAnimation;
    private int intentDamage = -1;

    // powerId: the text and icon this companion uses. Its strings are the name, a description and the move names and tips.
    protected AbstractCompanion(String powerId, boolean upgraded, float hbX, float hbY, float hbW, float hbH,
                                String spriteFolder, String idleAnimation) {
        super(strings(powerId).NAME, powerId, 1, hbX, hbY, hbW, hbH, null, 0.0F, 0.0F, true);
        this.TEXT = strings(powerId).DESCRIPTIONS;
        this.upgraded = upgraded;
        this.idleAnimation = idleAnimation;
        this.flipHorizontal = true; // monster art faces left

        loaded.removeIf(AbstractCompanion::disposeIfGone);
        loaded.add(this);
        this.isPlayer = true; // skips Preserved Insect and other changes to the size of enemies
        loadAnimation(spriteFolder + "skeleton.atlas", spriteFolder + "skeleton.json", 1.0F);
        this.isPlayer = false;
        AnimationState.TrackEntry e = this.state.setAnimation(0, idleAnimation, true);
        e.setTime(e.getEndTime() * MathUtils.random());

        followPlayer(0);
        showHealthBar(); // fades in the power icons; the bar itself is never drawn
        healthBarUpdatedEvent();
    }

    private static PowerStrings strings(String powerId) {
        return CardCrawlGame.languagePack.getPowerStrings(powerId);
    }

    private static boolean disposeIfGone(AbstractCompanion c) {
        if (AbstractDungeon.player != null) {
            for (AbstractPower p : AbstractDungeon.player.powers) {
                if (p instanceof CompanionPower && ((CompanionPower) p).companion == c) return false;
            }
        }
        c.dispose();
        return true;
    }

    // =============== WHAT EACH COMPANION DEFINES =================

    // Picks the next move with setMove; num is 0 to 99.
    @Override
    protected abstract void getMove(int num);

    // Queues the actions of the current move (nextMove).
    @Override
    public abstract void takeTurn();

    // The tip shown for the current move.
    protected abstract String getMoveTip();

    // =============== TURN =================

    // Called at the start of the player's turn, after enemies have acted.
    public void chooseMove() {
        getMove(AbstractDungeon.cardRandomRng.random(99));
        createIntent();
    }

    // Called at the end of the player's turn.
    public void act() {
        if (AbstractDungeon.getMonsters().areMonstersBasicallyDead()) return;
        addToBot(new IntentFlashAction(this));
        takeTurn();
    }

    protected void attack(AbstractPower debuff, com.megacrit.cardcrawl.actions.AbstractGameAction.AttackEffect effect) {
        addToBot(new CompanionAttackAction(this, getIntentBaseDmg(), debuff, effect));
    }

    // Plays an animation once, then returns to idle.
    protected void playAnimation(String name) {
        this.state.setAnimation(0, name, false);
        this.state.addAnimation(0, idleAnimation, true, 0.0F);
    }

    // =============== INTENT =================

    // The base game works out an intent's damage against the player. Here it is what the companion deals before
    // the target's own powers, because the target is only picked when it attacks.
    @Override
    public void applyPowers() {
        if (getIntentBaseDmg() < 0) return;
        float dmg = getIntentBaseDmg();
        for (AbstractPower p : this.powers) dmg = p.atDamageGive(dmg, DamageInfo.DamageType.NORMAL);
        for (AbstractPower p : this.powers) dmg = p.atDamageFinalGive(dmg, DamageInfo.DamageType.NORMAL);
        this.intentDamage = Math.max(0, MathUtils.floor(dmg));
        ReflectionHacks.setPrivate(this, AbstractMonster.class, "intentDmg", intentDamage);
        ReflectionHacks.setPrivate(this, AbstractMonster.class, "intentImg", getAttackIntent(intentDamage));
    }

    @Override
    public void createIntent() {
        super.createIntent();
        applyPowers();
    }

    protected int getAttackDamage() {
        return this.intentDamage;
    }

    // =============== UPDATE AND RENDER =================

    // index: 0 for the first companion, 1 for the next one and so on.
    public void update(int index) {
        followPlayer(index);
        super.update();
        applyPowers();
        updatePowers();
        this.hb.update();
        this.intentHb.update();
        this.healthHb.update();
    }

    private void followPlayer(int index) {
        AbstractPlayer p = AbstractDungeon.player;
        this.drawX = p.drawX - (DISTANCE + 120.0F * index) * Settings.scale;
        this.drawY = p.drawY + (20.0F + 70.0F * index) * Settings.scale;
    }

    // Attack moves go towards the enemies, on the right.
    @Override
    protected void updateFastAttackAnimation() {
        super.updateFastAttackAnimation();
        this.animX = -this.animX;
    }

    @Override
    protected void updateSlowAttackAnimation() {
        super.updateSlowAttackAnimation();
        this.animX = -this.animX;
    }

    // Same as the base game, without the health bar and with the intent also shown under Runic Dome.
    @Override
    public void render(SpriteBatch sb) {
        if (this.atlas == null) return;
        this.state.update(Gdx.graphics.getDeltaTime());
        this.state.apply(this.skeleton);
        this.skeleton.updateWorldTransform();
        this.skeleton.setPosition(this.drawX + this.animX, this.drawY + this.animY);
        this.skeleton.setColor(this.tint.color);
        this.skeleton.setFlip(this.flipHorizontal, this.flipVertical);
        sb.end();
        CardCrawlGame.psb.begin();
        sr.draw(CardCrawlGame.psb, this.skeleton);
        CardCrawlGame.psb.end();
        sb.begin();
        sb.setBlendFunction(770, 771);

        if (AbstractDungeon.getCurrRoom().phase != AbstractRoom.RoomPhase.COMBAT || AbstractDungeon.player.isDead) return;
        if (!Settings.hideCombatElements) {
            RENDER_VFX_BEHIND.invoke(this, sb);
            RENDER_INTENT.invoke(this, sb);
            RENDER_VFX_AFTER.invoke(this, sb);
            RENDER_DAMAGE.invoke(this, sb);
            renderHealth(sb);
        }
        RENDER_NAME.invoke(this, sb);
        if ((this.hb.hovered || this.intentHb.hovered) && !AbstractDungeon.isScreenUp && !AbstractDungeon.player.isDraggingCard) {
            renderTip(sb);
        }
    }

    // Only the powers: a companion has no health.
    @Override
    public void renderHealth(SpriteBatch sb) {
        float x = this.hb.cX - this.hb.width / 2.0F;
        float y = this.hb.cY - this.hb.height / 2.0F;
        com.badlogic.gdx.graphics.Color color = Settings.CREAM_COLOR.cpy();
        color.a = this.hbAlpha;
        for (int i = 0; i < this.powers.size(); i++) {
            AbstractPower p = this.powers.get(i);
            float slot = 48.0F * i * Settings.scale;
            p.renderIcons(sb, x + slot + 10.0F * Settings.scale, y - 18.0F * Settings.scale, color);
            p.renderAmount(sb, x + slot + 32.0F * Settings.scale, y - 36.0F * Settings.scale, color);
        }
    }

    @Override
    public void renderTip(SpriteBatch sb) {
        this.tips.clear();
        if (this.intentAlphaTarget == 1.0F && this.moveName != null) this.tips.add(new PowerTip(this.moveName, getMoveTip()));
        for (AbstractPower p : this.powers) this.tips.add(new PowerTip(p.name, p.description, p.region48));
        if (this.tips.isEmpty()) return;
        TipHelper.queuePowerTips(this.hb.cX + this.hb.width / 2.0F + TIP_OFFSET_R_X,
                this.hb.cY + TipHelper.calculateAdditionalOffset(this.tips, this.hb.cY), this.tips);
    }

    // Nothing can hurt a companion, but enemies with Thorns do hit back at it.
    @Override
    public void damage(DamageInfo info) {
    }
}
