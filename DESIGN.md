# HyperMask

HMC-E extension: new track-change animations and styles for the big cover art.
Status: the card-stack effect (2 below) is built; the rest of this page is the original design.

## What HMC-E offers today
- In-process code: `AliveExtension` loads the HyperStanza APK into SystemUI (DexClassLoader, pinned signer). Its interfaces (`aliveapi/`) are lyrics only.
- Settings: an extension's provider returns a `schema`; `ExtensionSchema.kt` draws it. HMC-E still needs one bridge and one list entry per extension.

## What is missing
- No hook on the cover. The swap is hard-coded in `CoverCardLayer.onDraw` (crossfade, or `applyFlip` when `Main.sCoverFlip`).

## Smallest HMC-E change (own branch, ask before pushing)
- A `MaskEngine` interface: draw one frame from (previous art, current art, box, corner radius, progress, skip direction), and give the duration.
- One branch in `CoverCardLayer.onDraw`; any failure falls back to the built-in swap.
- Load it the way `AliveExtension` does; add the bridge and list entry.
- Not covered at first: full-screen cover mode, `CoverMorphLayer`, rear screens.

## Candidate effects
1. Reveal: the new art opens through a growing mask from the side the skip came from.
2. Card stack: the old art slides off with a tilt, the new one rises from behind.
3. Vinyl (style): the art is a sleeve with a record peeking out, spinning while playing. Draws every frame, so it costs battery.