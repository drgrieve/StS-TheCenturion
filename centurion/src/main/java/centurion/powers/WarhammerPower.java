package centurion.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

// amount = bonus percent. The bonus itself is applied in patches.WarhammerDecrementBlockPatch,
// because the target's Block is already gone by the time normal power damage hooks run.
public class WarhammerPower extends AbstractDefaultPower implements CloneablePowerInterface {

    public static final String POWER_ID = centurion.CenturionMod.makeID(WarhammerPower.class.getSimpleName());

    public WarhammerPower(AbstractCreature owner, int bonusPercent) {
        this.initializePower(POWER_ID, PowerType.BUFF, owner, bonusPercent);
        this.updateDescription();
        this.loadImages();
    }

    // Bonus damage for one hit: a share of the hit, but never more than the target's Block,
    // so the bonus only ever removes Block and never adds HP damage.
    public int bonusAgainst(AbstractCreature target, int damageAmount) {
        if (damageAmount <= 0 || target.currentBlock <= 0) return 0;
        int bonus = damageAmount * this.amount / 100;
        return Math.min(bonus, target.currentBlock);
    }

    public void onBonusApplied() {
        this.flashWithoutSound();
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }

    @Override
    public AbstractPower makeCopy() {
        return new WarhammerPower(owner, this.amount);
    }
}
