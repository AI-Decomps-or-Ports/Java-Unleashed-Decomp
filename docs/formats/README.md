# Data formats: porter's reference

This reference describes the **English 1.2.9, 176×220** build identified in
[BUILD-TARGET.md](../BUILD-TARGET.md), not other editions. It is based on the
checked-in decompiled readers at commit
`353a3b698c9717b0ad1bcdcd2e44d616dc57de8e`, not leaked source. The
layouts are **code-inferred**, not newly tested against the retail file.
The relevant reader changes through `d83f347d5db146c8d29a2c1a2144770327f91072`
were also checked for format or naming changes.
No game content or extracted assets are included.

## Start here

| Guide | What you will learn |
| --- | --- |
| [Resource packs](packs.md) | Pack header, segmented resources, entry offsets, flags, resource roles |
| [Typed arrays](typed-arrays.md) | Scalar and nested numeric arrays, compact descriptors |
| [Raw string table](string-table.md) | Length-prefixed UTF-8 strings and MIME references |
| [Language text pack](text.md) | Indexed UTF-8 text, cumulative offsets, IDs and null strings |
| [Sprites](sprites.md) | Modules, frames, frame rectangles, animations, palettes, pixel encodings |
| [Fonts](fonts.md) | Character hash map, glyph frame IDs, metrics, in-band text controls |
| [Tile layers](tilemaps.md) | Level and tileset association, grid dimensions, row-major tile IDs and transform flags |
| [Collision grid](collision.md) | Packed two-bit values, indexing and observed uses |
| [Level actor records](levels.md) | Variable-length records, common fields and authored vs. runtime IDs |
| [Level task blocks](level-tasks.md) | Block layout, instruction-word structure and known limitations |
| [Sounds](sounds.md) | Format-tag lookup, media payloads and original-format export |

For a desktop Java reference implementation and local extraction instructions,
see [extract/README.md](../../extract/README.md).

## How to read these docs

- **Byte order:** `u8` / `s8` are unsigned / signed bytes;
  `u16le` / `s16le`, `u32le` / `s32le` are little-endian integers.
  Unless noted, offsets are zero-based within the pack entry **payload**,
  after removal of its one-byte entry tag. An offset in a resource header
  refers to that entire resource.
- **IDs:** all resource entry, module, frame, palette, glyph and tile indexes
  are zero-based unless the reader explicitly defines otherwise.
- **Coordinates:** pixel X increases rightward and Y downward; tile IDs and
  attribute arrays use row-major order. Signed offsets and fixed-point
  runtime values are identified where relevant.
- **Reader references:** `Class.method` uses the actual names at the
  analyzed revision. Overloads include argument types when needed.
  Names still subject to remapping may differ in later revisions.
- **Confidence:** a field directly consumed by a reader is distinguished
  from a skipped or unestablished field. Synthetic examples explain the
  encoding without containing game content. Do not assume values or meanings
  that are not established.

## Reading order for a porter

First implement the pack reader, then dispatch entries according to the
resource-role table in [packs.md](packs.md). Text, sound and sprite payloads
are independent. Tile drawing depends on a decoded sprite and the level's
palette choice. Treat tile graphics, collision codes, actor records and task
instructions as separate structures; a tile index is not a collision code.

The extractor deliberately does **not** implement gameplay, a J2ME renderer,
an emulator, or a game runtime. Some resources or fields have no consumer
identified in the examined code, and some code methods are not yet
bytecode-matched. These remain open questions for a future code/retail-file
review rather than assumptions baked into the decoder.
