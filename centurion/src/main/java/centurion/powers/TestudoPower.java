package centurion.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

// The Block rule itself is in patches.TestudoBlockPatch. A second copy adds nothing.
public class TestudoPower extends AbstractDefaultPower {

    public static final String POWER_ID = centurion.CenturionMod.makeID(TestudoPower.class.getSimpleName());

    public TestudoPower(AbstractCreature owner) {
        this.initializePower(POWER_ID, PowerType.BUFF, owner, -1);
        this.updateDescription();
        this.loadRegion("barricade"); // placeholder: base game icon
    }

    @Override
    public void stackPower(int stackAmount) {
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
