package centurion.powers;

import centurion.companions.AbstractCompanion;
import com.megacrit.cardcrawl.core.AbstractCreature;

// Keeps a companion in the fight. The Centurion class updates and draws it.
public class CompanionPower extends AbstractDefaultPower {

    private static int nextInstance = 0;

    public final AbstractCompanion companion;

    // Each companion class has its own power strings, which are also its name.
    public CompanionPower(AbstractCreature owner, AbstractCompanion companion, String imageName) {
        this.initializePower(companion.id, PowerType.BUFF, owner, -1);
        this.ID += nextInstance++; // a second companion joins the first instead of stacking
        this.companion = companion;
        this.updateDescription();
        loadImages(imageName);
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }

    @Override
    public void onInitialApplication() {
        companion.chooseMove();
    }

    @Override
    public void atStartOfTurn() {
        companion.chooseMove();
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        companion.act();
    }
}
