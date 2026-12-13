package centurion.actions;

import centurion.powers.RazorPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

// Gain Razor after the card that queued this has finished.
// RazorPower loses 1 in onAfterUseCard, which runs in the card's UseCardAction. The game queues
// that UseCardAction right after card.use(), so queueing the Razor gain from here puts it behind
// it: the countdown happens first and the full amount carries over to the next Attack.
public class GainRazorAfterCardAction extends AbstractGameAction {

    public GainRazorAfterCardAction(AbstractCreature target, int amount) {
        this.target = target;
        this.source = target;
        this.amount = amount;
        this.actionType = ActionType.POWER;
    }

    @Override
    public void update() {
        AbstractDungeon.actionManager.addToBottom(
            new ApplyPowerAction(target, source, new RazorPower(target, amount), amount));
        this.isDone = true;
    }
}
