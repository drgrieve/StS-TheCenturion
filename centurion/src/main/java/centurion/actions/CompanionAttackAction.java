package centurion.actions;

import centurion.companions.AbstractCompanion;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

// A companion hits a random enemy, and can give that same enemy a debuff.
public class CompanionAttackAction extends AbstractGameAction {

    private final AbstractCompanion companion;
    private final int baseDamage;
    private final AbstractPower debuff;

    // debuff: null for none. Its owner is set here, once the target is known.
    public CompanionAttackAction(AbstractCompanion companion, int baseDamage, AbstractPower debuff, AttackEffect effect) {
        this.companion = companion;
        this.baseDamage = baseDamage;
        this.debuff = debuff;
        this.attackEffect = effect;
        this.actionType = ActionType.DAMAGE;
    }

    @Override
    public void update() {
        this.isDone = true;
        AbstractMonster target = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (target == null) return;
        // Added to the top, so the damage comes first.
        if (debuff != null) {
            debuff.owner = target;
            debuff.updateDescription();
            addToTop(new ApplyPowerAction(target, companion, debuff, debuff.amount));
        }
        DamageInfo info = new DamageInfo(companion, baseDamage, DamageInfo.DamageType.NORMAL);
        info.applyPowers(companion, target);
        addToTop(new DamageAction(target, info, this.attackEffect));
    }
}
