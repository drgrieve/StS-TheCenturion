package centurion.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;

// Called from patches.ArtifactTriggerPatch when the owner's Artifact blocks a debuff.
public class WardingRunePower extends AbstractDefaultPower {

    public static final String POWER_ID = centurion.CenturionMod.makeID(WardingRunePower.class.getSimpleName());

    public WardingRunePower(AbstractCreature owner, int amount) {
        this.initializePower(POWER_ID, PowerType.BUFF, owner, amount);
        this.updateDescription();
        this.loadRegion("flameBarrier"); // placeholder: base game icon
    }

    public void onArtifactTriggered() {
        this.flash();
        this.addToBot(new GainBlockAction(this.owner, this.owner, this.amount));
        this.addToBot(new DamageAllEnemiesAction(this.owner, DamageInfo.createDamageMatrix(this.amount, true),
                DamageInfo.DamageType.THORNS, AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
    }
}
