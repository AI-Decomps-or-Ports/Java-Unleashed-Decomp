# Raw string table

Scope: English 1.2.9, 176×220 target build; code-inferred. Retail-file
validation is unverified in this audit. This table is separate from the
[language text pack](text.md). Byte offsets begin at the resource's
first byte, and `u8` is an unsigned byte.

## Resource 0: short string table (raw)

`Game.initializeSoundEngine` calls `GameLib.loadStringTable("/0")`
before sound initialization.
This opens the resource directly, without the pack header described in
[packs.md](packs.md). `GameLib.loadStringTable` caches the byte arrays
and skips later loads while `stringTable` is non-null.

| Field (byte offset) | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| String count (0) | u8 | Number of strings | `GameLib.loadStringTable` |
| String byte length (variable; first at 1) | u8 | Count of bytes for the next string | `GameLib.loadStringTable` |
| String bytes (immediately following length) | byte × length | UTF-8 text for the current ID; no separate NUL terminator is read | `GameLib.loadStringTable`, `GameLib.getString` |

Repeat the last two rows exactly string count times. The length is in
**bytes**, not Unicode characters. Zero length gives an empty string;
`GameLib.getString` also returns an empty string for a nonnegative index
outside the table, or when lookup/decoding throws with a loaded table.
The target runtime’s treatment of malformed UTF-8 that does not throw is
unverified. `Entity.prepareChannel` uses a sound entry flag as
an index into this table to obtain the MIME type passed to
`Manager.createPlayer`; the actual values are only in the retail file.
The format of this table itself has no sound bytes.

Synthetic example: `02 02 48 69 00` encodes IDs 0 = "Hi" and 1 =
empty string.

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
