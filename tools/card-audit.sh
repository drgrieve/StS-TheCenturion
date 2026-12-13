#!/usr/bin/env bash
# Card audit for balance checks. Run from Git Bash: tools/card-audit.sh [-t]
#   -t  also print each card's text (needs node)
#
# Prints one line per card class (rarity|type|cost|name|reg|numbers|file), then the
# rarity / type / cost spread of the card-reward pool, laid out like the tables in
# "Basegame Character Card Stats.xlsx" so the two can be compared. See tools/BALANCE.md.
#
# "reg" = registered with BaseMod.addCard in CenturionMod.java. Only registered
# COMMON / UNCOMMON / RARE cards can appear in card rewards; NOTREG cards are tokens
# or stance-pool cards created by other cards.
set -euo pipefail

root="$(cd "$(dirname "$0")/.." && pwd)"
src="$root/centurion/src/main"
cards="$src/java/centurion/cards"
strings="$src/resources/centurionResources/localization/eng/DefaultMod-Card-Strings.json"
show_text=0
[[ "${1:-}" == "-t" ]] && show_text=1

reg=$(grep -o "addCard(new [A-Za-z_0-9]*" "$src/java/centurion/CenturionMod.java" | sed 's/addCard(new //' | sort -u)

rows=$(
  for f in $(grep -rl "CardRarity\.\(COMMON\|UNCOMMON\|RARE\|BASIC\|SPECIAL\)" "$cards"); do
    n=$(basename "$f" .java)
    r=$(grep -o "CardRarity\.[A-Z]*" "$f" | head -1 | sed 's/CardRarity\.//')
    t=$(grep -o "CardType\.[A-Z]*" "$f" | head -1 | sed 's/CardType\.//')
    c=$(grep -o "COST = -\?[0-9]*" "$f" | head -1 | sed 's/COST = //')
    [[ "$c" == "-1" ]] && c=X
    nums=$(grep -o "DAMAGE = [0-9]*\|UPGRADE_PLUS_DMG = [0-9]*\|BLOCK = [0-9]*\|UPGRADE_PLUS_BLOCK = [0-9]*\|MAGIC_NUMBER = [0-9]*" "$f" \
      | sed 's/UPGRADE_PLUS_DMG/+dmg/; s/UPGRADE_PLUS_BLOCK/+blk/; s/MAGIC_NUMBER/magic/; s/DAMAGE/dmg/; s/BLOCK/blk/; s/ = /=/' | tr '\n' ' ')
    inreg=$(echo "$reg" | grep -qx "$n" && echo reg || echo NOTREG)
    echo "$r|$t|$c|$n|$inreg|$nums|${f#$cards/}"
  done | sort -t'|' -k1,1 -k2,2 -k3,3 -k4,4
)

echo "== Cards (rarity|type|cost|name|reg|numbers|file)"
if (( show_text )); then
  while IFS= read -r line; do
    n=$(echo "$line" | cut -d'|' -f4)
    txt=$(node -e "const j=require(process.argv[1]);const c=j['centurion:'+process.argv[2]];console.log(c?c.DESCRIPTION:'(no strings)')" "$strings" "$n")
    echo "$line"
    echo "    $txt"
  done <<< "$rows"
else
  echo "$rows"
fi

# reward pool = registered basic/common/uncommon/rare (basic included to match the spreadsheet's "Starter" row)
pool=$(echo "$rows" | awk -F'|' '$5=="reg" && $1!="SPECIAL"')

count() { echo "$pool" | awk -F'|' -v col="$1" -v val="$2" '$col==val' | grep -c . || true; }

echo
echo "== Reward pool spread (registered cards, starters included)"
printf "%-10s %s\n" "Rarity" "Count"
for r in BASIC COMMON UNCOMMON RARE; do printf "%-10s %s\n" "$r" "$(count 1 $r)"; done
printf "%-10s %s\n" "Total" "$(echo "$pool" | grep -c .)"
echo
printf "%-10s %s\n" "Type" "Count"
for t in ATTACK SKILL POWER; do printf "%-10s %s\n" "$t" "$(count 2 $t)"; done
echo
printf "%-10s %s\n" "Cost" "Count"
for c in X 0 1 2 3; do printf "%-10s %s\n" "$c" "$(count 3 $c)"; done
printf "%-10s %s\n" "4+" "$(echo "$pool" | awk -F'|' '$3!="X" && $3>=4' | grep -c . || true)"
