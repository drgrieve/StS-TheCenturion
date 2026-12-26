package centurion.companions;

import basemod.ReflectionHacks;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.FastShakeAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

// Repeats Debilitate, Drain, Zap.
public class Chosen extends AbstractCompanion {

    public static final String POWER_ID = centurion.CenturionMod.makeID("ChosenPower");

    private static final byte DEBILITATE = 1;
    private static final byte DRAIN = 2;
    private static final byte ZAP = 3;
    private static final int VULNERABLE = 1;

    private final int debilitateDamage;
    private final int weak;
    private final int zapDamage;

    public Chosen(boolean upgraded) {
        super(POWER_ID, upgraded, -5.0F, -10.0F, 200.0F, 280.0F, "images/monsters/theCity/chosen/", "Idle");
        this.stateData.setMix("Attack", "Idle", 0.2F);
        this.state.setTimeScale(0.8F);
        this.debilitateDamage = upgraded ? 6 : 4;
        this.weak = upgraded ? 2 : 1;
        this.zapDamage = upgraded ? 12 : 8;
    }

    @Override
    protected void getMove(int num) {
        if (lastMove(DEBILITATE)) setMove(TEXT[2], DRAIN, Intent.DEBUFF);
        else if (lastMove(DRAIN)) setMove(TEXT[3], ZAP, Intent.ATTACK, zapDamage);
        else setMove(TEXT[1], DEBILITATE, Intent.ATTACK_DEBUFF, debilitateDamage);
    }

    @Override
    public void takeTurn() {
        switch (this.nextMove) {
            case DEBILITATE:
                addToBot(new AnimateSlowAttackAction(this));
                VulnerablePower vulnerable = new VulnerablePower(null, VULNERABLE, false);
                // Debuffs tick down after the enemies' turn. Skip the first tick, or it would be gone before the player's turn.
                ReflectionHacks.setPrivate(vulnerable, VulnerablePower.class, "justApplied", true);
                attack(vulnerable, AbstractGameAction.AttackEffect.SLASH_HEAVY);
                break;
            case DRAIN:
                playAnimation("Attack");
                for (AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                    if (!m.isDeadOrEscaped()) addToBot(new ApplyPowerAction(m, this, new WeakPower(m, weak, false), weak, true));
                }
                break;
            default:
                addToBot(new FastShakeAction(this, 0.3F, 0.5F));
                attack(null, AbstractGameAction.AttackEffect.FIRE);
        }
    }

    @Override
    protected String getMoveTip() {
        switch (this.nextMove) {
            case DEBILITATE: return TEXT[4] + getAttackDamage() + TEXT[5] + VULNERABLE + TEXT[6];
            case DRAIN: return TEXT[7] + weak + TEXT[8];
            default: return TEXT[4] + getAttackDamage() + TEXT[9];
        }
    }
}
