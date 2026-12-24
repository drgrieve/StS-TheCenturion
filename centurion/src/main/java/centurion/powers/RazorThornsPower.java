package centurion.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.ThornsPower;

public class RazorThornsPower extends AbstractDefaultPower {

    public static final String POWER_ID = centurion.CenturionMod.makeID(RazorThornsPower.class.getSimpleName());

    public RazorThornsPower(AbstractCreature owner, int amount) {
        this.initializePower(POWER_ID, PowerType.BUFF, owner, amount);
        this.updateDescription();
        this.loadRegion("envenom"); // placeholder: base game icon
    }

    // Same conditions as ThornsPower.onAttacked, so Bleed lands exactly when Thorns hits back.
    @Override
    public int onAttacked(DamageInfo info, int damageAmount) {
        boolean isAttack = info.type != DamageInfo.DamageType.THORNS && info.type != DamageInfo.DamageType.HP_LOSS;
        if (isAttack && info.owner != null && info.owner != this.owner
                && this.owner.hasPower(ThornsPower.POWER_ID) && this.owner.getPower(ThornsPower.POWER_ID).amount > 0) {
            this.flashWithoutSound();
            this.addToTop(new ApplyPowerAction(info.owner, this.owner, new BleedPower(info.owner, this.owner, this.amount), this.amount, true));
        }
        return damageAmount;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }
}
