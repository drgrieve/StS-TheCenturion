package centurion.relics;

import centurion.characters.Centurion;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.relics.AbstractRelic;

public class IronGreavesRelic extends AbstractCardCountRelic {

    public static final String ID = centurion.CenturionMod.makeID(IronGreavesRelic.class.getSimpleName());

    public IronGreavesRelic() {
        super(ID, "IronGreavesRelic.png", AbstractCard.CardType.ATTACK, Centurion.StanceType.DualWield);
    }

    @Override
    public AbstractRelic makeCopy() {
        return new IronGreavesRelic();
    }
}
