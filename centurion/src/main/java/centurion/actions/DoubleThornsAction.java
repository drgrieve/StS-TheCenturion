package centurion.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.ThornsPower;

// Reads Thorns when it resolves, so Thorns still queued from an earlier card is counted.
public class DoubleThornsAction extends AbstractGameAction {

    public DoubleThornsAction(AbstractCreature owner) {
        this.target = owner;
        this.actionType = ActionType.POWER;
    }

    @Override
    public void update() {
        AbstractPower thorns = this.target.getPower(ThornsPower.POWER_ID);
        if (thorns != null && thorns.amount > 0) {
            this.addToTop(new ApplyPowerAction(this.target, this.target, new ThornsPower(this.target, thorns.amount), thorns.amount));
        }
        this.isDone = true;
    }
}
