# Sprite entries

**Evidence:** code-inferred from `Sprite.load`, its drawing and decoding methods,
and the pack-loading call sites in `Game`, rechecked at commit
`39766fa27dc59dd68a19efd661c3f4d9d898bde5`. Actual retail payloads, the occurrence
of individual flag/tag variants, and rendering parity are **unverified**.
All byte offsets here begin at the pack entry **payload** (after the outer entry
flag, which `GameLib.seekPackEntry` consumes). Numbers are little-endian unless
specified: `u8` is an unsigned byte, `s8` is a signed byte, `u16le`/`s16le` are
unsigned/signed 16-bit integers, `u32le`/`s32le` are 32-bit integers. Counts that
are stored as Java `short` must be nonnegative for normal loading.

## Locating the format

`Game.loadSpriteFromPack(Sprite,int,int,boolean,boolean)` passes
`GameLib.readPackEntry(entry)` to `Sprite.load`. The four-argument overload
and `Game.loadSpriteFromPackInto` delegate to that loader.
`Game.runBootLoadPhase` loads the font (`2`, entry 0), splash (`5`, entry 0),
HUD (`5`, entry 2) and menu sprites (`5`, entry 3). `Game.runLoadStep` and
`Game.ensureTitleBackgroundLoaded` load the title background (`5`, entry 1).
`Game.loadLevelStep` considers slots 0–41 of sprite pack `7` according to
`requiredSpriteMask` and its special-case branches (entry 24 is excluded);
`Game.runRewardDisplayPhase` separately uses entry 6. The stage loader
chooses tileset pack `tilesetPackBaseId + (stageTypeFlags[levelIndex] & 0xff)`,
entries 0 and 1. The base is 8; the current stage flags select packs 8–10.
Category 3 is checked in `Game.isTilesetStageThree` but not selected by the
current values. `Game.isAlternateModeStage` checks bit `0x100` to choose
tileset palette 1 instead of 0. This is a call-site inventory, not a claim
that every unreferenced entry is a sprite. The palette mask in
`Game.loadSpriteFromPack` selects runtime cache behavior, not an on-disk field.

## Layout

A module is a rectangular bitmap or simple drawing primitive. Frames combine
modules (or nested frames) with offsets and transform flags; animations group
frames with timing values. Palettes map stored pixel indices to colors, so the
same bitmap can appear in multiple colors without duplicating its pixel data.

The sections are contiguous and variable length. The first two bytes are
skipped by the loader; their meaning/magic is not established. In particular,
this format cannot be identified solely by those two bytes.

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Header prefix | 2 bytes at offset 0 | Skipped; meaning unverified | `Sprite.loadFromBytes` |
| Format flags | u32le at offset 2 | Selects optional fields; see below | `Sprite.loadFromBytes` |
| Module count | s16le at offset 6 | Number of module records | `Sprite.loadModules` |
| Modules | variable | See module records below | `Sprite.loadModules` |
| Fmodule count | s16le | Number of frame-to-module records | `Sprite.loadFModules` |
| Fmodules | variable | Fmodule records below | `Sprite.loadFModules` |
| Frame rectangle table | conditional | Only if flags & `0x8000` | `Sprite.loadFrames` |
| Frame count | s16le | Number of frame records | `Sprite.loadFrames` |
| Frames | variable | Frame records below | `Sprite.loadFrames` |
| Skipped frame fields | 4 or 8 bytes per frame | Entire block skipped; interpretation as precomputed bounds is unverified | `Sprite.loadFrames` |
| Aframe count | s16le | Number of animation-frame records | `Sprite.loadAFrames` |
| Aframes | 5 bytes each | Animation-frame records below | `Sprite.loadAFrames` |
| Animation count | s16le | Number of animation records | `Sprite.loadAnims` |
| Animations | 4 bytes each | Animation records below | `Sprite.loadAnims` |
| Palette and module image data | conditional | Parsed when module count > 0, flags & `0x01000000`, and bytes remain | `Sprite.loadFromBytes`, `Sprite.loadImageData` |

`Sprite.loadFromBytes` catches exceptions rather than reporting them. The extractor is
stricter: a truncated, negative-length or unsupported payload is an error.

### Observed flag masks

| Mask | Meaning in this implementation | Reader |
| --- | --- | --- |
| `0x00000002` | Allocates module image coordinate tables (combined test with `0x20`); no corresponding coordinate bytes independently consumed | `Sprite.loadModules` |
| `0x00000010` | Module width/height stored as u16le instead of u8 | `Sprite.loadModules` |
| `0x00000020` | Bitmap module X/Y stored as s16le; source-coordinate meaning unverified | `Sprite.loadModules` |
| `0x00000080` | Per-module encoded byte length is s32le instead of s16le | `Sprite.loadImageData` |
| `0x00000400` | Rect table uses s16le components rather than bytes; skipped frame block uses 8 bytes/frame rather than 4 | `Sprite.loadFrames` |
| `0x00004000` | Fmodule records include an explicit palette byte | `Sprite.loadFModules`, `Sprite.paintFrameModule` |
| `0x00008000` | Separate frame rectangle table plus per-frame rectangle counts | `Sprite.loadFrames`, `Sprite.getFrameRectCount` |
| `0x01000000` | Indexed module pixel data/palettes present | `Sprite.loadImageData`, `Sprite.buildImageCache`, `Sprite.paintModule` |

Other bits and their meanings are unverified; the observed loader must be
followed rather than interpreting them based on external format definitions.

### Modules

Each record begins with `type` (u8). The remaining fields, in order, depend on
that tag. Type values below are serialized tags, not the internal values
assigned to `moduleType` by `Sprite.loadModules`.

| Type | Subsequent fields in order | Meaning | Reader |
| --- | --- | --- | --- |
| `0x00` | conditional s16le X, Y; width, height | Bitmap; X/Y only with flag `0x20` | `Sprite.loadModules`, `Sprite.decodeModule` |
| `0xff` | u32le color; width, height | Outline rectangle | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xfe` | u32le color; width, height | Filled rectangle | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xfd` | width, height | Size-only module; no explicit shape drawing case | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xfc` | u32le color; width, height; s16le start angle, sweep angle | Outline arc | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xfb` | u32le color; width, height; s16le start angle, sweep angle | Filled arc | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xfa` | u32le color; four s16le relative coordinates | Outline triangle (origin and two additional vertices); no width/height bytes | `Sprite.loadModules`, `Sprite.paintModule` |
| `0xf9` | u32le color; four s16le relative coordinates | Filled triangle; same coordinate convention | `Sprite.loadModules`, `Sprite.paintModule` |

Dimensions are u8 unless flag `0x10` is set, then u16le (stored as shorts,
reinterpreted unsigned by `Sprite.getModuleWidth` and `Sprite.getModuleHeight`).
The shape color is a 32-bit value passed to `Graphics.setColor` (RGB, unlike
palette ARGB). Image X/Y are loaded but not consulted by the observed module
pixel decoder; their intended purpose and occurrence in the retail file are
unverified. Unknown tags have no safe interpretation. Shape primitives are
issued directly to Graphics, without applying the bitmap transform; triangle
records leave the module width/height arrays at zero. Type `0xfd` has
width/height but no drawing case, so its purpose is unverified. Shape modules
are not bitmap images; raw image sheets contain type `0x00` modules only.

### Fmodules (frame components)

Fixed record size 4 (or 5 with format flag `0x4000`).

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Module/frame index | u8 | Module number normally; nested frame number if component flags & `0x10` | `Sprite.loadFModules`, `Sprite.paintFrameModule` |
| X | s8 | Local X offset | `Sprite.loadFModules`, `Sprite.paintFrameModule`, `Sprite.getFrameFirstModuleX` |
| Y | s8 | Local Y offset | `Sprite.loadFModules`, `Sprite.paintFrameModule`, `Sprite.getFrame0ModuleY` |
| Palette | u8, if `0x4000` | Current palette override for this component | `Sprite.loadFModules`, `Sprite.paintFrameModule` |
| Component flags | u8 | Low nibble XORs drawing transform; `0x10` means nested frame | `Sprite.loadFModules`, `Sprite.paintFrameModule` |

`Sprite.paintModule` maps low three bits to MIDP transforms using
`FLIP_TO_TRANSFORM`: bits 0, 1 and 2 select horizontal flip, vertical flip and
quarter-turn respectively (flips before rotation; value 4 is 90° clockwise).
The component index is only one byte: bits 5–7 of an fmodule's
flags are not used to extend it in this reader. Their format meaning is
unverified. The low nibble is inherited via XOR but only bits 0–2 select
a bitmap transform. Parent flips negate component offsets; a concrete
module's width or height is also subtracted, whereas a nested frame is
positioned by origin.
`Sprite.getFrameWidth` / `Sprite.getFrameHeight` ask the painting method to
accumulate module bounds from the module dimensions; they do not read a
stored frame width/height or the skipped frame block. The bounds-only path
uses unrotated module dimensions and skips Graphics primitive drawing.

### Frame rectangles and frames

If flags & `0x8000`, first read the separate rectangle table:

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Rect count | s16le | Number of four-component rectangles | `Sprite.loadFrames` |
| Rectangles | 4 bytes/rect (`s8`, `s8`, `u8`, `u8`), or 8 bytes/rect (four s16le if `0x400`) | X, Y, width, height for the byte variant; short variant is stored but not used by the observed getter; interpretation unverified | `Sprite.loadFrames`, `Sprite.getFrameRect` |

After frame count, each frame record is 4 bytes plus one byte if `0x8000`:

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Fmodule count | u8 | Number of contiguous component records | `Sprite.loadFrames`, `Sprite.paintFrameAt` |
| Unknown | 1 byte | Skipped per frame; meaning unverified | `Sprite.loadFrames` |
| First fmodule | s16le | Index into global component table (not byte offset) | `Sprite.loadFrames`, `Sprite.paintFrameModule` |
| Rect count | s8, if `0x8000` | Number of rectangles for this frame; summed into prefix index | `Sprite.loadFrames`, `Sprite.getFrameRectCount` |

The skipped per-frame block follows all records, not each individual record.
For animation rectangle lookup, `Sprite.getAFrameRect` finds the aframe's frame,
passes the inherited flags XOR the aframe low nibble to
`Sprite.getFrameRect`, which loads the selected byte rectangle and reflects
its X/Y as `-offset - size` when transform bits 0/1 are set. It does not
add aframe translation, rotate the rectangle or read the stored short
rectangle variant; for that variant, an in-range lookup may leave existing
output values unchanged apart from flips.

### Aframes and animations

| Aframe field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Frame low index | u8 | Low eight bits of frame ID | `Sprite.loadAFrames`, `Sprite.getAFrameFrame`, `Sprite.paintAFrame` |
| Time | u8 | Animation duration value; `Entity.getAFrameDurationMs` multiplies by `frameTimeUnitMs` (40 ms) | `Sprite.loadAFrames`, `Sprite.getAFrameTime`, `Entity.getAFrameDurationMs` |
| X | s8 | Frame offset, negated when parent flag bit 0 is set | `Sprite.loadAFrames`, `Sprite.paintAFrame` |
| Y | s8 | Frame offset, negated when parent flag bit 1 is set | `Sprite.loadAFrames`, `Sprite.paintAFrame` |
| Flags | u8 | Bits 6–7 supply frame ID bits 8–9 (`(flags & 0xc0) << 2`); low nibble XORs inherited transform | `Sprite.loadAFrames`, `Sprite.getAFrameFrame`, `Sprite.paintAFrame` |

| Animation field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Aframe count | u8 | Number of contiguous aframe records in this animation | `Sprite.loadAnims`, `Sprite.getAFrameCount` |
| Unknown | 1 byte | Skipped per animation; meaning unverified | `Sprite.loadAnims` |
| First aframe | s16le | Index into global aframe table | `Sprite.loadAnims`, `Sprite.getAFrameFrame`, `Sprite.getAFrameTime` |

The time unit is confirmed from the entity playback code; actual duration
values and animation behavior for the retail entries remain unverified.

### Palettes and pixel blocks

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Palette format | u16le | Color representation tag | `Sprite.loadImageData` |
| Palette count | u8 | Number of palettes (game allocates up to 16) | `Sprite.loadImageData`, `Sprite.setPalette` |
| Colors per palette | u8 | `0` means 256; otherwise literal count | `Sprite.loadImageData` |
| Palette colors | palette count × color count × 2 or 4 bytes | Palette-major order, see palette table | `Sprite.loadImageData` |
| Pixel encoding tag | u16le | Encodes indices into selected palette | `Sprite.loadImageData`, `Sprite.decodePixels` |
| Per-module blocks | length + payload repeated `moduleCount` times | One block per module, including nonbitmap types; lengths s16le or s32le under `0x80` | `Sprite.loadImageData`, `Sprite.decodeModule` |

Color representation (A/R/G/B are alpha/red/green/blue):

| Tag | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| `0x8888` | u32le | ARGB8888, as-is | `Sprite.loadImageData` |
| `0x4444` | u16le | ARGB4444; replicate each nibble to 8 bits | `Sprite.loadImageData` |
| `0x5515` | u16le | A1 R5 G5 B5; alpha is 0 or 255, each RGB channel left-shifted 3 | `Sprite.loadImageData` |
| `0x6505` | u16le | RGB565; RGB channels left-shifted 3/2/3. See signed-value caveat below | `Sprite.loadImageData` |

For `0x6505`, the source appears intended to make `0xf81f` transparent, but
compares a signed `short` with the unsigned Java `char` literal `\uf81f`;
that comparison cannot be true in Java. Treat this as a code observation, not
proof of asset behavior; whether the retail file uses this tag is unverified.
The extractor preserves the observed semantics rather than silently changing
colors. `Sprite.setPalette` changes the active palette
if the requested index is less than the loaded count (the method itself
does not check for a negative index); component palette overrides assign
`currentPalette` directly in `Sprite.paintFrameModule` and persist until
changed again. Pixel data is shared across palettes.

### Pixel encodings

Pixels expand in a single row-major stream (there is no row-level padding
logic). The source tests `width × height` before starting each packet,
then writes the entire group/run without checking that count again. Packed
groups are high bits first; therefore a final group can write padding past
the logical image length into the shared buffer. The extractor emits only
the logical number of pixels.

| Tag | Payload encoding | Meaning | Reader |
| --- | --- | --- | --- |
| `0x64f0` | 1-byte packets | `b = ceil(log2(colorsPerPalette))`; low `b` bits index palette, high bits + 1 repeated pixels | `Sprite.loadImageData`, `Sprite.decodePixels` |
| `0x27f1` | 1- or 2-byte packets | Token <=127 is a literal index; token >127 gives repeat count `token - 128`, next byte index | `Sprite.decodePixels` |
| `0x56f2` | Variable-length packets | Token >127: next `token - 128` literal index bytes. Token <=127: next byte index repeated `token` times | `Sprite.decodePixels` |
| `0x1600` | 1-byte packets | Two 4-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x0400` | 1-byte packets | Four 2-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x0200` | 1-byte packets | Eight 1-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x5602` | 1 byte/pixel | Direct 8-bit palette index | `Sprite.decodePixels` |

The game uses a reusable 3000-int scratch buffer; the extractor decodes into a
bounded, correctly sized buffer and checks all indices and reads against the
module's own length. The game does not explicitly reject unknown palette or
pixel tags here; the extractor reports them. Actual occurrences, trailing padding conventions,
and validity of packet boundaries in the retail file remain unverified.

## Extractor conventions and limits

For a synthetic example, one module with dimensions 2×1, pixel tag `0x5602`,
palette [opaque red, opaque green], and payload bytes `00 01` decodes to red
then green. A frame pointing to module 0 at offset (2, 3) draws these two pixels
at X=2 and X=3 relative to the frame origin.

The output is a local palette-specific atlas of decoded bitmap modules (not a
screenshot or fully animated scene), with module index and coordinates in JSON.
The sidecar lists all modules with the on-disk type and dimensions; bitmap
modules with pixels additionally have page/X/Y coordinates. Shape modules have
color and supplemental shape coordinates where applicable but are not assigned
fake pixel data in these sheets. Frame records list component kind (module or
frame), ID, offsets, flags and optional palette override; animation sequencing
and rectangle metadata are documented but not exported. Sheet pages have the
same module layout for each palette and are at most 2048×2048. The tile
renderer may paint bitmap modules or existing component frames from the input
according to `Entity.drawLayerTiles`; primitive shape drawing is limited to the
explicitly understood shape tags. Frame transforms use the cached-image
path's source image dimensions, as the game does for tilesets. This is a data
reader and format conversion, not the game renderer or proof of pixel parity.
See [fonts.md](fonts.md) for the font-specific conventions.
