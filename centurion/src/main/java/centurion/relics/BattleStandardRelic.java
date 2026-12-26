package centurion.relics;

import basemod.abstracts.CustomRelic;
import centurion.util.TextureLoader;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import java.util.HashMap;
import java.util.Map;

import static centurion.CenturionMod.makeRelicOutlinePath;
import static centurion.CenturionMod.makeRelicPath;

// The first Innate card played each turn that costs energy costs 1 less. Innate cards in hand show the lower cost until
// one is played. Cards that are free anyway don't use up the discount.
public class BattleStandardRelic extends CustomRelic {

    public static final String ID = centurion.CenturionMod.makeID(BattleStandardRelic.class.getSimpleName());

    public BattleStandardRelic() {
        super(ID, TextureLoader.getTexture(makeRelicPath("BattleStandardRelic.png")), TextureLoader.getTexture(makeRelicOutlinePath("BattleStandardRelic.png")),
                RelicTier.UNCOMMON, LandingSound.FLAT);
    }

    private boolean active = false;
    // Discounted cards and the cost each was given (AbstractCard compares by identity).
    private final Map<AbstractCard, Integer> discounted = new HashMap<>();

    @Override
    public void atTurnStart() {
        discounted.clear(); // the game resets costs at the end of each turn
        active = true;
        beginLongPulse();
        discountHand();
    }

    // Runs whenever the hand changes, so it also covers cards drawn or added later in the turn.
    @Override
    public void onRefreshHand() {
        discountHand();
    }

    private void discountHand() {
        if (!active) return;
        for (AbstractCard c : AbstractDungeon.player.hand.group) {
            if (!c.isInnate || c.costForTurn <= 0) continue;
            Integer given = discounted.get(c);
            // Skip a card that still has its discount, or whose cost something else changed since.
            if (given != null && c.costForTurn != given + 1) continue;
            c.setCostForTurn(c.costForTurn - 1);
            discounted.put(c, c.costForTurn);
        }
    }

    @Override
    public void onPlayCard(AbstractCard card, AbstractMonster m) {
        if (!active) return;
        Integer given = discounted.get(card);
        if (given == null || card.costForTurn != given || card.freeToPlay() || card.isInAutoplay) return;
        active = false;
        stopPulse();
        flash();
        for (AbstractCard c : discounted.keySet()) {
            if (c != card) removeDiscount(c);
        }
        // The energy for this card is only spent after this hook, so restore its cost later.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                removeDiscount(card);
                this.isDone = true;
            }
        });
    }

    private void removeDiscount(AbstractCard c) {
        Integer given = discounted.get(c);
        if (given == null || c.costForTurn != given) return;
        c.costForTurn = given + 1;
        c.isCostModifiedForTurn = c.costForTurn != c.cost;
    }

    @Override
    public void onVictory() {
        active = false;
        discounted.clear();
        stopPulse();
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }

    @Override
    public AbstractRelic makeCopy() {
        return new BattleStandardRelic();
    }
}
