package centurion.relics;

import basemod.abstracts.CustomRelic;
import centurion.util.TextureLoader;
import centurion.characters.Centurion;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import static centurion.CenturionMod.makeRelicOutlinePath;
import static centurion.CenturionMod.makeRelicPath;

public class IronGauntletRelic extends CustomRelic {

    private static final int HEAL = 2;
    public static final String ID = centurion.CenturionMod.makeID(IronGauntletRelic.class.getSimpleName());

    public IronGauntletRelic() {
        super(ID, TextureLoader.getTexture(makeRelicPath("IronGauntletRelic.png")), TextureLoader.getTexture(makeRelicOutlinePath("IronGauntletRelic.png")),
                RelicTier.COMMON, LandingSound.HEAVY);
    }

    // halfDead: Darklings and the Awakened One get back up, so only their real death counts.
    @Override
    public void onMonsterDeath(AbstractMonster m) {
        if (m.currentHealth > 0 || m.halfDead || m.hasPower("Minion")) return;
        flash();
        addToTop(new RelicAboveCreatureAction(m, this));
        // Heal directly: the last kill ends the fight, which clears queued actions.
        AbstractDungeon.player.heal(HEAL, true);
    }

    @Override
    public boolean canSpawn() {
        return Centurion.playerHasStance(Centurion.StanceType.TwoHanded);
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + HEAL + DESCRIPTIONS[1];
    }

    @Override
    public AbstractRelic makeCopy() {
        return new IronGauntletRelic();
    }
}
