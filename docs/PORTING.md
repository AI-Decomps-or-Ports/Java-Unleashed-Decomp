# Porting guide

How to take this decompilation and make the game run somewhere other than a J2ME phone
(Android, desktop, iOS, the web). You bring your own copy of the game; this repository has
code only.

The short version: **most game logic is plain Java, with J2ME APIs for the platform
surface.** Preserving the checked-in source initially makes differences easier to
diagnose. Matching bytecode is not a guarantee that a replacement platform has the
same runtime behavior.

## What you start from

- [`src/`](../src/): the reconstructed game code. Most original methods match under
  the [verifier's comparison rules](../README.md#how-correctness-is-checked): normalized
  method-level matches across the union of compiler variants, not a measurement of a
  single executable JAR. Class and field metadata are not independently compared.
  [NONMATCHING.md](NONMATCHING.md) documents the remaining differences and matching
  aids; consider these if investigating differences from the original.
- [PLATFORM.md](PLATFORM.md): generated inventory of J2ME API references by method;
  a starting point for checking the platform surface.
- [formats/](formats/README.md): the code-inferred binary formats for sprites, tile
  maps, levels, text and sounds.
- [extract/](../extract/README.md): standalone local reader for the exact target JAR,
  exporting bitmap sheets, JSON, UTF-8 text and original sound payloads. The
  extractor has synthetic coverage; full retail-file extraction is still unverified.
  It is not a runtime.
- [objects.md](objects.md) and [naming-proposals.md](naming-proposals.md): object
  research and naming proposals with their evidence. Proposals are not necessarily
  the current source names; consult [MAPPING.md](../MAPPING.md) for those.

The supported input is identified in [BUILD-TARGET.md](BUILD-TARGET.md).
See the [README](../README.md#building--verifying) to build the tools, compile the
source and establish a comparison baseline before changing anything.

## How the game is put together

| Class | Role |
| --- | --- |
| `GloftSOUN` | The MIDlet (app entry point). `startApp` creates the `Game` and starts its loop; `pauseApp` / `destroyApp` pause and quit. |
| `GameLib` | Gameloft's engine library, a `Canvas`: game loop thread, key handling, timing, resource packs, strings, fixed-point math (sin/cos/atan2 tables). |
| `Game` | Extends `GameLib`. The game itself: a state machine (`gameState`) for menus, loading, levels, results; level and actor management; drawing the HUD and menus. |
| `Entity` | Base of `Actor`; also owns the static tile-map and sound subsystems. |
| `Actor` | Extends `Entity`: runtime level objects, including rings, enemies, platforms and triggers. |
| `Player` | Extends `Actor`: Sonic. |
| `Sprite` | Gameloft's sprite format: modules, frames, animations, palettes, bitmap fonts and text layout. |
| `Constants` | Tables of constant data. |

### One frame

1. `GameLib.run()` runs on its own thread. It calls `repaint()` and `serviceRepaints()`,
   then sleeps so that a frame takes about `frameDurationMs` (62 ms, so about 16 frames per
   second).
2. The system calls `GameLib.paint(Graphics)`, which delegates to `paintFrame`.
   It snapshots the engine's key slots, measures time since the last update
   (`frameDeltaMs`, clamped to 0..1000 ms), and calls `onFrame()`.
3. `Game.onFrame()` delegates to `runFrame`, which **updates and draws in the same call**:
   it reads the game's input mask, advances the current state and draws with the
   supplied `Graphics`.

That last point matters for a port: the game has no separate "update" and "draw" steps. If
you call it once per displayed frame at 60 Hz instead of the original nominal 16 Hz,
frame-count-based behavior will run roughly four times faster, while elapsed-time-based
behavior may not. Preserve the original update cadence and pause/resume behavior when
comparing implementations; a higher display refresh rate is not itself a higher game
update rate. See [Changing the game](#changing-the-game).

## Two ways to port

**A. Reimplement the J2ME calls (recommended first).** Write your own small versions of the
`javax.microedition` classes the game uses (`lcdui.Canvas`, `Graphics`, `Image`,
`Display`, `media.Player`, `media.Manager`, `rms.RecordStore`, `midlet.MIDlet`) on top of
your platform, and compile `src/` against them unchanged. This minimizes changes to
the verified source. The generated [platform inventory](PLATFORM.md) is a starting
point, not a complete runtime compatibility contract: API semantics, lifecycle
callbacks and resources still need testing.

**B. Put a platform layer under the game.** Replace the J2ME calls in `src/` with calls to
an interface you design. Cleaner in the long run, but you change verified code, so keep a
copy of the original to compare against.

Start with A to get the game running, then move to B for the parts you want to modernize.

## What to replace

### Drawing (`lcdui.Graphics`, `lcdui.Image`)
The target screen is 176 x 220 (`GameLib.startGameLoop` initializes
`screenWidth` / `screenHeight` to these values). It uses rectangles, lines, arcs, triangles, clipping,
colors, images and `drawRegion` (a part of an image, possibly flipped or rotated). Sprites
are decoded from the game's own pixel format into RGB arrays and turned into images with
`Image.createRGBImage` (see `Sprite` and [sprites.md](formats/sprites.md)).
`Entity.loadLayer` allocates off-screen layer buffers; `Entity.drawLayer` and
`drawLayerTiles` draw into and reuse them as the view moves. Clipping is used throughout,
so check `setClip` / `getClip*` semantics and mutable image behavior.

### Input (`Canvas.keyPressed` / `keyReleased`)
`GameLib` has a 20-slot key table, but `Game` overrides `keyPressed` and
`keyReleased` and uses a separate `mapKeyCodeToMask` and `rawKeyMask`.
Use those overrides when tracing gameplay and menu input rather than assuming
the base-class slot numbers are the active controls. Test press, hold and release
separately; the game derives different masks for current and newly pressed input
in `runFrame`.

### Sound (`media.Manager`, `media.Player`)
Sound payloads are loaded from pack `/3` into byte arrays and played via
`Manager.createPlayer(InputStream, type)` on two channels, with looping and
volume control. `Entity.prepareChannel` obtains the media type from the string
table in `/0`; the exact codec mix is not established by the code alone.
See [sounds.md](formats/sounds.md).

### Saving (`rms.RecordStore`)
Progress and settings use record 1 of a record store named `"sn"`
(`Game.saveProgressRecord` / `Game.loadProgressRecord`). A file-backed replacement
needs to preserve these record bytes and the open, add, get, set and close behavior,
including the first-run empty-store case.

### Resources (`getResourceAsStream`)
Numbered resources and `/EN` are opened by name through `GameLib.openResource`.
The format reference [packs.md](formats/packs.md) distinguishes confirmed consumers
from currently unclassified resources. The unchanged readers expect the original
binary resource bytes supplied locally by the user. The extractor's converted PNG,
JSON and TSV files are for inspection; they are not drop-in replacements for those
binary resources. Never ship game files with your port.

### Timing and threads
`GameLib.run` starts the repaint/service-repaints loop on a game thread; painting
is driven by the platform. Preserve pause/resume, frame reentrancy guards and the
elapsed-time calculation when comparing behavior.

## Things that are easy to get wrong

- **Fixed-point math.** Many position and velocity expressions are integers with
  fractional bits (for example, names ending in `Fixed`); `angleUnits` represents a
  full turn in the fixed-point math helpers, which use lookup tables. Converting
  to floats can change behavior.
- **Integer semantics.** Preserve Java's signed/unsigned shifts, narrowing conversions,
  overflow and division rounding. Other languages or numeric types may differ, so
  a language change alone is not proof of equivalent behavior.
- **Text encoding:** the language file is UTF-8 (`GameLib.setTextEncoding`).
- **Screen size:** the camera, HUD and menus assume the 176 x 220 target throughout.
  Rendering at another size is a separate behavior/layout change, not covered by
  the bytecode comparison.

## Changing the game

Ports that add features (higher frame rate, widescreen, new controls) should keep a build of
the unmodified code next to theirs to compare behavior. If you change a method in `src/`
itself, run `scripts/rebuild.sh` and `unleashed-tools verify` (see the README) so you know
which methods no longer match the original. The verifier reports method matches
across compiler variants; it does not replace runtime testing, including controller
input, save/load and rendering comparisons.

## Rules for ports

Ports must not include the game's files (graphics, sound, levels, text, or the jar). Have the
user supply their own copy, as `extract/` does. See the README's clean-room policy and
license.
