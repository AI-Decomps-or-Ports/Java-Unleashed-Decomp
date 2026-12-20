# Language text pack

Scope: English 176×220 build 1.2.9. Inferred from the checked-in decompiled
readers and call sites; retail-file validation is unverified in this audit.
No retail strings or game data are reproduced here.
The [raw string table](string-table.md) uses a different record layout but also decodes strings as UTF-8.

Notation: `u8` = unsigned byte, `s32le` = signed little-endian 32-bit
integer, and offsets are relative to the start of the containing resource
or entry as noted. Indices are zero-based.

## Resource EN: language pack

`Game.runBootLoadPhase` selects English through
`GameLib.getLanguageCode(0)` and calls
`GameLib.loadText`. This loader opens a normal pack and seeks to its
entry 0, consuming the outer pack flag if the entry is nonempty before
`GameLib.readTextPack` starts. The returned payload length is not used to
bound the text reader; an offline reader should enforce that bound. The second argument to `loadText` is not
used by the visible loader. Other language codes exist in
`GameLib.getLanguageCode` but are not evidence that their resources are
present in the English build.

| Field (payload byte offset, excluding the outer flag) | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Text count (0) | s32le | Number of text IDs in the table | `GameLib.readTextPack` |
| Exclusive end offsets (4) | s32le × text count | One cumulative byte offset per text, relative to the start of the concatenated text block | `GameLib.readTextPack` |
| Concatenated text block (4 + 4 × text count) | byte × final end offset | Text bytes for all IDs; no separate terminator field is read | `GameLib.readTextPack` |

The in-memory offset array has one extra element, `offset[0] = 0`
(implicit; not stored in the file). The offsets read from the file become
`offset[1] … offset[count]`. String ID `i` spans byte offsets
`[offset[i], offset[i+1])` within the **text block**, not the pack or
the entry as a whole. The final offset doubles as the text-block byte
length. Equal consecutive offsets mean zero bytes, in which case
`GameLib.getText` returns null (rather than the empty string). Exceptions during lookup or decoding also
yield null in the game. The target runtime’s treatment of malformed UTF-8 that does not throw is unverified.

`GameLib.textEncoding` is initialized to `"UTF-8"`, and
`Game.runStartupPhase` explicitly calls `GameLib.setTextEncoding("UTF-8")` for this build. The use of
`toUpperCase` at many UI call sites is for presentation, not the storage
format. Newlines, original casing and any in-band font/layout sequences
should be preserved by an extractor; they are not part of the table
structure.

Synthetic language payload, excluding the pack flag:

```text
02 00 00 00             # count = 2
03 00 00 00             # end offset of ID 0
03 00 00 00             # end offset of ID 1
61 62 63                # text block: ID 0 = "abc", ID 1 = null
```

## Offline export convention

The extractor for these formats should preserve original IDs, including
empty entries, use UTF-8 output, and retain control characters reversibly
rather than trimming, uppercasing, or treating them as separators.
The documented export convention uses one line per ID, an ID and a tab
followed by a JSON-style quoted string (or literal `null` for empty
language-pack entries). The source-table empty string is written as
`""`. Escapes keep embedded newlines, tabs and quotes from corrupting
the line structure. This is an offline export convention, not an on-disk JAR
format. An offline reader should report invalid/truncated input and malformed UTF-8
rather than silently substituting replacement text. The extractor’s
implementation is outside this source-format audit and unverified here.
