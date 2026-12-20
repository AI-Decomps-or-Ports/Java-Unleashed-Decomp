# Sound entries (`3`) and media type references (`0`)

Scope: the documented target build, inferred from the checked-in Java readers
at revision `39766fa27dc59dd68a19efd661c3f4d9d898bde5`. No retail payload was
inspected or reproduced; actual file contents and playback are **unverified**.
Offsets in the table below are zero-based within the complete pack entry,
**including its one-byte tag**; payload-relative offset 0 corresponds to entry
offset 1.
`u8` is an unsigned byte; the sound-specific entry envelope has no multi-byte
fields. The outer pack header is little-endian (see the pack documentation).
The byte order of the inner media stream depends on its encoded format and is
**unverified** here.
The [pack documentation](packs.md) describes the outer container; the
[string table documentation](string-table.md) describes the standalone string table.

## Resource `3`: sound pack

`Game.initializeSoundEngine` opens the string table `0`, initializes audio,
and loads entries 0–3 of pack `3`. `Game.loadLevelStep` (loading step 2)
opens this pack, calls `Game.unloadLevelMusic` to unload slots 4–9, and calls
`Game.loadLevelMusic` to conditionally load a track in that range according
to stage flags. It then closes the pack. `Entity.initSound` allocates ten
sound slots. `Entity.loadSoundFromPack`, called by `Entity.loadSound`, uses
the pack entry index as the sound slot index passed to `Entity.setSoundData`.
This establishes use of indexes 0–9; the physical entry count and individual
track identities in the retail file are **unverified**.

The outer pack header and offset table are read by `GameLib.openPack` and
`GameLib.readPackOffsets`. Let `L` be the difference of the entry's two
consecutive offsets (within its physical pack file). For `L > 0`:

| Entry offset (tag included) | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | Media type index (pack entry flags) | `u8` | Zero-based index into string table `0`, not an audio codec bitmask | `GameLib.seekPackEntry`, `Entity.loadSoundFromPack`, `Entity.setSoundData` |
| 1 | Media payload | `L - 1` bytes | Opaque bytes passed as the complete input stream to the device media API; referenced string supplies the requested media type | `GameLib.readPackEntry`, `Entity.loadSoundFromPack`, `Entity.setSoundData`, `Entity.prepareChannel` |

An offset difference of zero means no bytes, not a valid tagged entry. In
that case `GameLib.seekPackEntry` does not refresh `GameLib.packEntryFlags`,
so the previous tag may remain. A length-one entry has a tag but no media
bytes. The sound loader does not explicitly check either case and does not
validate media-payload structure; an extractor must handle them independently.

For a nonempty entry, `GameLib.seekPackEntry` strips the first byte and
`GameLib.readPackEntry` returns the payload without conversion.
`Entity.loadSoundFromPack` passes that byte array and `GameLib.packEntryFlags`
to `Entity.setSoundData`, which stores them in `Entity.soundData[index]` and
`Entity.soundFormat[index]` respectively. `Entity.prepareChannel` calls
`Manager.createPlayer(new ByteArrayInputStream(soundData[slot]),
GameLib.getString(soundFormat[slot]))` using `javax.microedition.media.Manager`;
if a player is returned, it calls `realize()` and `prefetch()`.
No further game-specific header parsing, decompression, byte-order conversion,
or length prefix is consumed by this path between the pack-entry tag and the
stream passed to the device media API. How the device interprets or validates
that stream, including any internal media headers, is **unverified**.

## Resource `0`: media type lookup

This resource is not a numbered-entry pack. Its standalone layout consists of
an unsigned byte count, followed by that many unsigned byte lengths, each
immediately followed by that many UTF-8 bytes. See
[string-table.md](string-table.md) for field offsets and readers.
`Game.initializeSoundEngine` calls `GameLib.loadStringTable`;
`Entity.prepareChannel` calls `GameLib.getString` with the sound entry's
format index. If the index is at or beyond the string table count,
`GameLib.getString` returns an empty string (it also returns an empty string
if decoding throws). The table strings supply the requested MIME/media type,
not necessarily a filename extension. The actual strings, encoded media
formats (including whether they are MIDI), payload sizes, and device codec
compatibility remain **unverified** from these readers alone.

## Extractor behavior

The standalone extractor (`extract.Main`, sound-pack dispatch) skips entries
with an empty payload and resolves the media type from the string table when
the index is in range, or uses `null` otherwise. `extract.SoundExtractor.write`
checks the entry index, unsigned tag range, and nonempty payload, then copies
the payload bytes to `sounds/sound-N.ext` without transcoding. The extension
is chosen using a recognizable byte signature when available; a known
media-type alias (e.g.
standard MIDI or WAV aliases) is the fallback. If these hints conflict, the
signature wins for naming purposes. Unrecognized formats are preserved as `.bin`.
These are best-effort naming hints, not media validation and not evidence that
any particular codec occurs in this build. The exporter refuses to overwrite
an existing output file. Actual extraction from the retail JAR and playback
of the resulting files remain **unverified**.

Synthetic example: if a four-byte entry reads `02 A1 B2 C3`, then its format
index is 2, and the exported file contains the three bytes `A1 B2 C3`. If the
synthetic table describes index 2 as an unknown type, the extractor names this
entry with the `.bin` extension. This is not a valid media stream or an excerpt
from the game. Do not commit the resulting files or the input JAR.

## Runtime details (not serialized)

`Entity.initSound` allocates arrays for two playback channels (`SOUND_CHANNELS`)
and ten sound slots. It does not create device players immediately.
`Entity.prepareChannel` creates a player on demand; `Entity.startQueuedSound`
sets loop count, volume, and starts playback. `Entity.updateSound` dispatches
queued commands, and `Entity.releasePlayer` stops, deallocates and closes the
player. These queue, channel, priority, volume and loop values are maintained
in memory, not read as fields of the outer sound entries. Concurrent playback
capabilities and actual device behavior are **unverified**. There is no need
to emulate the playback engine in an offline extractor.

