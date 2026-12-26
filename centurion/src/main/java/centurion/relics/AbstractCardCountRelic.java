package centurion.relics;

import basemod.abstracts.CustomRelic;
import centurion.characters.Centurion;
import centurion.util.TextureLoader;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static centurion.CenturionMod.makeRelicOutlinePath;
import static centurion.CenturionMod.makeRelicPath;

// Draws a card for every 7th card of one type. Like Ink Bottle, the count carries over between turns and combats.
public abstract class AbstractCardCountRelic extends CustomRelic {

    private static final int COUNT = 7;

    private final AbstractCard.CardType cardType;
    private final Centurion.StanceType stance;

    public AbstractCardCountRelic(String id, String imageName, AbstractCard.CardType cardType, Centurion.StanceType stance) {
        super(id, TextureLoader.getTexture(makeRelicPath(imageName)), TextureLoader.getTexture(makeRelicOutlinePath(imageName)),
                RelicTier.COMMON, LandingSound.CLINK);
        this.cardType = cardType;
        this.stance = stance;
        this.counter = 0;
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        if (card.type != cardType) return;
        this.counter++;
        if (this.counter >= COUNT) {
            this.counter = 0;
            stopPulse();
            flash();
            addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
            addToBot(new DrawCardAction(1));
        } else {
            pulseWhenNext();
        }
    }

    @Override
    public void atBattleStart() {
        pulseWhenNext();
    }

    @Override
    public void onVictory() {
        stopPulse();
    }

    private void pulseWhenNext() {
        if (this.counter == COUNT - 1) beginLongPulse();
    }

    @Override
    public boolean canSpawn() {
        return Centurion.playerHasStance(stance);
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + COUNT + DESCRIPTIONS[1];
    }
}
