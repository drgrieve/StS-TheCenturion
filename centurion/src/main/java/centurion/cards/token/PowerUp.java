package centurion.cards.token;

import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import com.evacipated.cardcrawl.mod.stslib.fields.cards.AbstractCard.FleetingField;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.GetAllInBattleInstances;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.UpgradeShineEffect;
import com.megacrit.cardcrawl.vfx.campfire.CampfireSmithEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;

import java.util.Iterator;

import static centurion.CenturionMod.makeCardPath;

public class PowerUp extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(PowerUp.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.SPECIAL;
    private static final CardTarget TARGET = CardTarget.SELF;
    private static final CardType TYPE = CardType.SKILL;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath(makeImageName(TYPE, PowerUp.class.getSimpleName()));

    private static final int COST = 0;

    public PowerUp() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.setSecondaryValues();
        this.isInnate = true;
        FleetingField.fleeting.set(this, true);
    }

    // Actions the card should do.
    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        CardGroup cards = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        Iterator<AbstractCard> iterator = p.masterDeck.group.iterator();
        while(iterator.hasNext()) {
            AbstractCard c = (AbstractCard)iterator.next();
            // canUpgrade() also covers cards that upgrade more than once; skip this Power Up itself
            if (c.canUpgrade() && !c.uuid.equals(this.uuid)) cards.addToTop(c);
        }
        if (!cards.isEmpty()) {
            AbstractCard c;
            if (this.upgraded) {
                c = cards.getRandomCard(false, CardRarity.RARE);
                if (c == null) c = cards.getRandomCard(false, CardRarity.UNCOMMON);
                if (c == null) c = cards.getRandomCard(false, CardRarity.COMMON);
                if (c == null) c = cards.getRandomCard(false, CardRarity.SPECIAL);
                if (c == null) c = cards.getRandomCard(false, CardRarity.BASIC);
            } else {
                c = cards.getRandomCard(false);
            }
            c.upgrade();
            // Also upgrade this combat's copies (hand, draw, discard), which share the master card's uuid.
            for (AbstractCard inBattle : GetAllInBattleInstances.get(c.uuid)) {
                if (!inBattle.canUpgrade()) continue; // already upgraded this combat (e.g. Armaments)
                inBattle.upgrade();
                inBattle.applyPowers();
            }

            AbstractDungeon.effectsQueue.add(new UpgradeShineEffect((float) Settings.WIDTH / 2.0F, (float)Settings.HEIGHT / 2.0F));
            AbstractDungeon.player.bottledCardUpgradeCheck(c);
            AbstractDungeon.effectsQueue.add(new ShowCardBrieflyEffect(c.makeStatEquivalentCopy()));
        }
    }

    @Override
    public void upgrade() { this.defaultUpgrade(); }

    @Override
    public AbstractCard makeCopy()
    {
        return new PowerUp();
    }

}