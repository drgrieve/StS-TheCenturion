package centurion.cards.companion;

import centurion.actions.DiscoverAction;
import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

public class Recruit extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(Recruit.class.getSimpleName());
    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.SKILL;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath("Skill.png");

    private static final int COST = 1;

    public Recruit() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.setSecondaryValues();
        this.isInnate = true;
        this.purgeOnUse = true;
        this.setCyclingPreviews(new RecruitMystic(), new RecruitWizard(), new RecruitChosen());
    }

    // Actions the card should do.
    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        CardGroup cards = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        cards.addToTop(new RecruitMystic());
        cards.addToTop(new RecruitWizard());
        cards.addToTop(new RecruitChosen());
        AbstractDungeon.actionManager.addToBottom(
                new DiscoverAction(cards, cardStrings.EXTENDED_DESCRIPTION[0], this.upgraded ? DiscoverAction.CardOption.UPGRADE : DiscoverAction.CardOption.NONE));
    }

    // Upgraded stats.
    @Override
    public void upgrade() {
        if (!this.upgraded) this.upgradeCyclingPreviews();
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy()
    {
        return new Recruit();
    }
}
