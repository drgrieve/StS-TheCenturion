package centurion.companions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;

// Alternates between charging and a blast. The charge is kept for the rest of the fight.
public class Wizard extends AbstractCompanion {

    public static final String POWER_ID = centurion.CenturionMod.makeID("WizardPower");

    private static final byte CHARGE = 1;
    private static final byte BLAST = 2;

    private final int chargeAmount;
    private int blastDamage = 10;

    public Wizard(boolean upgraded) {
        super(POWER_ID, upgraded, -40.0F, -5.0F, 130.0F, 180.0F, "images/monsters/theBottom/wizardGremlin/", "animation");
        this.chargeAmount = upgraded ? 4 : 2;
    }

    @Override
    protected void getMove(int num) {
        if (lastMove(CHARGE)) setMove(TEXT[2], BLAST, Intent.ATTACK, blastDamage);
        else setMove(TEXT[1], CHARGE, Intent.BUFF);
    }

    @Override
    public void takeTurn() {
        addToBot(new SFXAction("VO_GREMLINDOPEY_1A"));
        if (this.nextMove == BLAST) {
            addToBot(new AnimateSlowAttackAction(this));
            attack(null, AbstractGameAction.AttackEffect.FIRE);
        } else {
            useHopAnimation();
            blastDamage += chargeAmount;
        }
    }

    @Override
    protected String getMoveTip() {
        if (this.nextMove == BLAST) return TEXT[3] + getAttackDamage() + TEXT[4];
        return TEXT[5] + chargeAmount + TEXT[6] + blastDamage + TEXT[7];
    }
}
