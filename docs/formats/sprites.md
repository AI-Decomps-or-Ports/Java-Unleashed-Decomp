# Sprite entries

**Evidence:** code-inferred from `Sprite.load`, its drawing and decoding methods,
and the pack-loading call sites in `Game`. Not tested against the retail JAR.
All byte offsets here begin at the pack entry **payload** (after the outer entry
flag, which `GameLib.seekPackEntry` consumes). Numbers are little-endian unless
specified: `u8` is an unsigned byte, `s8` is a signed byte, `u16le`/`s16le` are
unsigned/signed 16-bit integers, `u32le`/`s32le` are 32-bit integers. Counts that
are stored as Java `short` must be nonnegative for normal loading.

## Locating the format

`Game.b(Sprite,int,int,boolean,boolean)` passes `GameLib.readPackEntry(entry)`
to `Sprite.load`. The other overloads of `Game.a` delegate to that loader.
`Game.x` loads the font (`2`, entry 0) and menu sprites (`5`, entries 0–3).
`Game.Q` selects entries from sprite pack `7` (slots 0–41, with runtime
selection; `Game.F` separately uses entry 6), and chooses tileset pack
`8 + (cp[B] & 0xff)`, entries 0 and 1. The current `cp` values select packs
8–10; category 3 is checked elsewhere in `Game` but not selected by those
current values. This is a call-site inventory, not a claim that every unused
entry in those packs is a sprite. The palette mask passed by `Game.b` is a
runtime cache choice, not an on-disk field.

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
| Header prefix | 2 bytes at offset 0 | Skipped; unknown | `Sprite.load` |
| Format flags | u32le at offset 2 | Selects optional fields; see below | `Sprite.load` |
| Module count | s16le at offset 6 | Number of module records | `Sprite.load` |
| Modules | variable | See module records below | `Sprite.load` |
| Fmodule count | s16le | Number of frame-to-module records | `Sprite.load` |
| Fmodules | variable | Fmodule records below | `Sprite.load` |
| Frame rectangle table | conditional | Only if flags & `0x8000` | `Sprite.load` |
| Frame count | s16le | Number of frame records | `Sprite.load` |
| Frames | variable | Frame records below | `Sprite.load` |
| Skipped frame fields | 4 or 8 bytes per frame | Entire block skipped, possibly precomputed bounds; not used by this implementation | `Sprite.load` |
| Aframe count | s16le | Number of animation-frame records | `Sprite.load` |
| Aframes | 5 bytes each | Animation-frame records below | `Sprite.load` |
| Animation count | s16le | Number of animation records | `Sprite.load` |
| Animations | 4 bytes each | Animation records below | `Sprite.load` |
| Palette and module image data | conditional | Parsed when module count > 0, flags & `0x01000000`, and bytes remain | `Sprite.load` |

`Sprite.load` catches exceptions rather than reporting them. The extractor is
stricter: a truncated, negative-length or unsupported payload is an error.

### Observed flag masks

| Mask | Meaning in this implementation | Reader |
| --- | --- | --- |
| `0x00000002` | Allocates module image coordinate tables (combined test with `0x20`); no corresponding coordinate bytes independently consumed | `Sprite.load` |
| `0x00000010` | Module width/height stored as u16le instead of u8 | `Sprite.load` |
| `0x00000020` | Bitmap module source X/Y stored as s16le | `Sprite.load` |
| `0x00000080` | Per-module compressed byte length is s32le instead of s16le | `Sprite.load` |
| `0x00000400` | Rect table uses s16le components rather than bytes; skipped frame block uses 8 bytes/frame rather than 4 | `Sprite.load` |
| `0x00004000` | Fmodule records include an explicit palette byte | `Sprite.load`, `Sprite.paintFrameAt` |
| `0x00008000` | Separate frame rectangle table plus per-frame rectangle counts | `Sprite.load`, `Sprite.getFrameRectCount` |
| `0x01000000` | Indexed module pixel data/palettes present | `Sprite.load`, `Sprite.buildImageCache`, `Sprite.paintModule` |

Other bits are not understood from this reader; the observed loader must be
followed rather than interpreting them based on external format definitions.

### Modules

Each record begins with `type` (u8). The remaining fields, in order, depend on
that tag. Type values below are serialized tags, not the internal values
assigned to `moduleType` by `Sprite.load`.

| Type | Subsequent fields in order | Meaning | Reader |
| --- | --- | --- | --- |
| `0x00` | conditional s16le X, Y; width, height | Bitmap; X/Y only with flag `0x20` | `Sprite.load`, `Sprite.decodeModule` |
| `0xff` | u32le color; width, height | Outline rectangle | `Sprite.load`, `Sprite.paintModule` |
| `0xfe` | u32le color; width, height | Filled rectangle | `Sprite.load`, `Sprite.paintModule` |
| `0xfd` | width, height | Size-only module; no explicit shape drawing case | `Sprite.load`, `Sprite.paintModule` |
| `0xfc` | u32le color; width, height; s16le start angle, sweep angle | Outline arc | `Sprite.load`, `Sprite.paintModule` |
| `0xfb` | u32le color; width, height; s16le start angle, sweep angle | Filled arc | `Sprite.load`, `Sprite.paintModule` |
| `0xfa` | u32le color; four s16le relative coordinates | Outline triangle (origin and two additional vertices); no width/height bytes | `Sprite.load`, `Sprite.paintModule` |
| `0xf9` | u32le color; four s16le relative coordinates | Filled triangle; same coordinate convention | `Sprite.load`, `Sprite.paintModule` |

Dimensions are u8 unless flag `0x10` is set, then u16le (stored as shorts,
reinterpreted unsigned by `Sprite.getModuleWidth` and `Sprite.getModuleHeight`).
The shape color is a 32-bit value passed to `Graphics.setColor` (RGB, unlike
palette ARGB). Image X/Y are loaded but not consulted by the observed module
pixel decoder. Unknown tags have no safe interpretation. Shape modules are not
bitmap images; raw image sheets contain type `0x00` modules only.

### Fmodules (frame components)

Fixed record size 4 (or 5 with format flag `0x4000`).

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Module/frame index | u8 | Module number normally; nested frame number if component flags & `0x10` | `Sprite.paintFrameAt` |
| X | s8 | Local X offset | `Sprite.paintFrameAt`, `Sprite.getFrameFirstModuleX` |
| Y | s8 | Local Y offset | `Sprite.paintFrameAt`, `Sprite.getFrame0ModuleY` |
| Palette | u8, if `0x4000` | Current palette override for this component | `Sprite.paintFrameAt` |
| Component flags | u8 | Low nibble XORs drawing transform; `0x10` means nested frame | `Sprite.paintFrameAt` |

`Sprite.paintModule` maps low three bits to MIDP transforms using
`FLIP_TO_TRANSFORM`: bits 0, 1 and 2 select horizontal flip, vertical flip and
quarter-turn respectively (flips before rotation; value 4 is 90° clockwise).
The high two bits of an fmodule's flags are not combined with its index in
this code. Parent flips negate component offsets; a concrete module's width or
height is also subtracted, whereas a nested frame is positioned by origin.
`Sprite.getFrameWidth` / `Sprite.getFrameHeight` ask the painting method to
accumulate module bounds; they do not read stored dimensions or the skipped
frame block.

### Frame rectangles and frames

If flags & `0x8000`, first read the separate rectangle table:

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Rect count | s16le | Number of four-component rectangles | `Sprite.load` |
| Rectangles | 4 bytes/rect (`s8`, `s8`, `u8`, `u8`), or 8 bytes/rect (four s16le if `0x400`) | X, Y, width, height for the byte variant; short variant is stored but not used by the observed getter | `Sprite.load`, `Sprite.getAFrameRect` |

After frame count, each frame record is 4 bytes plus one byte if `0x8000`:

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Fmodule count | u8 | Number of contiguous component records | `Sprite.paintFrameAt` |
| Unknown | 1 byte | Skipped per frame | `Sprite.load` |
| First fmodule | s16le | Index into global component table (not byte offset) | `Sprite.paintFrameAt` |
| Rect count | s8, if `0x8000` | Number of rectangles for this frame; summed into prefix index | `Sprite.load`, `Sprite.getFrameRectCount` |

The skipped per-frame block follows all records, not each individual record.
For animation rectangle lookup, `Sprite.getAFrameRect` finds the aframe's frame,
loads the selected rectangle and reflects its X/Y as `-offset - size` when
transform bits 0/1 are set; it does not add aframe translation.

### Aframes and animations

| Aframe field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Frame low index | u8 | Low eight bits of frame ID | `Sprite.getAFrameFrame`, `Sprite.paintAFrame` |
| Time | u8 | Animation duration value; time unit not specified by sprite decoder | `Sprite.getAFrameTime` |
| X | s8 | Frame offset, negated when parent flag bit 0 is set | `Sprite.paintAFrame` |
| Y | s8 | Frame offset, negated when parent flag bit 1 is set | `Sprite.paintAFrame` |
| Flags | u8 | Bits 6–7 supply frame ID bits 8–9 (`(flags & 0xc0) << 2`); low nibble XORs inherited transform | `Sprite.getAFrameFrame`, `Sprite.paintAFrame` |

| Animation field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Aframe count | u8 | Number of contiguous aframe records in this animation | `Sprite.getAFrameCount` |
| Unknown | 1 byte | Skipped per animation | `Sprite.load` |
| First aframe | s16le | Index into global aframe table | `Sprite.getAFrameFrame`, `Sprite.getAFrameTime` |

### Palettes and pixel blocks

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Palette format | u16le | Color representation tag | `Sprite.load` |
| Palette count | u8 | Number of palettes (game allocates up to 16) | `Sprite.load`, `Sprite.setPalette` |
| Colors per palette | u8 | `0` means 256; otherwise literal count | `Sprite.load` |
| Palette colors | palette count × color count × 2 or 4 bytes | Palette-major order, see palette table | `Sprite.load` |
| Pixel encoding tag | u16le | Encodes indices into selected palette | `Sprite.load`, `Sprite.decodePixels` |
| Per-module blocks | length + payload repeated `moduleCount` times | One block per module, including nonbitmap types; lengths s16le or s32le under `0x80` | `Sprite.load`, `Sprite.decodeModule` |

Color representation (A/R/G/B are alpha/red/green/blue):

| Tag | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| `0x8888` | u32le | ARGB8888, as-is | `Sprite.load` |
| `0x4444` | u16le | ARGB4444; replicate each nibble to 8 bits | `Sprite.load` |
| `0x5515` | u16le | A1 R5 G5 B5; alpha is 0 or 255, each RGB channel left-shifted 3 | `Sprite.load` |
| `0x6505` | u16le | RGB565; RGB channels left-shifted 3/2/3. See signed-value caveat below | `Sprite.load` |

For `0x6505`, the source appears intended to make `0xf81f` transparent, but
compares a signed `short` with the unsigned Java `char` literal `\uf81f`;
that comparison cannot be true in Java. Treat this as a code observation, not
proof of asset behavior. The extractor preserves the observed semantics rather
than silently changing colors. `Sprite.setPalette` changes the active palette
if the requested index is less than the loaded count; palette overrides on
fmodules replace it while painting. Pixel data is shared across palettes.

### Pixel encodings

Pixels expand in a single row-major stream until `width × height` output pixels
exist (there is no row-level padding logic). Packed groups are high bits first;
unused indices at the end of the last group need not be emitted in an image.

| Tag | Payload encoding | Meaning | Reader |
| --- | --- | --- | --- |
| `0x64f0` | 1-byte packets | `b = ceil(log2(colorsPerPalette))`; low `b` bits index palette, high bits + 1 repeated pixels | `Sprite.load`, `Sprite.decodePixels` |
| `0x27f1` | 1- or 2-byte packets | Token <=127 is a literal index; token >127 gives repeat count `token - 128`, next byte index | `Sprite.decodePixels` |
| `0x56f2` | Variable-length packets | Token >127: next `token - 128` literal index bytes. Token <=127: next byte index repeated `token` times | `Sprite.decodePixels` |
| `0x1600` | 1-byte packets | Two 4-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x0400` | 1-byte packets | Four 2-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x0200` | 1-byte packets | Eight 1-bit indices, most-significant first | `Sprite.decodePixels` |
| `0x5602` | 1 byte/pixel | Direct 8-bit palette index | `Sprite.decodePixels` |

The game uses a reusable 3000-int scratch buffer; the extractor decodes into a
bounded, correctly sized buffer and checks all indices and reads against the
module's own length. Unknown palette or pixel tags are reported explicitly.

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
