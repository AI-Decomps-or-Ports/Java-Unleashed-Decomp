# Tile layers

Scope: English 176x220 target build. This layout is inferred from the
decompiled readers; retail-file validation remains **unverified**.
Offsets below are zero-based within a **pack entry payload**, after the pack
framing byte described in [packs.md](packs.md). `u8` is an unsigned byte;
`s16le` is a signed little-endian 16-bit integer.

## Where the data comes from

A level has two independently sized grids of 16×16 pixel cells, each with a
sprite supplying the graphics. `Entity.initTilemap` sets the cell dimensions to
16, regardless of the supplied size arguments; its first two arguments are
the viewport width and height in pixels, not map dimensions.

`Game.loadLevelStep` opens the level pack at file number `12 + levelIndex`
and the tileset pack at `8 + (stageTypeFlags[levelIndex] & 255)`. The tileset
palette is 1 when `Game.isAlternateModeStage(levelIndex)` is true (bit 8,
mask 0x100, of `Game.stageTypeFlags`), otherwise 0. This selection is code
metadata, not a field in a layer entry.

| Level pack | Tileset pack | Selected palette |
| --- | --- | --- |
| 12 | 8 | 0 |
| 13 | 8 | 1 |
| 14 | 9 | 0 |
| 15 | 9 | 0 |
| 16 | 9 | 0 |
| 17 | 10 | 0 |
| 18 | 10 | 1 |
| 19 | 10 | 0 |

Entries used by the loader:

| Entry index | Payload role | Reader |
| --- | --- | --- |
| 0 / 3 | Dimensions for layer 0 / 1 | `Game.loadLevelStep`, `Entity.loadLayer` |
| 1 / 4 | Cell sprite IDs for layer 0 / 1 | `Game.loadLevelStep`, `Entity.drawLayerTiles` |
| 2 / 5 | Cell attribute bytes for layer 0 / 1 | `Game.loadLevelStep`, `Entity.drawLayerTiles` |
| 6 | Purpose unverified; not read by this level loader, do not assume it is empty | — |
| 7 | Foreground collision grid | `Game.loadLevelStep`, `Game.getCollisionTileCode(int,int)`; see [collision.md](collision.md) |
| 8 | Actor records | `Game.loadLevelStep`, `Game.parseLevelActorData(byte[])`; see [levels.md](levels.md) |
| 9 | Task blocks | `Game.loadLevelStep`, `Game.startLevelTask(int)`; see [level-tasks.md](level-tasks.md) |

The reader expects the selected tileset pack to contain the sprite for
layer 0 at entry 0 and the sprite for layer 1 at entry 1. `Game.loadSpriteFromPack(Sprite,int,int,boolean,boolean)` reads
each sprite payload and calls `Sprite.load`; see [sprites.md](sprites.md).

## Dimensions entry

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | widthTiles | s16le | Number of columns | `Entity.loadLayer` |
| 2 | heightTiles | s16le | Number of rows | `Entity.loadLayer` |

Dimensions are read through `GameLib.readShortLE`; valid maps use positive
dimensions. Pixel extent is width × 16 by height × 16. No further bytes in the
dimension entry are consulted by this method.

## Cell IDs entry

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| i | tileId | u8 | ID 0–254 indexes the sprite; 255 denotes an empty cell | `Entity.drawLayerTiles` |

Index `i = x + y * widthTiles`, with (0,0) in the top-left, x increasing
right and y increasing down. There is no length field in the entry itself;
the enclosing pack supplies the byte length. The draw routine checks the
ID array's length and skips cells beyond its end.

## Cell attribute entry

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| i | flags | u8 | Sprite transform flags for cell i; the same row-major indexing as IDs | `Entity.drawLayerTiles`, `Sprite.paintModule`, `Sprite.paintFrameAt` |

When the attribute array is null, drawing uses flags 0. The level loader
passes a byte array from `GameLib.readPackEntry` (not null); a nonempty
tile that lacks its corresponding attribute byte would cause an
out-of-bounds read. Empty ID cells do not consult attributes.

For bitmap modules, bits 0 and 1 request horizontal and vertical flips;
bit 2 participates in the eight-way rotation/reflection mapping
(`Sprite.FLIP_TO_TRANSFORM`). The raw byte is passed to the sprite routines.
Any additional attribute-specific meaning beyond the sprite routines'
transform handling is unverified; preserve the whole byte.

## Drawing and scrolling

If `Sprite.getFrameCount` is zero, `Entity.drawLayerTiles` draws the tile
by module index at `(x*16, y*16)`. Otherwise the ID indexes a frame;
the routine adds 16 to the frame origin for horizontal flip (bit 0) and/or
vertical flip (bit 1), then calls `Sprite.paintFrame`. Frames may contain
multiple modules with their own offsets and transforms.

Layer 0 is configured to wrap horizontally and vertically; layer 1 is
non-wrapping. These flags come from the arguments to `Entity.loadLayer` in
`Game.loadLevelStep`, not the entries. The foreground (layer 1) determines
the level's map dimensions. Runtime scrolling, buffering, and parallax are separate
from the stored grid. The extractor represents a single finite extent per
layer, rather than repeating the scrolling background or drawing a game scene.

For a synthetic 2×1 grid, the dimension payload is `02 00 01 00`; the ID
payload `00 FF` has a first tile referencing sprite index 0 and an empty
second tile. An attribute payload of `01 00` requests horizontal flipping
of the first tile. This example is invented solely to illustrate indexing.

## Extractor representation

Each layer's JSON stores width, height, tile dimensions, palette, index
kind (module/frame), wrap flags, original byte lengths and two row-major
arrays of arrays: `tileIds` and `attributeFlags`. Values are unsigned
integers; `null` denotes a missing source byte. A null attribute array
has effective flags 0 (and a null source length). Any nonempty cell missing
a byte in a non-null attribute array is rejected, rather than rendered
with guessed flags. Bytes beyond the grid extent are not interpreted.
The corresponding PNG uses a transparent canvas at the finite grid's
pixel dimensions. The extractor refuses a layer with more than 64 million
pixels to avoid an unbounded allocation.
