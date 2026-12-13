package centurion.cards.attack;

import centurion.CenturionMod;
import centurion.actions.GainRazorAfterCardAction;
import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static centurion.CenturionMod.makeCardPath;

// Sets up Razor for the next Attack: the Razor arrives after this card's own Razor countdown.
public class FollowThrough extends AbstractDynamicCard {

    public static final String ID = CenturionMod.makeID(FollowThrough.class.getSimpleName());
    public static final String IMG = makeCardPath("Strike_Centurion.png"); // placeholder art

    private static final CardRarity RARITY = CardRarity.COMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;
    private static final CardType TYPE = CardType.ATTACK;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;

    private static final int COST = 1;

    public FollowThrough() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.DAMAGE = 8;
        this.UPGRADE_PLUS_DMG = 3;
        this.MAGIC_NUMBER = 1;
        this.setSecondaryValues();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn),
            AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        addToBot(new GainRazorAfterCardAction(p, this.magicNumber));
    }

    @Override
    public void upgrade() {
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy() {
        return new FollowThrough();
    }
}
