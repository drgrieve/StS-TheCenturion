package centurion.cards.companion;

import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import centurion.companions.Mystic;
import centurion.powers.CompanionPower;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

// The numbers are in centurion.companions.Mystic and, for the card text, in DefaultMod-Card-Strings.json.
public class RecruitMystic extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(RecruitMystic.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.POWER;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath("Power.png");

    private static final int COST = 0;

    public RecruitMystic() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.setSecondaryValues();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new CompanionPower(p, new Mystic(this.upgraded), "Mystic")));
    }

    @Override
    public void upgrade() {
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy() {
        return new RecruitMystic();
    }
}
