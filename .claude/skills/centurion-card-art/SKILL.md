---
name: centurion-card-art
description: Write or improve Adobe Firefly prompts for The Centurion (Slay the Spire mod) card art. Use when asked for a card art prompt, or when the user reports how a Firefly image turned out.
---

# Centurion card art prompts

For a new card, read its effect in the repo, choose a single object that shows it, fill the base prompt, and give the user the finished text to paste. Offer one alternative subject. When the user reports a result, adjust the prompt and record the lesson below.

## Base prompt

Fill the three slots, keep the rest word for word:

```
[SUBJECT], one large object centered in the frame, dark fantasy card game illustration, bold hand-inked black outlines, flat cel shading with hard-edged shadows, chipped and worn surfaces, strong readable silhouette, [ACCENT], [BACKGROUND], simple background fading to dark edges
```

Backgrounds, each taken from a reference card (pick one):

- Slow Burn: `deep teal background with jagged purple energy shapes radiating from the center`
- Warhammer: `dark teal-green dungeon stone wall with a soft glow behind the object`
- Probe: `smooth deep violet background fading to near black`
- Reap: `near-black background with splashes of crimson red`

Accent: one bright color against the dark, e.g. orange spark (Slow Burn), golden flame glow (Warhammer), white blade sweep (Probe), pale bone and steel (Reap).

## Firefly settings

- Model: Firefly Image 4. Adobe's docs did not confirm which controls Image 5 supports, and partner models lack Style and Composition.
- Aspect ratio: Landscape (4:3), set in the panel, not in the prompt.
- Content type: Art. Prompt enhancement: off, so the wording stays fixed between cards.
- Style reference: `warhammer_orig.png` from the mod's source art (704x384, unmasked; kept outside this repo). Start Strength near the middle (a guess, tune it). For a flatter look try `SlowBurn_p.png` from the skills card images.
- Composition reference: leave empty.
- No exclude box was found, and users report negative wording is ignored or backfires. Describe what should be there instead.
- Describe the style; don't name Slay the Spire in the prompt.

## Fitting the card

- Final sizes: 500x380 (`Name_p.png`) and 250x190 (`Name.png`). 4:3 needs only a sliver trimmed.
- Masks: powers are cut to an oval, attacks lose the bottom corners to a point, skills stay almost rectangular. Keep the subject away from the corners.
- Judge it at 250x190: if the object isn't obvious, simplify it.

## Examples (untested as of 2026-12-24)

- Tower Shield: SUBJECT `Tall rectangular tower shield of iron-banded oak planks, standing upright`; ACCENT `golden light catching the iron rim`; BACKGROUND Warhammer.
- Spiked Shield: SUBJECT `Round iron shield covered in long sharp steel spikes, seen at a slight angle`; ACCENT `pale steel highlights on the spike tips`; BACKGROUND Reap.
- Warded Shield: SUBJECT `Kite shield of dark steel engraved with glowing magic runes`; ACCENT `bright cyan rune glow`; BACKGROUND Slow Burn.

## Lessons

Add one line per reported result: card, what worked or failed, wording or setting changed. When a change helps on two cards, move it into the base prompt.

- None yet.
