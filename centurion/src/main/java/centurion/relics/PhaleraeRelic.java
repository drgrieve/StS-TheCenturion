package centurion.relics;

import basemod.abstracts.CustomRelic;
import centurion.util.TextureLoader;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import static centurion.CenturionMod.makeRelicOutlinePath;
import static centurion.CenturionMod.makeRelicPath;

// Lowers the XP needed for each rank. IronHelmRelic reads it in getXPPerRank.
public class PhaleraeRelic extends CustomRelic {

    public static final int XP_PER_RANK = 8;
    public static final String ID = centurion.CenturionMod.makeID(PhaleraeRelic.class.getSimpleName());

    public PhaleraeRelic() {
        super(ID, TextureLoader.getTexture(makeRelicPath("PhaleraeRelic.png")), TextureLoader.getTexture(makeRelicOutlinePath("PhaleraeRelic.png")),
                RelicTier.BOSS, LandingSound.CLINK);
    }

    @Override
    public void onEquip() {
        AbstractRelic ironHelm = AbstractDungeon.player.getRelic(IronHelmRelic.ID);
        if (ironHelm != null) ((IronHelmRelic) ironHelm).updateTips();
    }

    // Does nothing without the Iron Helm (it can be swapped away at the start of a run).
    @Override
    public boolean canSpawn() {
        return AbstractDungeon.player.hasRelic(IronHelmRelic.ID);
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + XP_PER_RANK + DESCRIPTIONS[1] + IronHelmRelic.XP_PER_RANK + DESCRIPTIONS[2];
    }

    @Override
    public AbstractRelic makeCopy() {
        return new PhaleraeRelic();
    }
}
