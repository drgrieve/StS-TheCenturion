package centurion.relics;

import centurion.characters.Centurion;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.relics.AbstractRelic;

public class BronzePauldronRelic extends AbstractCardCountRelic {

    public static final String ID = centurion.CenturionMod.makeID(BronzePauldronRelic.class.getSimpleName());

    public BronzePauldronRelic() {
        super(ID, "BronzePauldronRelic.png", AbstractCard.CardType.SKILL, Centurion.StanceType.SwordShield);
    }

    @Override
    public AbstractRelic makeCopy() {
        return new BronzePauldronRelic();
    }
}
