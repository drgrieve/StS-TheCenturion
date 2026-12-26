package centurion.characters;

import basemod.abstracts.CustomPlayer;
import basemod.animations.SpineAnimation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import centurion.cards.attack.Strike_Centurion;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.MathUtils;
import com.esotericsoftware.spine.AnimationState;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.rooms.RestRoom;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import centurion.cards.skill.*;
import centurion.cards.twohanded.*;
import centurion.cards.dualwield.*;
import centurion.cards.swordshield.*;
import centurion.companions.AbstractCompanion;
import centurion.powers.CompanionPower;
import centurion.relics.IronHelmRelic;

import java.util.ArrayList;

import static centurion.CenturionMod.*;
import static centurion.characters.Centurion.Enums.COLOR_GRAY;

//Wiki-page https://github.com/daviscook477/BaseMod/wiki/Custom-Characters
//and https://github.com/daviscook477/BaseMod/wiki/Migrating-to-5.0
//All text (starting description and loadout, anything labeled TEXT[]) can be found in DefaultMod-character-Strings.json in the resources

public class Centurion extends CustomPlayer {
    public static final Logger logger = LogManager.getLogger(centurion.CenturionMod.class.getName());

    // =============== CHARACTER ENUMERATORS =================
    // These are enums for your Characters color (both general color and for the card library) as well as
    // an enum for the name of the player class - IRONCLAD, THE_SILENT, DEFECT, YOUR_CLASS ...
    // These are all necessary for creating a character. If you want to find out where and how exactly they are used
    // in the basegame (for fun and education) Ctrl+click on the PlayerClass, CardColor and/or LibraryType below and go down the
    // Ctrl+click rabbit hole

    public static class Enums {
        @SpireEnum
        public static AbstractPlayer.PlayerClass CENTURION;
        @SpireEnum(name = "DEFAULT_GRAY_COLOR") // These two HAVE to have the same absolutely identical name.
        public static AbstractCard.CardColor COLOR_GRAY;
        @SpireEnum(name = "DEFAULT_GRAY_COLOR") @SuppressWarnings("unused")
        public static CardLibrary.LibraryType LIBRARY_COLOR;
    }

    // =============== CHARACTER ENUMERATORS  =================


    // =============== BASE STATS =================

    public static final int ENERGY_PER_TURN = 3;
    public static final int STARTING_HP = 65;
    public static final int MAX_HP = 65;
    public static final int STARTING_GOLD = 99;
    public static final int CARD_DRAW = 5;
    public static final int ORB_SLOTS = 0;

    // =============== /BASE STATS/ =================


    // =============== STRINGS =================

    private static final String ID = makeID("DefaultCharacter");
    private static final CharacterStrings characterStrings = CardCrawlGame.languagePack.getCharacterString(ID);
    private static final String[] NAMES = characterStrings.NAMES;
    private static final String[] TEXT = characterStrings.TEXT;

    // =============== /STRINGS/ =================


    // =============== TEXTURES OF BIG ENERGY ORB ===============

    public static final String[] orbTextures = {
            "centurionResources/images/char/centurion/orb/layer1.png",
            "centurionResources/images/char/centurion/orb/layer2.png",
            "centurionResources/images/char/centurion/orb/layer3.png",
            "centurionResources/images/char/centurion/orb/layer4.png",
            "centurionResources/images/char/centurion/orb/layer5.png",
            "centurionResources/images/char/centurion/orb/layer6.png",
            "centurionResources/images/char/centurion/orb/layer1d.png",
            "centurionResources/images/char/centurion/orb/layer2d.png",
            "centurionResources/images/char/centurion/orb/layer3d.png",
            "centurionResources/images/char/centurion/orb/layer4d.png",
            "centurionResources/images/char/centurion/orb/layer5d.png",};

    // =============== /TEXTURES OF BIG ENERGY ORB/ ===============

    // =============== CHARACTER CLASS START =================

    public Centurion(String name, PlayerClass setClass) {
        super(name, setClass, orbTextures,
                "centurionResources/images/char/centurion/orb/vfx.png", null,
                // SpineAnimation (type NONE) makes CustomPlayer fall through to AbstractPlayer.renderPlayerImage,
                // which draws the Spine skeleton loaded below. A SpriterAnimation here would be drawn instead of it.
                new SpineAnimation(CENTURION_SKELETON_ATLAS, CENTURION_SKELETON_JSON, 1.0f));


        // =============== TEXTURES, ENERGY, LOADOUT =================  

        initializeClass(null, // required call to load textures and setup energy/loadout.
                // I left these in DefaultMod.java (Ctrl+click them to see where they are, Ctrl+hover to see what they read.)
                CENTURION_SHOULDER_1, // campfire pose
                CENTURION_SHOULDER_2, // another campfire pose
                CENTURION_CORPSE, // dead corpse
                getLoadout(), 20.0F, -10.0F, 220.0F, 290.0F, new EnergyManager(ENERGY_PER_TURN)); // energy manager

        // =============== /TEXTURES, ENERGY, LOADOUT/ =================


        // =============== ANIMATIONS =================  

        loadAnimation(
                CENTURION_SKELETON_ATLAS,
                CENTURION_SKELETON_JSON,
                1.0f);
        stateData.setMix("Hit", "Idle", 0.2f);
        stateData.setMix("Attack", "Idle", 0.2f);
        AnimationState.TrackEntry e = state.setAnimation(0, "Idle", true);
        e.setTime(e.getEndTime() * MathUtils.random());

        // =============== /ANIMATIONS/ =================


        // =============== TEXT BUBBLE LOCATION =================

        dialogX = (drawX + 0.0F * Settings.scale); // set location for text bubbles
        dialogY = (drawY + 220.0F * Settings.scale); // you can just copy these values

        // =============== /TEXT BUBBLE LOCATION/ =================

    }

    // =============== /CHARACTER CLASS END/ =================

    // The Centurion skeleton is monster art, drawn facing left. Invert the flip only while drawing so the
    // player faces right, and so fights that turn the player around (Spire Shield/Spear) still work.
    @Override
    public void renderPlayerImage(SpriteBatch sb) {
        flipHorizontal = !flipHorizontal;
        super.renderPlayerImage(sb);
        flipHorizontal = !flipHorizontal;
    }

    // Companions stand behind the player, so they are drawn first.
    @Override
    public void render(SpriteBatch sb) {
        if (!(AbstractDungeon.getCurrRoom() instanceof RestRoom)) {
            for (AbstractCompanion c : getCompanions()) c.render(sb);
        }
        super.render(sb);
    }

    @Override
    public void update() {
        super.update();
        int index = 0;
        for (AbstractCompanion c : getCompanions()) c.update(index++);
    }

    private ArrayList<AbstractCompanion> getCompanions() {
        ArrayList<AbstractCompanion> companions = new ArrayList<>();
        for (AbstractPower p : this.powers) {
            if (p instanceof CompanionPower) companions.add(((CompanionPower) p).companion);
        }
        return companions;
    }

    // Same reaction as the monster version: play "Hit" when struck by something other than thorns.
    @Override
    public void damage(DamageInfo info) {
        super.damage(info);
        if (info.owner != null && info.type != DamageInfo.DamageType.THORNS && info.output > 0) {
            state.setAnimation(0, "Hit", false);
            state.addAnimation(0, "Idle", true, 0.0F);
        }
    }

    @Override
    public void useCard(AbstractCard c, AbstractMonster monster, int energyOnUse) {
        if (c.type == AbstractCard.CardType.ATTACK) {
            state.setAnimation(0, "Attack", false);
            state.addAnimation(0, "Idle", true, 0.0F);
        }
        super.useCard(c, monster, energyOnUse);
    }

    // Starting description and loadout
    @Override
    public CharSelectInfo getLoadout() {
        return new CharSelectInfo(NAMES[0], TEXT[0],
                STARTING_HP, MAX_HP, ORB_SLOTS, STARTING_GOLD, CARD_DRAW, this, getStartingRelics(),
                getStartingDeck(), false);
    }

    // Starting Deck
    @Override
    public ArrayList<String> getStartingDeck() {
        ArrayList<String> retVal = new ArrayList<>();

        logger.info("Begin loading starter Deck Strings");

        retVal.add(Strike_Centurion.ID);
        retVal.add(Strike_Centurion.ID);
        retVal.add(Strike_Centurion.ID);
        retVal.add(Strike_Centurion.ID);

        retVal.add(Shield.ID);
        retVal.add(Shield.ID);
        retVal.add(Shield.ID);
        retVal.add(Shield.ID);

        retVal.add(OpeningManeuver.ID);
        retVal.add(SharpenBlade.ID);

        return retVal;
    }

    // Starting Relics	
    public ArrayList<String> getStartingRelics() {
        ArrayList<String> retVal = new ArrayList<>();

        retVal.add(IronHelmRelic.ID);

        UnlockTracker.markRelicAsSeen(IronHelmRelic.ID);

        return retVal;
    }

    // Chance for each reward card to become a stance card of the same rarity.
    private static final float STANCE_CARD_CHANCE = 0.25F;

    public AbstractCard modifyCardReward(AbstractCard card, CardGroup stanceCards) {
        StanceType stance = getStanceType();

        logger.info(("Current stance:" + stance));
        if (stance == StanceType.None) return card;

        Float nextFloat = AbstractDungeon.cardRng.random();
        logger.info("Stance rng:" + nextFloat);
        if (nextFloat < STANCE_CARD_CHANCE) {
            AbstractCard replacementCard = getStanceReplacementCard(card, stanceCards);
            if (replacementCard != null) {
                logger.info("Card to replace:" + card.cardID);
                logger.info("Replacement card:" + replacementCard.cardID);
                return replacementCard;
            }
        }
        return card;
    }

    private AbstractCard getStanceReplacementCard(AbstractCard card, CardGroup stanceCards) {
        AbstractCard replacementCard = stanceCards.getRandomCard(true, card.rarity);
        if (replacementCard != null) {
            stanceCards.removeCard(replacementCard); //Prevent duplicates
            if (card.upgraded) replacementCard.upgrade();
        }
        return replacementCard;
    }

    public static ArrayList<AbstractCard> twoHandedPool() {
        ArrayList<AbstractCard> cards = new ArrayList<>();
        cards.add(new KnockBack());

        cards.add(new HeavyBlow());
        return cards;
    }

    public static ArrayList<AbstractCard> dualWieldPool() {
        ArrayList<AbstractCard> cards = new ArrayList<>();
        cards.add(new Caution());
        cards.add(new Sequel());
        cards.add(new Feint());
        cards.add(new Probe());

        cards.add(new Patience());
        cards.add(new SlashAndParry());
        cards.add(new Quicksilver());
        cards.add(new MurderAllTheThings());

        cards.add(new BladeWork());
        cards.add(new BladeStorm());
        cards.add(new WindForm());
        return cards;
    }

    public static ArrayList<AbstractCard> swordShieldPool() {
        ArrayList<AbstractCard> cards = new ArrayList<>();
        cards.add(new ShieldCharge());
        cards.add(new BarbedStrike());
        cards.add(new ShieldWall());

        cards.add(new ShieldBash());
        cards.add(new WardingRune());
        cards.add(new HoldTheLine());
        cards.add(new BlessedShield());
        cards.add(new RazorThorns());

        cards.add(new Testudo());
        cards.add(new IronMaiden());
        return cards;
    }

    public static ArrayList<AbstractCard> allStancePools() {
        ArrayList<AbstractCard> cards = twoHandedPool();
        cards.addAll(dualWieldPool());
        cards.addAll(swordShieldPool());
        return cards;
    }

    // Stance cards are only offered through getStanceCardPool, never as normal rewards.
    @Override
    public ArrayList<AbstractCard> getCardPool(ArrayList<AbstractCard> tmpPool) {
        super.getCardPool(tmpPool);
        for (AbstractCard stanceCard : allStancePools()) tmpPool.removeIf(c -> c.cardID.equals(stanceCard.cardID));
        return tmpPool;
    }

    public CardGroup getStanceCardPool() {
        StanceType stance = getStanceType();
        CardGroup cards = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        switch (stance) {
            case TwoHanded:
                for (AbstractCard c : twoHandedPool()) cards.addToBottom(c);
                break;
            case DualWield:
                for (AbstractCard c : dualWieldPool()) cards.addToBottom(c);
                break;
            case SwordShield:
                for (AbstractCard c : swordShieldPool()) cards.addToBottom(c);
                break;
        }
        return cards;
    }

    public StanceType getStanceType() {
        StanceType stance = StanceType.None;
        if (masterDeck.findCardById(TwoHandedStance.ID) != null) stance = StanceType.TwoHanded;
        else if (masterDeck.findCardById(DualWieldStance.ID) != null) stance = StanceType.DualWield;
        else if (masterDeck.findCardById(SwordShieldStance.ID) != null) stance = StanceType.SwordShield;
        return stance;
    }

    public static boolean playerHasStance(StanceType stance) {
        return AbstractDungeon.player instanceof Centurion && ((Centurion) AbstractDungeon.player).getStanceType() == stance;
    }

    public enum StanceType {
        None,
        TwoHanded,
        DualWield,
        SwordShield
    }

    // character Select screen effect
    @Override
    public void doCharSelectScreenSelectEffect() {
        CardCrawlGame.sound.playA("ATTACK_DAGGER_1", 1.25f); // Sound Effect
        CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.LOW, ScreenShake.ShakeDur.SHORT,
                false); // Screen Effect
    }

    // character Select on-button-press sound effect
    @Override
    public String getCustomModeCharacterButtonSoundKey() {
        return "ATTACK_DAGGER_1";
    }

    // Should return how much HP your maximum HP reduces by when starting a run at
    // Ascension 14 or higher. (ironclad loses 5, defect and silent lose 4 hp respectively)
    @Override
    public int getAscensionMaxHPLoss() {
        return 0;
    }

    // Should return the card color enum to be associated with your character.
    @Override
    public AbstractCard.CardColor getCardColor() {
        return COLOR_GRAY;
    }

    // Should return a color object to be used to color the trail of moving cards
    @Override
    public Color getCardTrailColor() {
        return centurion.CenturionMod.DEFAULT_GRAY;
    }

    // Should return a BitmapFont object that you can use to customize how your
    // energy is displayed from within the energy orb.
    @Override
    public BitmapFont getEnergyNumFont() {
        return FontHelper.energyNumFontRed;
    }

    // Should return class name as it appears in run history screen.
    @Override
    public String getLocalizedCharacterName() {
        return NAMES[0];
    }

    //Which card should be obtainable from the Match and Keep event?
    @Override
    public AbstractCard getStartCardForEvent() {
        return new Strike_Centurion();
    }

    // The class name as it appears next to your player name in-game
    @Override
    public String getTitle(AbstractPlayer.PlayerClass playerClass) {
        return NAMES[1];
    }

    // Should return a new instance of your character, sending name as its name parameter.
    @Override
    public AbstractPlayer newInstance() {
        return new Centurion(name, chosenClass);
    }

    // Should return a Color object to be used to color the miniature card images in run history.
    @Override
    public Color getCardRenderColor() {
        return centurion.CenturionMod.DEFAULT_GRAY;
    }

    // Should return a Color object to be used as screen tint effect when your
    // character attacks the heart.
    @Override
    public Color getSlashAttackColor() {
        return centurion.CenturionMod.DEFAULT_GRAY;
    }

    // Should return an AttackEffect array of any size greater than 0. These effects
    // will be played in sequence as your character's finishing combo on the heart.
    // Attack effects are the same as used in DamageAction and the like.
    @Override
    public AbstractGameAction.AttackEffect[] getSpireHeartSlashEffect() {
        return new AbstractGameAction.AttackEffect[]{
                AbstractGameAction.AttackEffect.BLUNT_HEAVY,
                AbstractGameAction.AttackEffect.BLUNT_HEAVY,
                AbstractGameAction.AttackEffect.BLUNT_HEAVY};
    }

    // Should return a string containing what text is shown when your character is
    // about to attack the heart. For example, the defect is "NL You charge your
    // core to its maximum..."
    @Override
    public String getSpireHeartText() {
        return TEXT[1];
    }

    // The vampire events refer to the base game characters as "brother", "sister",
    // and "broken one" respectively.This method should return a String containing
    // the full text that will be displayed as the first screen of the vampires event.
    @Override
    public String getVampireText() {
        return TEXT[2];
    }

}
