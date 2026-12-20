# Collision grid

Scope: English 176x220 target build, inferred from decompiled readers.
Retail-file behavior remains **unverified**. Pack entry 7 of a level
supplies a separate two-bit collision code for each foreground tile. See [tilemaps.md](tilemaps.md)
for locating the pack and its dimensions. Offsets are zero-based within
the payload, after the pack framing byte.

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| floor(i / 4) | packedCollisionCodes | u8 | Four 2-bit cells, least-significant pair first | `Game.loadLevelStep`, `Game.getCollisionTileCode(int,int)` |

Cell index `i = x + y * widthTiles` uses the dimensions of layer 1.
Its code is `(byteValue >>> (2 * (i % 4))) & 3`.
The packing is continuous across row boundaries (there is no per-row byte
padding); the required number of bytes for a complete grid is
`ceil(widthTiles * heightTiles / 4)`. Unused high bits in a final partial
byte are not read.

`Game.getCollisionTileCode(int,int)` returns 1 for out-of-bounds
coordinates; if an in-bounds lookup fails, the exception handler returns 0.
This fallback is runtime behavior, not another on-disk code.
`Actor.sampleTileCollisions()` samples this grid around actor bounds and
combines the resulting collision indicators:

| Code | Observed interpretation | Reader |
| --- | --- | --- |
| 0 | No collision indicator | `Actor.sampleTileCollisions()` |
| 1 | Detected from sides, from above and from below (solid indicator) | `Actor.sampleTileCollisions()` |
| 2 | Downward samples set summary bit 0x20; the player checks that bit in the bottom-contact summary and starts its death sequence. Not marked as solid in side/up samples. | `Actor.sampleTileCollisions()`, `Player.checkLethalTileContact()` |
| 3 | Nonzero sample; no separate marker in this reader. Exact semantics unverified. | `Actor.sampleTileCollisions()` |

The extractor exports the raw values, with a synthetic color key in a
one-pixel-per-cell PNG. It does not simulate actor collision or infer
the exact game semantics of code 3. No original art is needed for this view.

Synthetic example: for a 4×1 grid, byte `E4` represents codes 0, 1, 2, 3
at x = 0, 1, 2, 3 respectively.

The collision JSON records dimensions, raw code rows, source byte length
and the PNG color legend as ARGB hex values. Unlike the game fallback,
the standalone extractor rejects truncated grids so that a missing byte
is not silently misreported as terrain code 0. It ignores padding and
trailing bytes after the required grid extent.
