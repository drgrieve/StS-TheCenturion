package centurion.cards.twohanded;

import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import centurion.powers.WarhammerPower;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

// Two-Handed weapon: Attacks deal bonus damage to an enemy's Block (see WarhammerPower).
public class Warhammer extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(Warhammer.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.POWER;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath(makeImageName(TYPE, Warhammer.class.getSimpleName()));

    private static final int COST = 0;
    private static final int BONUS_PERCENT = 50;
    private static final int UPGRADE_PLUS_BONUS_PERCENT = 50;

    public Warhammer() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.MAGIC_NUMBER = BONUS_PERCENT;
        this.UPGRADE_PLUS_MAGIC_NUMBER = UPGRADE_PLUS_BONUS_PERCENT;
        this.setSecondaryValues();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new WarhammerPower(p, this.magicNumber), this.magicNumber));
    }

    @Override
    public void upgrade() {
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy()
    {
        return new Warhammer();
    }

}
