package centurion.patches;

import centurion.cards.AbstractCenturionCard;
import centurion.util.TextureLoader;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.screens.SingleCardViewPopup;

// Draws a stance card's symbol in the top right corner, opposite the energy orb.
public class StanceSymbolPatch {

    private static boolean showsSymbol(AbstractCard card) {
        return card instanceof AbstractCenturionCard && !card.isLocked && card.isSeen
                && ((AbstractCenturionCard) card).stanceSymbol != null;
    }

    private static Texture texture(AbstractCard card, String suffix) {
        return TextureLoader.getTexture("centurionResources/images/stances/" + ((AbstractCenturionCard) card).stanceSymbol + suffix + ".png");
    }

    // Cards in hand, rewards, the deck and the shop. The energy orb is centered at (-132, 192).
    @SpirePatch(clz = AbstractCard.class, method = "renderEnergy")
    public static class OnCard {
        @SpirePostfixPatch
        public static void Postfix(AbstractCard __instance, SpriteBatch sb, boolean ___darken) {
            if (___darken || !showsSymbol(__instance)) return;
            Texture t = texture(__instance, "");
            float w = t.getWidth(), h = t.getHeight();
            float scale = __instance.drawScale * Settings.scale;
            // The origin is the card's center, so the symbol turns and scales with the card.
            sb.setColor(1.0F, 1.0F, 1.0F, __instance.transparency);
            sb.draw(t, __instance.current_x + 132.0F - w / 2.0F, __instance.current_y + 192.0F - h / 2.0F,
                    w / 2.0F - 132.0F, h / 2.0F - 192.0F, w, h, scale, scale, __instance.angle,
                    0, 0, t.getWidth(), t.getHeight(), false, false);
        }
    }

    // The zoomed view. The energy orb is centered at (-270, 380).
    @SpirePatch(clz = SingleCardViewPopup.class, method = "renderCost")
    public static class OnZoomedCard {
        @SpirePostfixPatch
        public static void Postfix(SingleCardViewPopup __instance, SpriteBatch sb, AbstractCard ___card) {
            if (!showsSymbol(___card)) return;
            Texture t = texture(___card, "_p");
            float w = t.getWidth() * Settings.scale, h = t.getHeight() * Settings.scale;
            sb.setColor(1.0F, 1.0F, 1.0F, 1.0F);
            sb.draw(t, Settings.WIDTH / 2.0F + 270.0F * Settings.scale - w / 2.0F,
                    Settings.HEIGHT / 2.0F + 380.0F * Settings.scale - h / 2.0F, w, h);
        }
    }
}
