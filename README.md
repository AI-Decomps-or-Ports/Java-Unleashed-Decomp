# Sonic Unleashed (Java Edition) Decompilation

![methods matched](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/AI-Decomps-or-Ports/Java-Unleashed-Decomp/main/docs/progress.json)

> **🚧 Work in progress.** The code decompiles, compiles back to Java 1.1 bytecode, and the
> rebuilt game boots in an emulator. **447 of 451 methods (99.11%) currently match the
> original bytecode under the verifier's comparison rules**; the remaining differences
> are documented in [docs/NONMATCHING.md](docs/NONMATCHING.md). Bytecode matching, naming
> and readability work continue. Live numbers are in the chart below and in
> [docs/PROGRESS.md](docs/PROGRESS.md).

## Status

| | Task | Status |
| --- | --- | --- |
| ✅ | Decompile, then recompile to Java 1.1 bytecode | Done: all 8 classes compile |
| ✅ | Emulator boot test (rebuild vs. original) | Passed: same final screen, pixel for pixel (not a full playthrough) |
| ✅ | Automated bytecode verifier, progress chart, `MAPPING.md`, `PLATFORM.md` | Done |
| 🚧 | Bytecode matching | 447 of 451 methods (99.11%) |
| ✅ | Class names | 8 of 8 |
| 🚧 | Field and method names | 891 of 927 (the rest are uncertain and kept as-is until their purpose is clear) |
| ⬜ | Magic numbers to named constants, `switch` state labels | Many literals and state IDs still need names |
| 🚧 | Javadoc comments | Class and selected method comments present; documentation continues |
| 🚧 | CI on GitHub | Builds, asset guard and synthetic extractor tests; retail-file verification requires private game-file access |

A decompilation of **Sonic Unleashed for J2ME mobile phones** (Gameloft, 2009): the 2D
version of Sonic Unleashed.

## What the game looks like

This repository contains no game graphics, so no screenshots are included here. To see the
original game:

- [Sonic Unleashed (mobile) on Sonic Retro](https://info.sonicretro.org/Sonic_Unleashed_(mobile))
- [All About Symbian review with screenshots](https://allaboutsymbian.com/n-gage-games/third-party/item/Sonic_Unleashed.php)
  (a larger-screen version of the game)

## Clean-room policy

- Built **only** from a legally owned copy of the retail `.jar`.
- **No leaked source code** is used or referenced, including names and file layouts. Every
  name comes from analyzing what the retail code does.
- **No copyrighted assets** are included: no `.jar`, sprites, levels, or sounds. An automatic
  guard checks tracked paths for known asset extensions and `game/` in CI. It is not a
  substitute for checking what you commit: extracted JSON, TSV, text and other payloads
  are also game data. Keep them local. You need your own copy of the game.

## Target build

Only this exact retail file is supported:

| | |
| --- | --- |
| Game | Sonic Unleashed 1.2.9 (English), Gameloft |
| Screen | **176x220** |
| Platform | J2ME, CLDC 1.0 / MIDP 2.0 |
| SHA-1 | `0e42b102ca01b7796f9c4185e11b29e49d17d0cd` |
| MD5 | `efa8e612149335b77bf575f1c388e28d` |
| Size | 246,956 bytes |

Other builds (such as 240x320) differ and are not supported yet. Screen coordinates in the
code are for 176x220. More details: [docs/BUILD-TARGET.md](docs/BUILD-TARGET.md).

## Building & verifying

### Requirements

The rebuild scripts use Bash and standard Unix command-line tools; CI uses Ubuntu.
On Windows, use a compatible environment such as WSL for these scripts.

- **JDK 21** to build and run the tools (use this as the default Java for Gradle).
- **JDK 8** to compile the game code to Java 1.1 bytecode (`-source 1.3 -target 1.1`). The
  scripts look for it at `/usr/lib/jvm/java-8-openjdk-amd64`; set `JAVA8_HOME` if it is
  elsewhere.
- **Gradle 8** (CI uses 8.14.3). The first tools build needs access to Maven Central
  to download dependencies, including CLDC 1.0 / MIDP 2.0 stubs (MicroEmulator),
  Vineflower and ProGuard.
- **Git, Bash, `zip` and `unzip`** for the repository and rebuild scripts.
  **Python 3** is needed to refresh progress documentation.
- Optional, for the emulator boot test: `Xvfb`, ImageMagick and access to the pinned
  FreeJ2ME source (downloaded/built on the first smoke test).

### Steps

Run everything from the repository root. If you only want to build the tools and
compile `src/`, you do not need the retail JAR: `gradle -p tools test installDist deps`
and `scripts/rebuild.sh` are enough. The commands below also verify the build and
optionally run the emulator comparison using your own copy.

```sh
# 1. Put your retail .jar in game/ (this folder is ignored by git).
mkdir -p game
cp /path/to/your/SonicUnleashed.jar game/game.jar

# 2. Build the tools and check that your .jar is the supported build.
gradle -p tools installDist deps
tools/build/install/unleashed-tools/bin/unleashed-tools check-target game/game.jar

# 3. Compile src/ into build/rebuilt/ and produce both optimized variants.
scripts/rebuild.sh            # javac, then the ProGuard runs

# 4. Compare the rebuilt bytecode with the original, method by method.
#    Includes current optimized variants; writes build/report.md and build/report.json.
tools/build/install/unleashed-tools/bin/unleashed-tools verify game/game.jar build/rebuilt

# 5. Optional: boot the original and the rebuild side by side in an emulator.
scripts/smoke.sh game/game.jar
```

Compare the reported match count with [docs/PROGRESS.md](docs/PROGRESS.md).
A successful command exit alone does not establish that there were no regressions.
The smoke test checks that both versions keep running and compares their final screen;
it is not a test of every level or all runtime behavior.

For the standalone extractor and its JAR-free synthetic tests, see
[extract/README.md](extract/README.md). That tool uses JDK 21 and Gradle, not the
JDK 8 game rebuild or emulator.

## Progress

![Progress: methods matched overall, over time, and by class](docs/progress.svg)

The chart counts the game's methods matched by the verifier (see
[How correctness is checked](#how-correctness-is-checked)).

## For porters and contributors

- **[docs/PORTING.md](docs/PORTING.md): start here if you want to port the game.** How the
  game is put together, what a port has to replace, and what's easy to get wrong.
- [docs/NONMATCHING.md](docs/NONMATCHING.md): methods that do not yet match under the verifier's rules, known reasons and
  matching aids. Generated automatically.
- [MAPPING.md](MAPPING.md): every clean name mapped back to its original obfuscated name.
  Generated automatically.
- [docs/PLATFORM.md](docs/PLATFORM.md): generated inventory of J2ME API references in
  the rebuilt class files. Use it as a starting point for understanding the platform
  surface. Calls stay in the original structure rather than behind a new interface;
  many are grouped in `GameLib`, `Sprite` and `Entity`.
- [docs/formats/README.md](docs/formats/README.md): byte layouts, resource roles, reader
  methods, and code-inferred format notes for porters.
- [extract/README.md](extract/README.md): standalone local extractor for your own retail
  file, with synthetic tests and no bundled assets. Retail-file extraction has not yet
  been verified end to end; see the status there.
- [CONTRIBUTING.md](CONTRIBUTING.md): the rules every change must follow.

## AI disclosure

**This decompilation was made with heavy AI assistance.** Please read this before using or
contributing to it.

### Why AI was used

I wanted a Sonic Unleashed (Java) port, but I didn't see that anyone had made
one or even started one. So I decided to make my own with ai but then I thought maybe people would like it if it’s here so I'm sharing the decompilation publicly so anyone can port the game themselves, while keeping a port to myself

### What the AI did

- Cleaned up the decompiler's output.
- Gave the obfuscated classes, fields, and methods readable names.
- Wrote comments and documented the game's data formats (ChatGPT, `docs/formats/`).
- Proposed most of the names for `Actor`, `Game` and `Player` (ChatGPT,
  `docs/naming-proposals.md`); Claude checked them and applied them through the renamer.
- Wrote the tools in `tools/`, `scripts/` and `extract/`.

The AI used was Claude (Anthropic), with ChatGPT (OpenAI) helping on some parts. Commits
containing AI-produced changes carry an `AI-assisted:` trailer naming the model.

### What I did

I directed the project, reviewed the work, and decided what goes public.

### How correctness is checked

AI output is not trusted on its own. Source changes are rebuilt and compared, **method by
method**, against the retail game's bytecode. The verifier first maps readable names back to
the original names. It compares instructions and their operands, control flow, exception
handlers and specified method flags. Local variable slots are normalized by live range,
and stores into locals that are never read are treated as discards. Debug metadata, stack-map
frames, max-stack/local limits and constant-pool layout are not compared. The verifier
does not separately compare class or field metadata, such as field constant values. A
match is therefore a normalized method-level comparison, not a byte-for-byte match of a
class file or a proof of all gameplay and platform behavior.

The retail bytecode has optimizer fingerprints consistent with ProGuard:
inlined methods, `if (...) break;` merged into a single jump, reused local variables. So the
rebuild uses two stages: `scripts/rebuild.sh` compiles `src/` with javac into
`build/rebuilt/`, then runs ProGuard 4.2 (March 2008, settings in `scripts/proguard.pro`) over
that output twice, with 3 optimization passes into `build/optimized/` and with 1 pass into
`build/optimized-1pass/`. Gameloft's exact settings aren't known, and some methods come out
identical only with one of the two. A method counts as matched if it passes the comparison in
any of the three builds. The total is a method-level union across variants, not the
match count of a single executable JAR. The current reports summarize matches and list
nonmatching methods; they do not record the matching variant for each matched method.
Several remaining differences involve optimizer instruction choices, as documented in
[docs/NONMATCHING.md](docs/NONMATCHING.md).
A few methods match only through a *matching aid*: an artificial component of the source,
marked `MATCHING AID (not original code)`, intended to reproduce the optimizer's instruction
patterns without changing game behavior. A helper may be a no-op, return a constant, or
perform real work with an added dummy result; the artificial part is not a claim about the
original source. `docs/NONMATCHING.md` lists matching aids.
Known reasons for remaining differences are recorded in `mappings/nonmatching.tsv`;
[docs/NONMATCHING.md](docs/NONMATCHING.md) lists the unmatched methods, and
[docs/PROGRESS.md](docs/PROGRESS.md) records the comparison results.

Until all classes had names, `src/` was generated by `scripts/decompile.sh`, which reshaped the decompiler's output with edits intended to preserve
behavior: swapping an if/else with the condition negated, turning a trailing `if` into an
early `return`, mirroring a comparison (`a < b` to `b > a`), and similar. Which method gets which
edit is recorded in `mappings/matchfix-*.txt` and `mappings/permuter.txt`; `scripts/permute.sh`
searches for new ones and keeps only edits that make a method match under the verifier's rules. `src/` is now
maintained by hand (see CONTRIBUTING.md).

<!-- verification statement added in Task 11 -->

## Credits

- **Gameloft**: original developer of Sonic Unleashed for mobile phones.
- **Sega**: owner of Sonic the Hedgehog and Sonic Unleashed.
- **Vineflower** and **CFR** decompilers, the **ASM** bytecode library, **JavaParser**,
  **ProGuard** (used to replay the original's optimizer), **MicroEmulator** API stubs, and the
  **FreeJ2ME** emulator.

This is an unofficial fan project. It is not affiliated with or endorsed by Gameloft or Sega.
It is not for sale and never will be.

## License

- The tools in `tools/`, `scripts/` and `extract/` are MIT-licensed (see `LICENSE-tools`).
- The documentation and name data (`README.md`, `CONTRIBUTING.md`, `MAPPING.md`, `docs/`,
  `mappings/`) are licensed CC BY 4.0 (see `LICENSE-docs`).
- No license is claimed over the reconstructed game code in `src/`. The original game and all
  of its data belong to their owners and are not included here.
