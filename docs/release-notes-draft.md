# Proposed v1.0 release notes — DRAFT

> **Pending maintainer and reviewer approval.** This is proposed copy for a
> repository milestone, not a published release, tag, game download, or port.
> The claims below refer to the checked-in source and reports at
> `39766fa27dc59dd68a19efd661c3f4d9d898bde5`; the verification section was updated
> after the review fixes in `bdd22a6`.

## Java Unleashed Decomp v1.0

An unofficial, clean-room decompilation research project for the J2ME edition
of **Sonic Unleashed** (Gameloft, 2009). This milestone brings together
readable Java source, method-level bytecode verification, documentation of
resource formats and platform dependencies, and a standalone local format
extractor. It is a starting point for preservation and technical research,
not a finished game or platform port.

### What is included

- Reconstructed source for all eight original classes, with descriptive names
  for all 927 original fields and methods, every local variable named, named constants for
  game states, physics values and flags, and Javadoc on every method.
- An automated method-level bytecode comparator, documented build scripts,
  optimizer replay and a record of matching and nonmatching methods.
- A [platform API reference](PLATFORM.md), [porting guide](PORTING.md),
  [name mapping](../MAPPING.md) and [object and player-state catalog](objects.md).
- [Data-format documentation](formats/README.md) based on the decompiled
  readers, covering resource packs, typed arrays, text, sprites, fonts, tile
  layers, collision data, actor and task records, and sound payloads.
- A [standalone Java 21 extractor](../extract/README.md) with synthetic tests.
  It reads a compatible, legally owned retail file locally and exports
  supported resource data. It includes no assets or game runtime.

### Verification: 447 of 451 methods (99.11%) match

The checked-in [match report](PROGRESS.md) records **447/451 (99.11%)**
method matches under the project's comparator. It compares method
instructions and exception handlers after normalizing local-variable slot
assignment and dropping stores to locals that are never read, and it checks
method flags and parameter usage. It also checks every class's superclass,
interfaces and flags and every field's type, flags and constant value, fails
on methods that only the rebuild has, and never counts a method that uses
JSR/RET (the retail game has none). Methods may match in any of the three
rebuilds: the direct `javac` output (365), or the ProGuard 4.2 replay with
three or one optimization passes (the other 82). This number is not an
assertion that any single rebuild has all 447 matches, that the rebuilt JAR
is byte-for-byte identical, or that the original source has been recovered.

Four methods remain unmatched:

| Method | Documented remaining difference |
| --- | --- |
| `Entity.drawLayer` | The optimizer removes a redundant `+ 0` kept in the retail bytecode. |
| `Entity.drawLayerTiles` | The loop-counter decrement uses a different instruction sequence. |
| `Sprite.decodePixels` | Loop-counter decrement sequences and an unused local store differ. |
| `Game.runStatePhase` | The optimizer removes or rewrites unused arguments left by inlining. |

The project attributes these differences to compiler and optimizer behavior;
these four methods are checked by inspection only, not proven to behave the same. In addition, 15 of
the matching methods require explicitly marked `MATCHING AID (not original
code)` helpers. These aids are intended to preserve otherwise harmless
optimizer leftovers, not to claim recovery of Gameloft's original source.
The complete [nonmatching and matching-aid list](NONMATCHING.md) documents
both categories.

In the FreeJ2ME emulator the rebuild boots and shows the same screen as the
original (checked on every push). A side-by-side play-test with identical
inputs, from boot through the menus into the first stage, showed
pixel-identical menus and the same gameplay path; differences were limited to
emulator frame timing and a random loading tip. This is not a full
playthrough or a real-device test. The standalone extractor, run locally on
the retail file, read every pack with 0 errors.
CI is configured to compile and check the repository, run the extractor's
synthetic tests, and perform retail-file comparisons and the boot test where
the maintainer's private verification setup is available.
The data-format notes are code-inferred; fresh retail-file extraction and
visual/audio comparisons remain unverified. Some resource roles and field
meanings remain unknown.

### Supported target and getting started

Only one exact retail file is supported: Sonic Unleashed for J2ME, version
**1.2.9**, English, **176×220**, CLDC 1.0 / MIDP 2.0. Its SHA-1 is
`0e42b102ca01b7796f9c4185e11b29e49d17d0cd` (see
[BUILD-TARGET.md](BUILD-TARGET.md)). Other versions and screen sizes are
outside this milestone's scope.

Start with the [repository README](../README.md) for build and verification
requirements, [CONTRIBUTING.md](../CONTRIBUTING.md) for clean-room and
validation rules, and the [format reference](formats/README.md) for the
resource documentation. The independent extractor's synthetic suite needs
only JDK 21 and Gradle 8 and does not require a game file:

```sh
gradle -p extract check
```

For local extractor usage, output locations and limitations, see
[extract/README.md](../extract/README.md). Bring your own legally owned retail
file. No retail JAR, graphics, sound, levels, text, or extracted data are
bundled; keep such files out of version control and do not redistribute them.
No Android, iOS, desktop, or web port is being released here.

### Credits, AI disclosure and licenses

- **Gameloft** developed the original mobile game; **Sega** owns Sonic the
  Hedgehog and Sonic Unleashed. This is an unofficial fan project, not
  affiliated with or endorsed by either company.
- The project uses Vineflower, CFR, ASM, JavaParser, ProGuard, MicroEmulator
  and FreeJ2ME.
- Development was heavily AI-assisted by Claude (Anthropic) and ChatGPT
  (OpenAI), with the maintainer directing the work, reviewing changes and
  deciding what is public. AI contributions are identified in commit
  trailers. No leaked Gameloft source was used or consulted.
- [MIT](../LICENSE-tools) applies only to the project's tools in `tools/`,
  `scripts/` and `extract/`. [CC BY 4.0](../LICENSE-docs) applies to the
  project's documentation and name data (`README.md`, `CONTRIBUTING.md`,
  `MAPPING.md`, `docs/` and `mappings/`). No license is claimed over the
  reconstructed game code in `src/` or the original game and its data.

## Proposed repository metadata (for separate maintainer approval)

**Description:** Unofficial, asset-free Sonic Unleashed J2ME 1.2.9 (176×220) decompilation research with method-level bytecode verification and format documentation.

**Suggested GitHub topics:** `sonic-unleashed`, `j2me`, `java`, `decompilation`,
`reverse-engineering`, `bytecode`, `game-preservation`, `data-formats`.

These are suggestions only; no repository metadata, tags, or releases are
changed by this draft. Before using it as release copy, recheck the exact
snapshot, match report, workflow status, license scope and remaining
limitations; publish only after the maintainer explicitly approves it.
