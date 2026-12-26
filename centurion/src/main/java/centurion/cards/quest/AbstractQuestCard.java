package centurion.cards.quest;

import basemod.abstracts.CustomSavable;
import centurion.cards.AbstractDynamicCard;

import java.lang.reflect.Type;

// A Quest counts down over many combats. The deck's card holds what is left in its magic number,
// which the game does not save, so it is saved here.
public abstract class AbstractQuestCard extends AbstractDynamicCard implements CustomSavable<Integer> {

    public AbstractQuestCard(final String id,
                             final String img,
                             final int cost,
                             final CardType type,
                             final CardColor color,
                             final CardRarity rarity,
                             final CardTarget target) {
        super(id, img, cost, type, color, rarity, target);
    }

    @Override
    public void upgrade() {
        if (!upgraded) {
            upgradeName();
            // Never upgrade a nearly finished Quest to 0 or less: it could not be completed any more.
            upgradeMagicNumber(Math.max(UPGRADE_PLUS_MAGIC_NUMBER, 1 - this.baseMagicNumber));
            initializeDescription();
        }
    }

    @Override
    public Integer onSave() {
        return this.baseMagicNumber;
    }

    @Override
    public void onLoad(Integer remaining) {
        if (remaining == null) return; // saved before progress was stored
        this.baseMagicNumber = remaining;
        this.magicNumber = remaining;
    }

    // BaseMod finds the type only on classes that implement CustomSavable directly.
    @Override
    public Type savedType() {
        return Integer.class;
    }

}
