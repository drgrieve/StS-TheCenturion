package centurion.cards.skill;

import centurion.cards.AbstractDynamicCard;
import basemod.patches.com.megacrit.cardcrawl.cards.AbstractCard.MultiCardPreview;
import centurion.cards.attack.Reap;
import centurion.characters.Centurion;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

public class ReapAndSow extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(ReapAndSow.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.RARE;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.SKILL;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath(makeImageName(TYPE, ReapAndSow.class.getSimpleName()));

    private static final int COST = 0;

    public ReapAndSow() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.setSecondaryValues();
        this.exhaust = true;
        // true = side by side; stacked vertically the second preview runs off the bottom of the screen in hand
        MultiCardPreview.add(this, true, new Reap(), new Sow());
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractCard c = new Reap();
        if (this.upgraded) c.upgrade();
        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInHandAction(c, 1, false));
        c = new Sow();
        if (this.upgraded) c.upgrade();
        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInHandAction(c, 1, false));
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) MultiCardPreview.multiCardPreview.get(this).forEach(AbstractCard::upgrade);
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy()
    {
        return new ReapAndSow();
    }}
