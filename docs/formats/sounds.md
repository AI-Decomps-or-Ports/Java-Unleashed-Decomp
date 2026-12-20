# Sound entries (`3`) and media type references (`0`)

Scope: the documented target build, inferred from the current decompiled Java
readers. No retail payload was inspected or reproduced. All offsets are in
bytes, zero-based and relative to the containing entry unless stated otherwise.
`u8` is an unsigned byte; all multi-byte fields belong to the outer pack
or the inner media stream, not the sound-specific envelope.
The [pack documentation](packs.md) describes the outer container; the
[string table documentation](string-table.md) describes the standalone string table.

## Resource `3`: sound pack

`Game.v` opens the string table `0`, initializes audio and loads entries 0–3
of pack `3`. `Game.Q` unloads and conditionally loads entries 4–9 of the same
pack. `Entity.initSound` allocates ten sound slots, and `Entity.loadSound`
uses the pack entry index as the sound slot index. This establishes use of
indexes 0–9, not the physical entry count of a particular retail file.

The outer pack header and offset table are read by `GameLib.openPack` and
`GameLib.readPackOffsets`. Let `L` be the difference of the entry's two
consecutive offsets (within its physical pack file). For `L > 0`:

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | Media type index (pack entry flags) | `u8` | Zero-based index into string table `0`, not an audio codec bitmask | `GameLib.seekPackEntry`, `Entity.loadSound` |
| 1 | Media payload | `L - 1` bytes | Complete opaque sound stream; format determined by the referenced media type string | `GameLib.readPackEntry`, `Entity.loadSound`, `Entity.prepareChannel` |

An offset difference of zero means no bytes, not a valid tagged entry. A
length-one entry has a tag but no media bytes. The sound loader does not
explicitly check either case, so an extractor must handle them independently.

`GameLib.readPackEntry` strips the first byte and returns the payload without
conversion. `Entity.loadSound` separately saves the first byte as `soundFormat`.
`Entity.prepareChannel` passes the saved byte array as an input stream and the
UTF-8 string resolved by `GameLib.getString` to `javax.microedition.media.Manager`.
There is no sound-specific header, decompression, endianness conversion, or
length prefix between the pack-entry tag and the stream handed to the device's
media decoder. Any headers internal to the media stream belong to that media
format, not to this pack format.

## Resource `0`: media type lookup

This resource is not a numbered-entry pack. Its standalone layout consists of
an unsigned byte count, followed by that many unsigned byte lengths, each
immediately followed by its length in UTF-8 bytes. See [string-table.md](string-table.md) for
field offsets and readers. `GameLib.loadStringTable` loads it in `Game.v`,
and `GameLib.getString` uses the sound entry's format index in
`Entity.prepareChannel`. The table strings supply the MIME/media type, not
necessarily a filename extension. The actual strings, audio codec mix and
payload sizes cannot be established from these readers alone.

## Extractor behavior

A generic sound exporter can copy each nonempty payload to a local file without
transcoding, naming it by its entry number. The extension is chosen using a
recognizable byte signature when available; a known media-type alias (e.g.
standard MIDI or WAV aliases) is the fallback. If these hints conflict, the
signature wins for naming purposes. Unrecognized formats are preserved as `.bin`.
These are best-effort naming hints, not media validation and not evidence that
any particular codec occurs in this build. The exporter refuses to overwrite
an existing output file.

Synthetic example: if a four-byte entry reads `02 A1 B2 C3`, then its format
index is 2, and the exported file contains the three bytes `A1 B2 C3`. If the
synthetic table describes index 2 as an unknown type, the extractor names this
entry with the `.bin` extension. This is not a valid media stream or an excerpt
from the game. Do not commit the resulting files or the input JAR.

## Runtime details (not serialized)

`Entity.initSound` creates two playback channels and ten slots. The queue,
channel IDs, priority, volume and loop state are maintained by `Entity` methods
and are not fields in the sound entries. No need to emulate the playback engine
in an offline extractor.

