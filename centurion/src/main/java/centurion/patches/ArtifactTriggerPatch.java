package centurion.patches;

import centurion.powers.WardingRunePower;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.ArtifactPower;

// ApplyPowerAction calls Artifact's onSpecificTrigger only when it has just blocked a debuff.
@SpirePatch(clz = ArtifactPower.class, method = "onSpecificTrigger")
public class ArtifactTriggerPatch {

    @SpirePostfixPatch
    public static void Postfix(ArtifactPower __instance) {
        if (__instance.owner == null) return;
        AbstractPower wardingRune = __instance.owner.getPower(WardingRunePower.POWER_ID);
        if (wardingRune instanceof WardingRunePower) ((WardingRunePower) wardingRune).onArtifactTriggered();
    }
}
