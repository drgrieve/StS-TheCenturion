package centurion.patches;

import centurion.characters.Centurion;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import javassist.CtBehavior;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

@SpirePatch (
        clz = AbstractDungeon.class,
        method = "getRewardCards"
)
public class ModifyRewardCardsPatch {

    private static final Logger logger = LogManager.getLogger(AbstractDungeon.class.getName());

    @SpireInsertPatch(
        locator = Locator.class,
        localvars = {"c", "retVal2"}
    )

    // c needs @ByRef: without it the stance card is chosen but the reward keeps the original card.
    // retVal2 holds the reward cards already chosen.
    public static void Insert(@ByRef AbstractCard[] c, ArrayList<AbstractCard> retVal2) {
        if (AbstractDungeon.player instanceof Centurion) {
            Centurion centurion = (Centurion) AbstractDungeon.player;
            CardGroup stanceCards = centurion.getStanceCardPool();
            for (AbstractCard chosen : retVal2) stanceCards.group.removeIf(s -> s.cardID.equals(chosen.cardID));
            logger.info(("Before: " + c[0].cardID));
            c[0] = centurion.modifyCardReward(c[0], stanceCards);
            logger.info(("After: " + c[0].cardID));
        }
    }

    private static class Locator extends SpireInsertLocator {
        @Override
        public int[] Locate(CtBehavior ctMethodToPatch) throws Exception {
            Matcher finalMatcher = new Matcher.MethodCallMatcher(AbstractCard.class, "makeCopy");
            return LineFinder.findInOrder(ctMethodToPatch, finalMatcher);
        }
    }
}