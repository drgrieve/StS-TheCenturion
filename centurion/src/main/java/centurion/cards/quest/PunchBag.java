package centurion.cards.quest;

import centurion.cards.UltimateShield;
import centurion.characters.Centurion;
import centurion.powers.PunchBagPower;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

public class PunchBag extends AbstractQuestCard {

    public static final String ID = centurion.CenturionMod.makeID(PunchBag.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.POWER;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;

    private static final int COST = 0;

    public static final String IMG = makeCardPath(makeImageName(TYPE, PunchBag.class.getSimpleName()));

    public PunchBag() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.MAGIC_NUMBER = 750;
        this.UPGRADE_PLUS_MAGIC_NUMBER = -250;
        this.setSecondaryValues();
        this.isInnate = true;
        this.cardsToPreview = new UltimateShield();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new PunchBagPower(p, this.baseMagicNumber), this.baseMagicNumber));
    }

    @Override
    public AbstractCard makeCopy()
    {
        return new PunchBag();
    }

}