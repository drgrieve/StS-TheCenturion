# Balance check reference

How to sanity-check a card's power or the card pool against the base game.

1. Run `tools/card-audit.sh` from Git Bash at the repo root (add `-t` for card text).
   It lists every card and prints the reward pool's rarity, type and cost spread.
2. Compare the spread with the tables below (and `Basegame Character Card Stats.xlsx`, same numbers).
3. For a single card, compare it with the vanilla cards of the same cost and type below.

## Vanilla pool (75 cards per character)

| | Starter | Common | Uncommon | Rare |
|---|---|---|---|---|
| Ironclad | 3 | 20 | 36 | 16 |
| Silent | 4 | 19 | 33 | 19 |
| Defect | 4 | 18 | 36 | 17 |
| Watcher | 4 | 19 | 35 | 17 |

| Type | Silent | Ironclad | Defect |
|---|---|---|---|
| Attack | 28 | 32 | 24 |
| Skill | 36 | 29 | 37 |
| Power | 11 | 14 | 14 |

| Cost | Silent | Ironclad | Defect |
|---|---|---|---|
| X | 3 | 1 | 3 |
| 0 | 11 | 12 | 12 |
| 1 | 42 | 40 | 43 |
| 2 | 13 | 17 | 11 |
| 3 | 3 | 4 | 4 |
| 4+ | 1 | 1 | 2 |

Vanilla has no common Powers: every Power is uncommon or rare.

## How often a card is offered

Card rewards roll a rarity for each of the 3 cards, then pick uniformly within that rarity.
Rarity odds: normal fight about 60% common / 37% uncommon / 3% rare (the rare chance creeps up
each time a common is shown); elite 50 / 40 / 10; shop 54 / 37 / 9.

So a card's offer rate depends on how many cards share its rarity:
offers per normal reward ≈ 3 × (rarity odds) / (cards of that rarity).
With 20 commons, a common is offered in about 1 normal reward in 11. With 22 uncommons,
an uncommon is offered in about 1 in 20, but that's still about 1.6× as often as a vanilla
uncommon (about 36 in the pool).

## Vanilla reference cards by cost

Numbers are base (upgraded).

**0-cost attacks**
- Common: Anger 6 (8), adds a copy; Clash 14 (18), only if hand is all attacks; Claw 3 (5), grows; Slice 6 (9)
- Uncommon: Dropkick 5 (8), +energy and draw if Vulnerable; FTL 5 (6), draw if <3 cards played

**1-cost attacks**
- Common: Strike 6 (9); Wild Strike 12 (17) + Wound; Pommel Strike 9 (10) + draw 1 (2);
  Iron Wave 5 dmg + 5 Block (7/7); Twin Strike 5×2 (7×2); Headbutt 9 (12) + top-deck;
  Cleave 8 (11) AoE; Sucker Punch 7 (9) + 1 (2) Weak; Quick Slash 8 (12) + draw 1
- Uncommon: Hemokinesis 15 (20), lose 2 HP; Pummel 2×4 (2×5), exhaust; Heel Hook 5 (8) +energy and draw if Weak

**2-cost attacks**
- Common: Bash (starter) 8 (10) + 2 (3) Vulnerable; Clothesline 12 (14) + 2 (3) Weak;
  Heavy Blade 14, Strength ×3 (×5); Perfected Strike 6 +2 (3) per Strike card; Streamline 15 (20), gets cheaper
- Uncommon: Sever Soul 16 (22), exhaust non-attacks in hand; Carnage 20 (28), Ethereal;
  Uppercut 13 + 1 Weak + 1 Vulnerable (2/2); Dash 10 dmg + 10 Block (13/13);
  Predator 15 (20) + draw 2 next turn; Wheel Kick 15 (20) + draw 2;
  Wallop 9 (12) + Block equal to unblocked damage; Doom and Gloom 10 (14) AoE + Dark orb;
  Riddle with Holes 3×5 (4×5)
- Rare: Immolate 21 (28) AoE + Burn; Hyperbeam 26 (34) AoE, lose 3 Focus; Lesson Learned 10 (13)

**3-cost attacks**
- Rare: Bludgeon 32 (42); Ragnarok 5×5 (6×6) random enemies

**Block skills**
- Starter: Defend 5 (8) for 1
- Common: Shrug It Off 8 (11) + draw 1 for 1; True Grit 7 (9) + exhaust for 1; Deflect 4 (7) for 0;
  Backflip 5 (8) + draw 2 for 1
- Uncommon: Flame Barrier 12 (16) + 4 (6) Thorns for 2; Leg Sweep 11 (14) + 2 (3) Weak for 2;
  Ghostly Armor 10 (13) Ethereal for 1; Glacier 7 (10) + 2 Frost for 2
- Rare: Impervious 30 (40) for 2, exhaust

## Rules of thumb

- A common should have a clear weak spot (a situation where it's a poor draw). A card that is never
  a dead draw (adapts to the situation, like Dash or Wallop) is uncommon.
- Roughly 5–6 damage or Block per energy at common, more at uncommon if the card is conditional.
- Strength, Vulnerable and Weak change damage-based Block (Wallop-style) too; Dexterity and Frail don't.
- Check the pool shape as well as the card: if the card is the only common doing its job (only big
  hit, only AoE), it'll be picked a lot even if its numbers are fair. Fix the pool, not just the card.
