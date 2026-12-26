package centurion.powers;

import centurion.actions.ChooseCardsAction;
import centurion.cards.CardHasTag;
import centurion.cards.UltimateShield;
import centurion.cards.quest.PunchBag;
import centurion.tags.CustomTags;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.PurgeCardEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;

import java.util.List;
import java.util.function.Consumer;

public class PunchBagPower extends AbstractDefaultPower {

    public static final String POWER_ID = centurion.CenturionMod.makeID(PunchBagPower.class.getSimpleName());

    public PunchBagPower(AbstractCreature owner, int amount) {
        this.initializePower(POWER_ID, PowerType.BUFF, owner, amount);
        this.updateDescription();
        this.loadImages("Quest");
    }

    // Called by PunchBagBlockedDamagePatch.
    public void onDamageBlocked(int blocked) {
        if (this.amount <= 0) return; // already completed, waiting to be removed
        this.flashWithoutSound();
        this.amount = Math.max(0, this.amount - blocked);
        this.updateDescription();

        if (this.amount == 0) {
            ChooseCardsAction choose = new ChooseCardsAction(
                AbstractDungeon.player.masterDeck,
                new CardHasTag(CustomTags.SHIELD),
                1,
                new MyCallback()
            );
            // If Thorns kills the last enemy on this hit, only DAMAGE actions stay in the queue.
            choose.actionType = AbstractGameAction.ActionType.DAMAGE;
            AbstractDungeon.actionManager.addToBottom(choose);
            AbstractDungeon.actionManager.addToBottom(new RemoveSpecificPowerAction(this.owner, this.owner, POWER_ID));
        }
        adjustMasterQuestCard(PunchBag.ID, this.amount);
    }

    public void stackPower(int stackAmount) {
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }

    private static class MyCallback implements Consumer<List<AbstractCard>> {

        @Override
        public void accept(List<AbstractCard> cards) {
            if (cards.isEmpty()) return;

            AbstractPlayer p = AbstractDungeon.player;
            AbstractCard c = cards.get(0);
            AbstractCard reward = new UltimateShield();
            if (c.upgraded) reward.upgrade();

            replaceCombatCopy(c, reward, p.drawPile, p.exhaustPile, p.discardPile, p.hand);

            AbstractDungeon.effectList.add(new PurgeCardEffect(c));
            p.masterDeck.removeCard(c);
            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(reward, Settings.WIDTH / 2.0F, Settings.HEIGHT / 2.0F));
        }

        // Cards in combat are copies of the deck's cards that share their uuid.
        private void replaceCombatCopy(AbstractCard deckCard, AbstractCard reward, CardGroup... piles) {
            for (CardGroup pile : piles) {
                for (AbstractCard c : pile.group) {
                    if (c.uuid.equals(deckCard.uuid)) {
                        pile.removeCard(c);
                        AbstractCard copy = reward.makeSameInstanceOf();
                        if (pile == AbstractDungeon.player.hand) {
                            pile.addToHand(copy);
                            pile.refreshHandLayout();
                            pile.applyPowers();
                        } else {
                            pile.addToRandomSpot(copy);
                        }
                        return;
                    }
                }
            }
        }
    }

}
