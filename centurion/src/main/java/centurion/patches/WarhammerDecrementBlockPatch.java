package centurion.patches;

import centurion.powers.WarhammerPower;
import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

// Warhammer: add bonus damage just before a monster's Block absorbs the hit.
// AbstractMonster.damage calls decrementBlock before any power damage hooks, so this is the
// only point where both the hit and the target's current Block are known.
@SpirePatch(clz = AbstractCreature.class, method = "decrementBlock")
public class WarhammerDecrementBlockPatch {

    @SpirePrefixPatch
    public static void Prefix(AbstractCreature __instance, DamageInfo info, @ByRef int[] damageAmount) {
        if (!(__instance instanceof AbstractMonster)) return;
        if (info.type != DamageInfo.DamageType.NORMAL || info.owner == null || info.owner != AbstractDungeon.player) return;

        WarhammerPower power = (WarhammerPower) info.owner.getPower(WarhammerPower.POWER_ID);
        if (power == null) return;

        int bonus = power.bonusAgainst(__instance, damageAmount[0]);
        if (bonus > 0) {
            damageAmount[0] += bonus;
            power.onBonusApplied();
        }
    }
}
