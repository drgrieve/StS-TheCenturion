package centurion.patches;

import centurion.powers.PunchBagPower;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

// Punch Bag: the Block a hit removes is the damage blocked. Power hooks only see the damage that gets through.
@SpirePatch(clz = AbstractCreature.class, method = "decrementBlock")
public class PunchBagBlockedDamagePatch {

    private static int blockBefore;

    @SpirePrefixPatch
    public static void Prefix(AbstractCreature __instance, DamageInfo info, int damageAmount) {
        blockBefore = __instance.currentBlock;
    }

    @SpirePostfixPatch
    public static void Postfix(AbstractCreature __instance, DamageInfo info, int damageAmount) {
        if (__instance != AbstractDungeon.player) return;
        int blocked = blockBefore - __instance.currentBlock;
        if (blocked <= 0) return;

        PunchBagPower power = (PunchBagPower) __instance.getPower(PunchBagPower.POWER_ID);
        if (power != null) power.onDamageBlocked(blocked);
    }
}
