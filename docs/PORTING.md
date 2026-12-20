# Porting guide

How to take this decompilation and make the game run somewhere other than a J2ME phone
(Android, desktop, iOS, the web). You bring your own copy of the game; this repository has
code only.

The short version: **the game logic is plain Java. Only a small, well-defined set of J2ME
calls has to be replaced**, and the fastest way to a working port is to reimplement those
calls rather than rewrite the game.

## What you start from

- `src/`: the game's code, readable and compilable. Most methods compile to the same
  instructions as the retail game (see the README); the ones that aren't are listed in
  `docs/NONMATCHING.md`, with the reason where it is known. Those behave the same as far as anyone knows,
  but they are the first place to look if your port behaves differently from the original.
- `docs/PLATFORM.md`: every place the code calls J2ME, method by method.
- `docs/formats/`: the layout of the game's data files (sprites, tile maps, levels, text,
  sounds).
- `extract/`: a tool that turns your copy of the jar into PNG, JSON, text and MIDI files.
- `docs/objects.md` and `docs/naming-proposals.md`: what the in-game objects and many
  methods do.

## How the game is put together

| Class | Role |
| --- | --- |
| `GloftSOUN` | The MIDlet (app entry point). `startApp` creates the `Game` and starts its loop; `pauseApp` / `destroyApp` pause and quit. |
| `GameLib` | Gameloft's engine library, a `Canvas`: game loop thread, key handling, timing, resource packs, strings, fixed-point math (sin/cos/atan2 tables). |
| `Game` | Extends `GameLib`. The game itself: a state machine (`gameState`) for menus, loading, levels, results; level and actor management; drawing the HUD and menus. |
| `Entity` | Base of every object on screen; also holds the tile-map layers and the sound engine (static parts). |
| `Actor` | Extends `Entity`: every level object (rings, enemies, platforms, triggers, bosses). |
| `Player` | Extends `Actor`: Sonic. |
| `Sprite` | Gameloft's sprite format: modules, frames, animations, palettes, bitmap fonts and text layout. |
| `Constants` | Tables of constant data. |

### One frame

1. `GameLib.run()` runs on its own thread. It calls `repaint()` and `serviceRepaints()`,
   then sleeps so that a frame takes about `frameDurationMs` (62 ms, so about 16 frames per
   second).
2. The system calls `GameLib.paint(Graphics)`. It copies the key state for this frame,
   measures the time since the last frame (`frameDeltaMs`, clamped to 0..1000 ms), and
   calls `onFrame()`.
3. `Game.onFrame()` **updates and draws in the same call**: it reads input, advances the
   current game state, moves actors, and draws everything with the `Graphics` it was given.

That last point matters for a port: the game has no separate "update" and "draw" steps. If
you call `onFrame()` once per displayed frame at 60 Hz, the game will run about four times
too fast, because much of the movement is per frame rather than per millisecond. Keep calling
it at the original rate (about every 62 ms) and draw the result to a texture you present at
your display rate. Smooth 60 fps would mean separating update from drawing, which is a bigger
change; see "Changing the game" below.

## Two ways to port

**A. Reimplement the J2ME calls (recommended first).** Write your own small versions of the
`javax.microedition` classes the game uses (`lcdui.Canvas`, `Graphics`, `Image`,
`Display`, `media.Player`, `media.Manager`, `rms.RecordStore`, `midlet.MIDlet`) on top of
your platform, and compile `src/` against them unchanged. This is how J2ME emulators work,
and it keeps the game code identical to the verified original. Only the classes and methods
in `docs/PLATFORM.md` are needed, not all of J2ME.

**B. Put a platform layer under the game.** Replace the J2ME calls in `src/` with calls to
an interface you design. Cleaner in the long run, but you change verified code, so keep a
copy of the original to compare against.

Start with A to get the game running, then move to B for the parts you want to modernize.

## What to replace

### Drawing (`lcdui.Graphics`, `lcdui.Image`)
The game draws into a fixed 176 x 220 screen (`GameLib.startGameLoop` sets
`screenWidth` / `screenHeight`). It uses rectangles, lines, arcs, triangles, clipping,
colors, images and `drawRegion` (a part of an image, possibly flipped or rotated). Sprites
are decoded from the game's own pixel format into RGB arrays and turned into images with
`Image.createRGBImage` (see `Sprite` and `docs/formats/sprites.md`), and tile layers are
pre-rendered into off-screen images (`Entity.loadLayer`). Clipping is used everywhere, so
your `setClip` / `getClip*` must behave exactly like J2ME's.

### Input (`Canvas.keyPressed` / `keyReleased`)
Key codes are turned into the game's 20 key slots by two tables built in the `GameLib`
constructor: phone keypad codes (`'0'`..`'9'`, `'*'`, `'#'`) and the phone's direction and
soft keys. `Game`'s constructor adds a few more with `setKeyMapping`. For a touch screen or
controller, the simplest approach is to call `keyPressed` / `keyReleased` with the keypad
codes the game already understands (on a phone keypad `'2'`, `'4'`, `'6'`, `'8'` are the
directions and `'5'` the middle key; check the two tables for the exact slots).

### Sound (`media.Manager`, `media.Player`)
Sound files (MIDI) are loaded from pack `/3` into byte arrays and played with
`Manager.createPlayer(InputStream, type)` on a small number of channels, with looping and
volume control (see `Entity`'s sound methods and `docs/formats/sounds.md`). A port needs
a MIDI player, or the sounds converted ahead of time with your own extracted files.

### Saving (`rms.RecordStore`)
Progress and settings are saved in one record of a record store named `"sn"`
(`Game` save/load methods). Any small file works as a replacement.

### Resources (`getResourceAsStream`)
Data is read from files at the root of the jar: `/0` ... `/19`, `/999` and the language file
`/EN` (`GameLib.openResource`). Point that method at wherever your port keeps the user's
extracted or original files. Never ship these files with your port.

### Timing and threads
`System.currentTimeMillis()`, `Thread.sleep` and one game thread. Nothing unusual.

## Things that are easy to get wrong

- **Fixed-point math.** Positions and speeds are integers with fractional bits (many names
  end in `Fixed`); angles are 0..`angleUnits` with lookup tables loaded from pack `/1`. Keep
  integer arithmetic exactly as it is; converting to floats changes the game's behavior.
- **Java 1.1 integer semantics** (overflow, shifts, division rounding) are the same in modern
  Java, so a Java/Kotlin port is safe; a C/C++/C# port must match them.
- **Text encoding:** the language file is UTF-8 (`GameLib.setTextEncoding`).
- **Screen size:** the camera and HUD assume 176 x 220. Widescreen means changing
  `viewWidth` and the camera limits in `Game`, and checking every menu.

## Changing the game

Ports that add features (higher frame rate, widescreen, new controls) should keep a build of
the unmodified code next to theirs to compare behavior. If you change a method in `src/`
itself, run `scripts/rebuild.sh` and `unleashed-tools verify` (see the README) so you know
which methods no longer match the original.

## Rules for ports

Ports must not include the game's files (graphics, sound, levels, text, or the jar). Have the
user supply their own copy, as `extract/` does. See the README's clean-room policy and
license.
