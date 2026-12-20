# Local asset extractor

A small standalone Java 21 command-line format reader for the target build in
[docs/BUILD-TARGET.md](../docs/BUILD-TARGET.md). It requires Gradle 8 and a JDK
21 installation, but no libraries, MIDP runtime, internet access at runtime,
or compiled game source. All data is read **locally from your own copy**;
nothing is bundled or downloaded. This tool is not a game port.

## Build and run

From the repository root:

```sh
gradle -p extract check installDist
extract/build/install/unleashed-extract/bin/unleashed-extract \
    game/game.jar extract/out/my-copy
```

On Windows, run the corresponding `unleashed-extract.bat` in the same
`bin` directory. Replace the input path with your legally owned file and the
second argument with an unused output directory of your choice. The directory
must be new or empty. Within a Git checkout, use its ignored `extract/out/`
directory; an absolute directory outside all Git checkouts is also accepted.
The SHA-1 is verified against the exact target before output is created.
Other versions, languages and screen resolutions are not supported.

Never commit or redistribute extracted files, including **JSON, TSV, and
text**. They contain data from the input, even though the repository is
asset-free. Keep the original JAR under the ignored `game/` directory.
The tool does not execute code from the JAR.

## Output

| Path under your output directory | Contents |
| --- | --- |
| `sprites/pack-N-entry-I/` | PNG atlas pages for each palette, plus a JSON index of module geometry and frame components; filenames identify pack, entry, palette and page |
| `tile-layers/pack-N/layer-0.png`, `layer-1.png` | Finite background and foreground layers from the selected tileset/palette, without runtime scrolling, entities or UI |
| `tile-layers/pack-N/layer-*.json` | Dimensions, cell size (16×16), row-major tile IDs and raw attribute flags, palette, module/frame index kind and wrap settings |
| `tile-layers/pack-N/collision.png`, `collision.json` | One-pixel-per-cell false-color diagnostic and original 2-bit grid values (where present); not game artwork |
| `text/EN.tsv`, `text/0.tsv` | UTF-8 lines: numeric ID, tab, JSON-quoted string (or literal `null` for an empty language entry); line breaks, controls and original casing are preserved reversibly |
| `text/font-charmap.tsv`, `font-charmap-raw.tsv` | Bucket/pair, key and frame ID table with a lookup-bucket check, plus the original decoded short array; entries may include unmapped or placeholder keys |
| `sounds/sound-I.ext` | Pack 3 payloads copied byte-for-byte; recognizable signature/MIME hint selects extension, otherwise `.bin` |
| `report.txt` | Resource/pack inventory and output success/error summary, including absent or unclassified resources |

Sprite atlas images contain bitmap modules (not a baked animation or gameplay
scene). Geometry and frame composition are indexed independently from atlas
placement. Palettes are exported independently; tile-layer PNGs use the
palette chosen by the code. Output JSON is the extractor's interchange
format, not the game's binary layout. See the
[format docs](../docs/formats/README.md) for the reader evidence, field
layouts and remaining unknowns.

## Safety and status

This implementation is intentionally stricter than some in-game readers: it
checks resource size, lengths, offsets, indices, image allocation sizes and
unsupported encodings instead of swallowing parsing failures. Errors are
reported in `report.txt` and the command exits nonzero; other independently
readable outputs may still be present. Use a fresh directory to retry, and
don't treat incomplete output as a successful extraction. The tool does not
probe the unidentified resources 4, 6, 11 and 999 by guessing at formats.
Level actor/task records are documented but not exported as game scenes or
reimplemented as game logic.

The test suite creates **only invented** byte sequences and a temporary ZIP
file; all synthetic output is removed in cleanup. No retail archive is
required for those tests:

```sh
gradle -p extract selfTest
```

The test suite exercises offset validation, split packs, arrays, text,
palette/pixel encodings, sprite transforms, tile flags, collision bit
packing, unchanged audio payload export, safe output paths and end-to-end
dispatch. Fresh extraction against the exact retail build and visual/audio
comparison with its existing readers remain **unverified**. The format docs
mark uncertain fields rather than claiming bytecode or visual matches.

## License

The extractor's code is MIT-licensed (see [LICENSE-tools](../LICENSE-tools)). Files it
extracts come from your copy of the game and belong to their owners; do not share them.
