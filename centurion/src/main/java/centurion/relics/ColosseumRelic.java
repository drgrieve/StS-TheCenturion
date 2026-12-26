package centurion.relics;

import basemod.abstracts.CustomRelic;
import centurion.util.TextureLoader;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.status.VoidCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import static centurion.CenturionMod.makeRelicOutlinePath;
import static centurion.CenturionMod.makeRelicPath;

public class ColosseumRelic extends CustomRelic {

    private static final int VOIDS = 2;
    public static final String ID = centurion.CenturionMod.makeID(ColosseumRelic.class.getSimpleName());

    public ColosseumRelic() {
        super(ID, TextureLoader.getTexture(makeRelicPath("ColosseumRelic.png")), TextureLoader.getTexture(makeRelicOutlinePath("ColosseumRelic.png")),
                RelicTier.BOSS, LandingSound.HEAVY);
    }

    @Override
    public void onEquip() {
        AbstractDungeon.player.energy.energyMaster++;
    }

    @Override
    public void onUnequip() {
        AbstractDungeon.player.energy.energyMaster--;
    }

    @Override
    public void atBattleStart() {
        flash();
        addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
        addToBot(new MakeTempCardInDrawPileAction(new VoidCard(), VOIDS, true, true));
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + VOIDS + DESCRIPTIONS[1];
    }

    @Override
    public AbstractRelic makeCopy() {
        return new ColosseumRelic();
    }
}
