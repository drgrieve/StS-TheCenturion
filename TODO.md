# The Centurion — TODO

Paths below are relative to `centurion/src/main/resources/centurionResources/images/`.

## Art: placeholders still in use

### Cards on the template's generic art (43)

These cards point at one of the template's four shared images instead of their own art.
To give a card real art: add `<type>s/<CardName>.png` (250×190) and `<type>s/<CardName>_p.png` (500×380),
then change the card's `IMG` line to
`makeCardPath(makeImageName(TYPE, <CardName>.class.getSimpleName()))`.

To make both sizes, use the art tool in the Dropbox `Documents/StS-Centurion` folder:
1. Put a 500×380 source PNG named `<CardName>.png` in its `cards/` folder.
2. Run `run.bat`.
3. Take `images/<Type>s/<CardName>.png` and `_p.png` for the right card type.

The tool renders every type, so ignore the others. The source art for all 43 cards below still has to be found.
The folder has no source images for them.

**Template `Skill.png` (the red flower picture)**

- [ ] Blood Spirit — `cards/BloodSpirit.java`
- [ ] Deep Cut — `cards/DeepCut.java`
- [ ] Defensive Whirlwind — `cards/DefensiveWhirlwind.java`
- [ ] Gather Bandages — `cards/GatherBandages.java`
- [ ] Rank Up — `cards/RankUp.java`
- [ ] Patience — `cards/dualwield/Patience.java`
- [ ] Quicksilver — `cards/dualwield/Quicksilver.java`
- [ ] Dexterity Up — `cards/swordshield/DexterityUp.java`
- [ ] Strength Up — `cards/twohanded/StrengthUp.java`
- [ ] Recruit — `cards/companion/Recruit.java`

**Template `Strike_Centurion.png` (blue dagger)**

- [ ] Bleed Out — `cards/BleedOut.java`
- [ ] Blurred Blade — `cards/BlurredBlade.java`
- [ ] Reconnaissance — `cards/Reconnaissance.java`
- [ ] Strategic Cut — `cards/StrategicCut.java`
- [ ] Trusty Axe — `cards/TrustyAxe.java`
- [ ] Ultimate Strike — `cards/UltimateStrike.java`
- [ ] Jab — `cards/attack/Jab.java`
- [ ] Follow Through — `cards/attack/FollowThrough.java`
- [ ] Feint — `cards/dualwield/Feint.java`
- [ ] Murder All The Things — `cards/dualwield/MurderAllTheThings.java`
- [ ] Slash and Parry — `cards/dualwield/SlashAndParry.java`
- [ ] Dagger (Power) — `cards/dualwield/Dagger.java`
- [ ] Sword (Power) — `cards/dualwield/Sword.java`
- [ ] Shield Charge — `cards/swordshield/ShieldCharge.java`
- [ ] Barbed Strike — `cards/swordshield/BarbedStrike.java`
- [ ] Shield Bash — `cards/swordshield/ShieldBash.java`

**Template `Defend.png` (shield)**

- [ ] Shield Wall — `cards/swordshield/ShieldWall.java`
- [ ] Hold the Line — `cards/swordshield/HoldTheLine.java`
- [ ] Blessed Shield — `cards/swordshield/BlessedShield.java`
- [ ] Iron Maiden — `cards/swordshield/IronMaiden.java`
- [ ] Counter Offensive — `cards/CounterOffensive.java`
- [ ] Defiance — `cards/Defiance.java`
- [ ] Prepared — `cards/Prepared.java`
- [ ] Caution — `cards/dualwield/Caution.java`

**Template `Power.png` (the red flower picture again)**

- [ ] Warding Rune — `cards/swordshield/WardingRune.java`
- [ ] Razor Thorns — `cards/swordshield/RazorThorns.java`
- [ ] Testudo — `cards/swordshield/Testudo.java`
- [ ] Diamond Edged Blade — `cards/DiamondEdgedBlade.java`
- [ ] Mystic, Wizard, Chosen — `cards/companion/Recruit{Mystic,Wizard,Chosen}.java`

**Own file, but it's a byte-for-byte copy of the template art**

- [ ] Strike (starter) — `cards/attacks/Strike_Centurion.png` = template Strike
- [ ] Shield (starter) — `cards/skills/Shield.png` = template Defend

### Cards sharing art (check whether that's intended)

- [ ] Spiked Shield and Warded Shield — placeholders reusing the Ready and Enhancing Shield art (`cards/powers/`)
- [ ] Ultimate Shield — placeholder reusing the Trusty Shield art (`cards/UltimateShield.java`)
- [ ] Heavy Blow and Stagger — identical image file
- [ ] Draw 1000 and Power Up — look the same
- [ ] Doom, Gloom, Gloom and Doom, Focus — all use the slime art (fine for the tokens, maybe not Focus)

### Relics on simple drawn placeholders

Each needs `relics/<Name>Relic.png` and a white `relics/outline/<Name>Relic.png` (both 128×128, with the relic in the middle 64×64).

- [ ] Colosseum, Phalerae, Battle Standard, Iron Gauntlet, Bronze Pauldron, Iron Greaves

### Power icons missing (show the "missing texture" icon in combat)

Each power needs `powers/<Name>.png` (96×96) and `powers/<Name>Small.png` (32×32).

- [ ] Blood Rush — `BloodRush.png` missing (small exists)
- [ ] Defensive Whirlwind — both missing
- [ ] Razor Gain — both missing
- [ ] Whirling Blade — both missing
- [ ] Warding Rune, Razor Thorns, Testudo — borrow base game icons (`loadRegion` in each power class)
- [ ] Warhammer — `Warhammer.png` / `WarhammerSmall.png` are a simple drawn hammer placeholder
- [ ] Mystic, Wizard, Chosen — simple drawn placeholders (staff, hat, mask)

### Character and UI

- [ ] Campfire poses — `char/centurion/shoulder.png`, `shoulder2.png` (template character)
- [ ] Energy orb — `char/centurion/orb/layer*.png`, `vfx.png` (template grey orb)
- [ ] Card backgrounds — `512/bg_{attack,skill,power}_default_gray.png` and `1024/` versions (template grey)
- [ ] Card energy orbs — `512/card_default_gray_orb.png`, `512/card_small_orb.png`, `1024/card_default_gray_orb.png`
- [ ] Mod badge — `Badge.png` (template "D")

### Events

- [ ] Identity Crisis — the template's example event is still registered in The City
  (`CenturionMod.receivePostInitialize`, `BaseMod.addEvent(IdentityCrisisEvent...)`) and uses template art
  `events/IdentityCrisisEvent.png` / `IdentityCrisisEvent2.png`. Replace it or unregister it.

## Unfinished features

- [ ] Iron Helm ranks 10+ have no rank reward (design: rank 10 = Brawn or Brain).
- [ ] Two-Handed stance pool has only Knock Back and Heavy Blow.
- [ ] Rank Up card is unfinished: all three modal options give another Rank Up, strings are hard-coded. Finish or remove.
- [ ] Two Handed and Sword & Shield card text doesn't say "SoulBound." (Dual Wield does; all three are soulbound).

## Bugs

- [ ] `BleedDownPower.onRemove` and `ThornsDownPower.onRemove` read `getPower(...Up...).amount` without a null check (crash if the Up power is gone).
- [ ] Beat Down reward lets you pick any Strike-tagged card (e.g. Opportune Strike), not just a basic Strike.
- [ ] Beat Down reward: the current fight keeps the old Strike (`replaceCardIfFound` never matches the combat copy), and the
  reward is lost if the last hit of the fight completes the Quest. `PunchBagPower` handles both.
- [ ] Bring It On counts dying and half-dead monsters (checks `isDead`/`escaped`; use `isDeadOrEscaped()` and `halfDead`).

## To test

- [ ] Companions: Recruit (and Recruit+) offers all three, each acts at the end of your turn, and the intent, tooltip and
  Mystic's Strength icon show. Also check the Spire Shield and Spear fight, where the Centurion stands in the middle.
- [ ] Chosen's Vulnerable lasts through your next turn.
- [ ] Phalerae: the Iron Helm shows 8 XP, a boss can give two ranks at once, and both survive save and reload.
- [ ] Colosseum, Iron Gauntlet (no healing from Minions), Bronze Pauldron and Iron Greaves (count kept between fights).
- [ ] Battle Standard: Innate cards in hand show the lower cost until one is played, also with retained cards.
  A 0-cost Innate card (a Quest) leaves the discount in place.
- [ ] Stance symbols: check the top right corner of stance cards in hand, rewards, the deck and the zoomed view.
- [ ] Stance cards in rewards: they show up in all three stances, no card appears twice in one reward, and they survive save and reload.
- [ ] Sequel: check its new text, damage, Enhance and shuffle.
- [ ] Sword & Shield: play it and its upgrade, pick each of the Tower, Spiked and Warded shields, and check the values and art.
- [ ] All four Quests keep their progress after save and reload.
- [ ] Punch Bag: counts blocked damage, and turns a Shield card into Ultimate Shield (also mid-fight).
- [ ] Sword & Shield pool: all 10 cards, above all Warding Rune (Artifact blocking a debuff), Testudo (half Block kept) and Shield Bash (damage shown, Enhance).
- [ ] Repeating Strike played via Blade Storm: does the doubling count the copies correctly?
- [ ] Prepared: old note says "1 less block on upgrade". Code is 2 Block, 5 upgraded, Filter = Block gained. Check in game or decide.

## Text

- [ ] Vampires event text still says "Join us, basic one" (`DefaultMod-Character-Strings.json`, TEXT[2])

## Cleanup: unused template leftovers

- [ ] `relics/BottledPlaceholderRelic.java` + `patches/relics/BottledPlaceholderField.java` (registration commented out)
- [ ] `powers/CommonPower.java` + `actions/UncommonPowerAction.java` (nothing uses them)
- [ ] `orbs/DefaultOrb.java` + `orbs/default_orb.png`
- [ ] Card strings with no card class: `DoubleStrike`, `DefaultCommonPower`, `DefaultUncommonPower`, `DefaultRareSkill`
- [ ] `charSelect/DefaultCharacterButton.png` (replaced by `CenturionCharacterButton.png`)
- [ ] `char/centurion/skeleton.*` and `char/centurion/Spriter/` (the sprite now loads from the base game)
- [ ] `char/centurion/main2.png`, `char/centurion/Untitled.png` (not referenced)

## Plan: rework Wish

Problem: at high X there are few cards of cost X-1 to choose from. X-cost cards were tried and dropped
(a Wished X card can't be used on the turn you Wish).

- [ ] Add Wish-only cards (not in the normal reward pool) to fill out the 2, 3 and 4 cost choices.
- [ ] Cap Wish at 5 energy (now 6, or 5 when upgraded; see `Wish.canPlay`).
- [ ] A capped X spell is unusual, so look at an alternative to X. For example a fixed cost with a choice of tier,
  or a cost that scales some other way.

## Ideas (from the design notes, not started)

- Study Foe (1): if the enemy intends to attack gain 2(3) Strength, to block gain 2(3) Dexterity, else 1 of each.
- Midas Touch (2(1)): deal 1 damage; if it kills an Elite, replace a non-rare card in your deck with a higher-rarity one. Fleeting.
- Might or Magic (+2|3 Strength, +1 Energy every 4|3 turns, or 3|4 Block each turn).
- Brawn or Brain (rank 10): per-stance pair of cards added to hand.
- Morning Star offhand (every 2nd Attack applies Weak/Vulnerable) — Mace exists instead.
- Replace the one-shot Razor on cards with cards that give Razor plus Block or Draw.
- Shared attack effect chosen by damage (slash vs blunt, light vs heavy); several cards do this by hand now.
- Let the Library event and boss rewards offer stance cards.
- Token/stance cards as their own card colour (Marisa mod does this); stats tracking (Animator mod does this).
