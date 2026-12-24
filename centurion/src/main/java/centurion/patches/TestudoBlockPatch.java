package centurion.patches;

import centurion.powers.TestudoPower;
import com.evacipated.cardcrawl.modthespire.lib.SpireInstrumentPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.GameActionManager;
import com.megacrit.cardcrawl.core.AbstractCreature;
import javassist.CannotCompileException;
import javassist.expr.ExprEditor;
import javassist.expr.MethodCall;

// Testudo: at the start of the player's turn, lose half the Block instead of all of it.
// getNextAction has two loseBlock calls: all Block, or 15 with Calipers. Barricade and Blur skip both.
@SpirePatch(clz = GameActionManager.class, method = "getNextAction")
public class TestudoBlockPatch {

    @SpireInstrumentPatch
    public static ExprEditor Instrument() {
        return new ExprEditor() {
            @Override
            public void edit(MethodCall m) throws CannotCompileException {
                if (m.getMethodName().equals("loseBlock")) {
                    boolean losesAll = m.getSignature().equals("()V");
                    String normalLoss = losesAll ? "$0.currentBlock" : "$1";
                    m.replace("{ if (!centurion.patches.TestudoBlockPatch.loseHalf($0, " + normalLoss + ")) { $proceed($$); } }");
                }
            }
        };
    }

    // Returns false when Testudo isn't active, so the normal Block loss runs.
    public static boolean loseHalf(AbstractCreature creature, int normalLoss) {
        if (!creature.hasPower(TestudoPower.POWER_ID)) return false;
        int kept = creature.currentBlock / 2;
        int loss = Math.min(normalLoss, creature.currentBlock - kept);
        if (loss > 0) creature.loseBlock(loss);
        return true;
    }
}
