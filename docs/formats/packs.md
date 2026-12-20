# Resource packs

Scope: English 176×220 build 1.2.9. Inferred from the checked-in decompiled
readers and their call sites, not from leaked source. Retail-file validation
is unverified in this audit. See [text.md](text.md) and
[string-table.md](string-table.md) for the two text formats. A pack is **not** a
ZIP archive: the JAR itself is ZIP, but the resource inside it is a separate
indexed container.

Notation: `u8`/ `s8` = unsigned/signed byte, `u16le`/`s16le` =
unsigned/signed little-endian 16-bit integer, `s32le` = signed little-endian
32-bit integer. All entry IDs are zero-based. Byte offsets are relative to
the start of the containing entry unless identified otherwise.

## Pack header (first resource only)

In `GameLib.openPack`, the requested resource name is opened at the JAR root.
Unlike some archive formats, the code reads no magic, version, compression
header, or CRC at this layer. Each multi-byte field is little-endian.

| Field (byte offset) | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Total entry count (0) | u16le | Number of global entries across segments; stored in a Java signed short, so must fit its nonnegative range | `GameLib.openPack` |
| Segment count (2) | u16le | Number of resource files that form the pack, including the base resource; likewise stored in a signed short | `GameLib.openPack` |
| First global ID per segment (4) | u16le × segment count | For ordinary zero-based entry IDs the first must be 0; each value is stored as a Java signed short. Difference between consecutive IDs gives the first segment's entry count and so on; the final segment ends at the total entry count | `GameLib.openPack`, `GameLib.readPackOffsets` |
| Segment 0 offset table (4 + 2 × segment count) | s32le × (local entry count + 1) | Absolute offsets into the **base resource**, including the trailing end offset | `GameLib.readPackOffsets` |

Each subsequent segment named `<base>.<segment number>` (starting with
`.1`) starts with its own offset table immediately at byte 0, without the
global header. The presence of split packs in the target JAR is
unverified; the reader supports them. Offsets into each segment are absolute
from the start of that particular resource, not offsets relative to the
end of the table.

## Entry layout and selection

For global ID `i`, `GameLib.seekPackEntry` searches backwards from the
last segment for its largest segment index `j` with
`firstGlobal[j] <= i`. For local ID `k = i - firstGlobal[j]`, the stored
span starts at `offset[k]` and ends just before `offset[k+1]`.
A valid span must be nonnegative in length and entirely within the segment.

| Field (byte offset) | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Entry flag (0) | u8 | Present only for nonempty spans; saved as `packEntryFlags`. For sounds, it is the index of a format string in resource `0` | `GameLib.seekPackEntry`, `Entity.loadSoundFromPack` |
| Payload (1) | byte × (span length − 1) | Format-specific data; returned unchanged without the flag | `GameLib.readPackEntry` |

An empty span has no flag or payload. At runtime the flag variable would
keep its old value for such a span; an offline reader should represent the absence of
a flag explicitly. The game can also load a typed array directly from the
payload, by `GameLib.readPackArray` (see [typed arrays](typed-arrays.md)). Do not feed the outer flag to
a sprite, layer, sound or text decoder. No decompression is seen in the
pack reader itself; some inner formats encode/compress their own data.

`GameLib.closePack` closes the stream and resets its position but preserves
the pack name; `GameLib.seekPackEntry` reopens the stream when needed,
including for backwards seeks. This behavior is an implementation detail
rather than an additional field in the data.

### Synthetic example

One segment, one entry, with two-byte payload `48 69`:

```text
01 00  01 00  00 00     # total 1, segments 1, first ID 0
0E 00 00 00             # first entry starts at file byte 14
11 00 00 00             # entry ends before file byte 17
07 48 69                # flag 7; payload 48 69
```

These bytes are invented to illustrate the layout.

## Resource roles located in code

Names here are JAR root names without the leading `/` used by the
in-game resource loader. Ranges come from the caller expressions and the
listed build's known resource names; no entry data is included.

| Resource | Role / known entries | Reader or caller |
| --- | --- | --- |
| `0` | Raw length-prefixed string table used for sound format strings, **not** a pack | `GameLib.loadStringTable`, `Game.initializeSoundEngine`, `Entity.prepareChannel` |
| `1` | Math tables: typed array 0 is `sinTable` (int[]); array 1 read and result discarded | `GameLib.loadMathTables`, `Game.runStartupPhase`, `Game.runBootLoadPhase` |
| `2` | Font sprite at entry 0, typed short[] character map at entry 1 | `Game.runBootLoadPhase`, `Sprite.setCharMap` |
| `3` | Sound data indexed by sound slot | `Entity.loadSoundFromPack`, `Game.initializeSoundEngine`, `Game.loadLevelMusic` |
| `4` | Role unverified; no explicit resource read found in the examined code | — |
| `5` | Splash, title, HUD and menu sprite data (entries 0–3 referenced) | `Game.runBootLoadPhase`, `Game.runLoadStep`, `Game.ensureTitleBackgroundLoaded` |
| `6` | Role unverified; no explicit resource read found in the examined code | — |
| `7` | Gameplay sprite bank | `Game.runRewardDisplayPhase`, `Game.loadLevelStep` |
| `8`–`10` | Tileset sprite banks: base 8 + low byte of `Game.stageTypeFlags[levelIndex]`; entries 0 and 1 are sprites | `Game.loadLevelStep` |
| `11` | Would correspond to selector 3, but the visible level table does not select it in the level-loading code; contents unverified | `Game.loadLevelStep` |
| `12`–`19` | Level packs, base 12 + level index; layer entries 0–5 and collision data entry 7, actor/path data entry 8, and task data entry 9 are read; entry 6 is unverified | `Game.loadLevelStep`, `Entity.loadLayer` |
| `999` | Role unverified; no explicit resource read found in the examined code (the literal `"999"` in `Game` is also used as a display-string initializer, not evidence of a resource read) | — |
| `EN` | English language pack; text table in entry 0 | `GameLib.loadText`, `GameLib.readTextPack`, `Game.runBootLoadPhase` |

Unclassified resources must not be treated as valid sprite or text data
without separate evidence. The roles above identify observed reader calls, not exhaustive entry inventories.
The contents of resources without an observed loader remain unverified; they
are not assumed unused.

The typed-array payload has its own [format guide](typed-arrays.md).
