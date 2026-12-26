package centurion.companions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.WeakPower;

import java.util.ArrayList;

// Picks a random move, but never the same one three times in a row.
public class Mystic extends AbstractCompanion {

    public static final String POWER_ID = centurion.CenturionMod.makeID("MysticPower");

    private static final byte HEAL = 1;
    private static final byte BUFF = 2;
    private static final byte ATTACK = 3;
    private static final int WEAK = 1;

    private final int strength;
    private final int attackDamage;
    private int heal; // 1 less each time, like Regen

    public Mystic(boolean upgraded) {
        super(POWER_ID, upgraded, 0.0F, -20.0F, 230.0F, 250.0F, "images/monsters/theCity/healer/", "Idle");
        this.stateData.setMix("Attack", "Idle", 0.2F);
        this.state.setTimeScale(0.8F);
        this.heal = upgraded ? 5 : 4;
        this.strength = upgraded ? 2 : 1;
        this.attackDamage = upgraded ? 6 : 4;
    }

    @Override
    protected void getMove(int num) {
        AbstractPlayer p = AbstractDungeon.player;
        ArrayList<Byte> moves = new ArrayList<>();
        if (heal > 0 && p.currentHealth < p.maxHealth) moves.add(HEAL);
        moves.add(BUFF);
        moves.add(ATTACK);
        moves.removeIf(this::lastTwoMoves);

        byte move = moves.get(num * moves.size() / 100);
        if (move == ATTACK) setMove(TEXT[3], move, Intent.ATTACK_DEBUFF, attackDamage);
        else setMove(move == HEAL ? TEXT[1] : TEXT[2], move, Intent.BUFF);
    }

    @Override
    public void takeTurn() {
        AbstractPlayer p = AbstractDungeon.player;
        addToBot(new SFXAction("VO_HEALER_1A"));
        if (this.nextMove == ATTACK) {
            addToBot(new AnimateSlowAttackAction(this));
            attack(new WeakPower(null, WEAK, false), AbstractGameAction.AttackEffect.SLASH_DIAGONAL);
            return;
        }
        playAnimation("Attack"); // raises the staff
        if (this.nextMove == HEAL) {
            addToBot(new HealAction(p, this, heal));
            heal--;
        } else {
            addToBot(new ApplyPowerAction(p, this, new StrengthPower(p, strength), strength));
            addToBot(new ApplyPowerAction(this, this, new StrengthPower(this, strength), strength));
        }
    }

    @Override
    protected String getMoveTip() {
        switch (this.nextMove) {
            case HEAL: return TEXT[4] + heal + TEXT[5];
            case BUFF: return TEXT[6] + strength + TEXT[7];
            default: return TEXT[8] + getAttackDamage() + TEXT[9] + WEAK + TEXT[10];
        }
    }
}
