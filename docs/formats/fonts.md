# Fonts and character maps

**Evidence:** inferred from `Game.runBootLoadPhase`, `GameLib.readPackArray`, `Sprite.setCharMap`
and the text-drawing methods, rechecked at commit
`39766fa27dc59dd68a19efd661c3f4d9d898bde5`. Retail entries, actual glyph
coverage and rendered results are **unverified**. Offsets are
relative to the pack entry payload (after its outer entry flag). Use `u8`/`s8`
for unsigned/signed bytes and `u16le`/`s16le` for little-endian 16-bit values.

## Location and outer encoding

`Game.runBootLoadPhase` opens pack `2`, loads entry 0 as a sprite
(`Game.loadSpriteFromPack`) and reads entry 1 as a typed `short[]` using `GameLib.readPackArray(1)`. It calls
`Sprite.setCharMap` on this array. Entry 0 follows the same [sprite format](sprites.md)
as other bitmap modules and frames; there is no distinct font image header.

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Array tag | u8 | Expected type bits `tag & 7 = 1` (`short[]`); bit 3 selects length width; high nibble selects element width | `GameLib.readArray` |
| Element count | u8, or u16le if tag & 8 | Number of decoded shorts | `GameLib.readArray` |
| Elements | s8 sign extended to short if `tag >> 4 = 0`, else s16le | Logical character map sequence below | `GameLib.readArray` |

This is the subset of the [general typed-array encoding](typed-arrays.md) required by the map.

## Character hash table (logical array)

Let `B` be the first decoded short. The first `1 + 2B` shorts comprise the
primary entries; additional collision groups fill the remaining slots.
Indices below count **decoded shorts**, not bytes. All fields are s16 values
because the outer array loader produces Java shorts.

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Bucket count `B` | s16 | Number of hash buckets, must be positive | `Sprite.setCharMap` |
| Primary entries | `B` pairs, each (s16 character code, s16 frame ID) | One key/value pair per bucket in ascending bucket order | `Sprite.setCharMap` |
| Additional groups | zero or more groups to end of array | Hash collisions (see below) | `Sprite.setCharMap` |

| Collision group field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Bucket index | s16 | Which primary bucket is extended | `Sprite.setCharMap` |
| Pair count `N` | s16 | Number of additional pairs | `Sprite.setCharMap` |
| Entries | `N` pairs, each (s16 character code, s16 frame ID) | Additional mappings for that bucket; preserves first primary pair, replaces any previous collision list | `Sprite.setCharMap` |

For an invented example, if the decoded short sequence is
`[2, 66, 5, 65, 4, 1, 1, 67, 6]`, bucket 0 maps code 66 to frame 5;
bucket 1 maps code 65 to frame 4 and code 67 to frame 6. Code 67 uses bucket 1
because `67 % 2 == 1`. Code 68 has no matching key and therefore uses frame 1.

Lookup (`Sprite.getCharFrame`) computes `characterCode % B` and compares the
primary key, then scans its appended pairs. If no match, it returns frame 1.
Keys are compared as Java signed shorts promoted to int against the character
code; the source gives no special handling for values above 32767. Do not
interpret unmapped bucket keys as confirmed characters. The character map stores
frame IDs, not module IDs or code points in a particular bitmap order.

## Font metrics encoded in frame components

Font frame 0 encodes metrics in otherwise ordinary frame components.

| Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Frame 0, first component Y | s8 | Negated to give `fontTop` | `Sprite.setCharMap`, `Sprite.getFrame0ModuleY` |
| Frame 0, second component Y | s8 | `fontBaseline` | `Sprite.setCharMap`, `Sprite.getFrame0ModuleY` |
| Frame 0, third component Y | s8 | Minus baseline gives `lineSpacing` | `Sprite.setCharMap`, `Sprite.getFrame0ModuleY` |
| Derived line height | integer | `fontTop + fontBaseline` | `Sprite.setCharMap`, `Sprite.getLineHeight` |
| First component X of each glyph frame | s8 | Glyph advance, not necessarily bitmap width; includes space width via character 32 | `Sprite.getFrameFirstModuleX`, `Sprite.setCharMap`, `Sprite.measureText`, `Sprite.drawText` |

`Sprite.drawString` delegates to `Sprite.drawText`, which starts from
requested Y + fontTop and applies anchor-dependent measured width/height
adjustments. It paints glyph frames at the pen position and advances using
the first component's X. Newline resets X and advances Y by lineSpacing +
lineHeight. `Sprite.setLineSpacing` can override the initially loaded
spacing at runtime. Font sprites use normal palette selection; the font's palette cache is not an extra asset.

Text rendering also recognizes in-band controls (`Sprite.measureText`,
`Sprite.drawText`): backslash followed by `_` toggles underline (draws the
frame for character 95), `^` toggles double-drawing with an extra one-pixel
advance, otherwise the following code unit's low byte minus ASCII `0` is
passed to `Sprite.setPalette`. Code unit 1 consumes the following code unit
as a palette index if less than `paletteCount` (255 restores saved palette),
and code unit 2 consumes a direct frame ID. Other code units below space
are ignored by these methods. Space and newline have dedicated handling. These are not extra glyph records
or hidden encodings of the map. The text extractor should preserve source text
without applying the drawing controls.
