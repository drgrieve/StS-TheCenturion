package centurion.cards.swordshield;

import centurion.cards.AbstractDynamicCard;
import centurion.characters.Centurion;
import centurion.tags.CustomTags;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

import static centurion.CenturionMod.makeCardPath;

// Damage is your current Block plus 1 for each time this card was Enhanced.
public class ShieldBash extends AbstractDynamicCard {

    public static final String ID = centurion.CenturionMod.makeID(ShieldBash.class.getSimpleName());

    private static final CardRarity RARITY = CardRarity.UNCOMMON;
    private static final CardTarget TARGET = CardTarget.ENEMY;
    private static final CardType TYPE = CardType.ATTACK;
    public static final CardColor COLOR = Centurion.Enums.COLOR_GRAY;
    public static final String IMG = makeCardPath("Strike_Centurion.png");

    private static final int COST = 1;

    public ShieldBash() {
        super(ID, IMG, COST, TYPE, COLOR, RARITY, TARGET);
        this.MAGIC_NUMBER = 1;
        this.UPGRADE_PLUS_MAGIC_NUMBER = 1;
        this.setSecondaryValues();
        this.tags.add(CustomTags.SHIELD);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.calculateCardDamage(m);
        AbstractDungeon.actionManager.addToBottom(
                new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        AbstractDungeon.actionManager.addToBottom(
                new ApplyPowerAction(m, p, new WeakPower(m, this.magicNumber, false), this.magicNumber));
        this.showDamage(false);
    }

    @Override
    public void applyPowers() {
        this.setBaseDamageFromBlock();
        super.applyPowers();
        this.showDamage(true);
    }

    @Override
    public void calculateCardDamage(AbstractMonster m) {
        this.setBaseDamageFromBlock();
        super.calculateCardDamage(m);
        this.showDamage(true);
    }

    @Override
    public void onMoveToDiscard() {
        this.showDamage(false);
    }

    private void setBaseDamageFromBlock() {
        this.baseDamage = AbstractDungeon.player.currentBlock + this.enhanceCount;
    }

    private void showDamage(boolean show) {
        this.rawDescription = cardStrings.DESCRIPTION + (show ? cardStrings.EXTENDED_DESCRIPTION[0] : "");
        this.initializeDescription();
    }

    @Override
    public boolean canEnhance() {
        return true;
    }

    @Override
    public AbstractCard makeStatEquivalentCopy() {
        ShieldBash copy = (ShieldBash) super.makeStatEquivalentCopy();
        copy.enhanceCount = this.enhanceCount;
        return copy;
    }

    @Override
    public void upgrade() {
        this.defaultUpgrade();
    }

    @Override
    public AbstractCard makeCopy()
    {
        return new ShieldBash();
    }

}
