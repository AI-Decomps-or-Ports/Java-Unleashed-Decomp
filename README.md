# Sonic Unleashed (Java Edition) Decompilation

![methods matched](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/AI-Decomps-or-Ports/Java-Unleashed-Decomp/main/docs/progress.json)
[![Android port](https://img.shields.io/github/v/release/AI-Decomps-or-Ports/Java-Unleashed-Port?label=Android%20port&color=03A1FB&logo=android&logoColor=white)](https://github.com/AI-Decomps-or-Ports/Java-Unleashed-Port)

> **✅ Done (v1.0 candidate).** The code decompiles, compiles back to Java 1.1 bytecode, and the rebuilt
> game boots in an emulator. **447 of 451 methods (99.11%) compile to the same instructions as
> the original** (see [How correctness is checked](#how-correctness-is-checked) for exactly what
> that means). The other 4 each differ by one instruction pattern left by Gameloft's build tools
> that no compiler or optimizer we have reproduces; see [docs/NONMATCHING.md](docs/NONMATCHING.md).
> Every local variable is named and every method has a Javadoc comment. Live numbers are in the
> chart below and in [docs/PROGRESS.md](docs/PROGRESS.md).

## Status

| | Task | Status |
| --- | --- | --- |
| ✅ | Decompile, then recompile to Java 1.1 bytecode | Done: all 8 classes compile |
| ✅ | Emulator boot test (rebuild vs. original) | Passed: same final screen, pixel for pixel (not a full playthrough) |
| ✅ | Automated bytecode verifier, progress chart, `MAPPING.md`, `PLATFORM.md` | Done |
| ✅ | Bytecode matching | 447 of 451 methods (99.11%); the other 4 can't be reproduced with the tools available |
| ✅ | Class names | 8 of 8 |
| ✅ | Field and method names | 927 of 927 (names are worked out from what the code does; ones marked "probably" in their Javadoc are less certain) |
| ✅ | Numbered array slots (`params[20]` and the like) | 1,788 of 1,802 named; 14 uses of 9 slots whose meaning is unknown are marked `TODO-SLOT` (checked by `slot-lint` in CI) |
| ✅ | Local variable names, named constants, `switch` state labels | Done for every class (a few values whose meaning is unsure stay as numbers) |
| ✅ | Javadoc comments | Every method |
| ✅ | CI on GitHub | Every push and pull request: tool tests, game-file guard, compile, full verification against the retail game, and the emulator boot test (pull requests from forks get compile and tests only, since they can't access the private game file) |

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
- **No copyrighted assets** are included: no `.jar`, sprites, levels, sounds, or the game's
  data files. An automatic check (`unleashed-tools guard`) rejects known game file types and
  the game's data file names; given the game file, as on every CI run, it also rejects any
  committed file whose bytes equal a file inside the game. It is not a substitute for checking
  what you commit: extracted JSON, TSV, text and other payloads are also game data, so keep them
  local. You need your own copy of the game.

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

The scripts use Bash and standard Unix command-line tools; CI uses Ubuntu. On Windows, use a
compatible environment such as WSL.

- **JDK 21** to build and run the tools. It must be the `java` on your `PATH` (an older
  default `java` fails with `UnsupportedClassVersionError`).
- **JDK 8** to compile the game code to Java 1.1 bytecode (`-source 1.3 -target 1.1`). The
  scripts look for it at `/usr/lib/jvm/java-8-openjdk-amd64`; set `JAVA8_HOME` if it is
  elsewhere.
- **Gradle 8** (CI uses 8.14.3). The first build needs access to Maven Central to download
  the CLDC 1.0 / MIDP 2.0 API stubs (MicroEmulator), Vineflower and ProGuard.
- `git`, `python3`, `zip` and `unzip`.
- Optional, for the emulator boot test: `Xvfb`, ImageMagick, and network access the first time
  (it downloads and builds a pinned FreeJ2ME).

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

# 3. Compile src/ to Java 1.1 bytecode (build/rebuilt/), then replay the optimizer on copies
#    (build/optimized/ with 3 passes, build/optimized-1pass/ with 1 pass).
scripts/rebuild.sh            # javac, then the ProGuard runs

# 4. Compare the rebuilt bytecode with the original, method by method.
#    Prints the match count and writes build/report.md. Fails if a class header or field
#    differs, or if the rebuild has a method the original doesn't.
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
- [docs/NONMATCHING.md](docs/NONMATCHING.md): the methods that don't match, and why, plus the
  methods that match only with a matching aid. Generated automatically.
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

## Ports

Ports built on this decompilation:

- **[Java-Unleashed-Port](https://github.com/AI-Decomps-or-Ports/Java-Unleashed-Port)**: Android (7.0 or newer). Runs this decomp's code on a
  reimplementation of the phone APIs, with touch and controller support, widescreen and 60 fps;
  loads the game's files from your own copy. Made with AI assistance, like this decomp.

Made a port of your own? Open an issue or a pull request to add it here.

## AI disclosure

**This decompilation was made with heavy AI assistance.** Please read this before using or
contributing to it.

### Why AI was used

I wanted a Sonic Unleashed (Java) port, but I didn't see that anyone had made
one or even started one. So I decided to make my own with ai but then I thought maybe people would like it if it’s here so I'm sharing the decompilation publicly so anyone can port the game themselves, and later made my port public too, so people can see the decomp working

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

AI output is not trusted on its own. Every change is rebuilt and compared, **method by
method**, against the bytecode of the original game (`unleashed-tools verify`). A method only
counts as matched when its instructions and exception handlers are identical to the
original's. Only two things about local variables may differ, because neither can change what
the code does: which slot number each variable uses, and stores into local variables that are
never read (Gameloft's optimizer left some behind). Things that don't affect what the code does
are not compared: line numbers, local variable names, stack sizes, and the order of the
constant pool. So "matches" means *the same instructions*, not a byte-for-byte identical class
file. Besides methods, every class's superclass, interfaces and flags, and every field's type,
flags and constant value must be the same as the original's, and the rebuild may not have a
method the original lacks (unless the optimizer removes it). Methods that use the old
`JSR`/`RET` instructions are never counted as matching (the retail game has none).

The retail bytecode has optimizer fingerprints consistent with ProGuard:
inlined methods, `if (...) break;` merged into a single jump, reused local variables. So the
rebuild uses two stages: `scripts/rebuild.sh` compiles `src/` with javac into
`build/rebuilt/`, then runs ProGuard 4.2 (March 2008, settings in `scripts/proguard.pro`) over
that output twice, with 3 optimization passes into `build/optimized/` and with 1 pass into
`build/optimized-1pass/`. Gameloft's exact settings aren't known, and some methods come out
identical only with one of the two. A method counts as matched if it is identical in any of the
three builds, so no single build matches all 447: plain javac matches 365, and the ProGuard
replays account for the rest. `build/report.md` lists which build each method needed. This
assumes our ProGuard replay doesn't change what the code does, which is what ProGuard is
designed for but is not something the verifier itself proves.

A few methods match only through a *matching aid*: a helper in the source, marked
`MATCHING AID (not original code)`, that wraps code the original had inline or does nothing at
all (some just return a constant), and exists only so our ProGuard replay produces the same
instructions Gameloft's optimizer did. The optimizer inlines or removes them;
`docs/NONMATCHING.md` lists every method that uses one. The 4 methods that don't match are
listed in `mappings/nonmatching.tsv` with the reason. On inspection they behave the same as the
original, but no tool proves that. Besides the instructions, a method's flags (static,
synchronized, visibility) must be the same, and each parameter must be used in the same places.

The verifier trusts the build folders on your machine; `scripts/rebuild.sh` stamps the
optimized builds so a stale one is ignored, but it can't detect files changed by hand
afterward. CI always rebuilds from scratch, and fails if a method that isn't listed as
non-matching on the target branch stops matching.

Until all classes had names, `src/` was generated by `scripts/decompile.sh`, which reshaped the decompiler's output with edits intended to preserve
behavior: swapping an if/else with the condition negated, turning a trailing `if` into an
early `return`, mirroring a comparison (`a < b` to `b > a`), and similar. Which method gets which
edit is recorded in `mappings/matchfix-*.txt` and `mappings/permuter.txt`; `scripts/permute.sh`
searches for new ones and keeps only edits that make a method match under the verifier's rules. `src/` is now
maintained by hand (see CONTRIBUTING.md).

### Verified and works

- **Matching:** 447 of 451 methods (99.11%) compile to the same instructions as the retail
  game, checked method by method by `unleashed-tools verify` (365 straight from javac, 82 after
  the ProGuard 4.2 replay of Gameloft's optimizer). Class headers and fields match too. Every
  push is re-checked on GitHub against the retail jar. The other 4 are listed in
  [docs/NONMATCHING.md](docs/NONMATCHING.md): each differs by one instruction pattern left by
  Gameloft's build tools that no compiler or ProGuard version we tried (javac 8, ProGuard 4.0
  to 4.4) reproduces; on inspection each behaves the same.
- **Runs:** in the FreeJ2ME emulator the rebuilt game boots and shows the same screen as the
  original (`scripts/smoke.sh`, on every push). In a side-by-side play-test with the same
  inputs (boot, sound prompt, title, main menu, New Game, the story screen and the first
  stretch of Lv1 Chun-nan), every menu screen was pixel-identical and gameplay followed the
  same path and ring count; the only differences were the emulators' frame timing and a
  randomly chosen loading tip. Not yet tested on real phones or a full playthrough.
- **Extractor:** run on the retail jar, it read every pack with 0 errors (sprites, tile layers,
  collision grids, text and sounds); a spot check of the output (the Lv1 Chun-nan tile layer,
  the title logo, the font) looked right. The format docs are still code-inferred.
- **Bugs found by matching:** at least one decompiler mistake (an inverted loop condition in
  `Game.showTaskDialog`) was caught because the method didn't match, and fixed.
- **Reviewed independently:** the verifier, the docs and the repository history were reviewed
  by a separate Claude instance and by ChatGPT; their findings were fixed (stricter checks,
  wider game-file guard, exact wording).
- **What this does not prove:** that our ProGuard replay preserves behavior (that is what
  ProGuard is for, but the verifier doesn't prove it), or that the 4 methods in
  `docs/NONMATCHING.md` behave exactly like the original. A few clearly labeled matching aids
  (code marked `MATCHING AID (not original code)`) exist only so the optimizer replay produces
  the retail instructions.

## Common questions about AI-made decompilations

Decompilations made with AI help draw some recurring criticisms. Short answers for this one:

- **"Does it really match?"** Matching is checked per method, by comparing instructions and
  exception handlers with the retail game's (`unleashed-tools verify`, on every push): 447 of
  451 methods are identical. Class headers and fields must match too. See
  [How correctness is checked](#how-correctness-is-checked) for exactly what is and isn't
  compared.
- **"Are the matches faked?"** Nothing is hidden. The 4 methods that don't match are left as
  they are and listed in [docs/NONMATCHING.md](docs/NONMATCHING.md) with the instruction
  pattern that differs. 15 methods match only with a *matching aid*: a small helper marked
  `MATCHING AID (not original code)` that does nothing, or returns a constant, and which the
  optimizer replay removes again. They are counted as matches, and the same file lists every
  one of them under "fake matches"; the other 432 need no such help.
- **"Where do the names come from?"** From what the code does. The retail game is obfuscated
  and has no debug information (no line numbers, no local variable names), so there are no
  symbols to recover. A name that is inferred rather than confirmed says "probably" in its
  Javadoc, and is firmed up only with evidence: a behavior seen in the game or in a port running
  this code, cited in the Javadoc.
- **"The code is full of magic numbers."** Gameloft kept much of the game's state in plain
  `int` arrays (`params[20]` is the player's air meter). These slots are named with constants
  (`params[P_AIR_LEFT]`), which compile to exactly the same instructions as the numbers.
  1,788 of the 1,802 numbered slot uses are named; the other 14 (9 slots) are marked
  `TODO-SLOT` and listed in `mappings/slot-todo.txt` with what is known about them, because
  nothing yet shows what they mean. `unleashed-tools slot-lint` fails CI on a numbered slot
  that is neither named nor listed. `scripts/check-bytecode.sh` proves that a naming change left every method's
  bytecode as it was.
- **"Is it open?"** The source, the tools, the verifier, the progress reports and the full commit
  history are public, and so is the Android port built on it.
- **"Was AI used?"** Yes, heavily, and it is disclosed: see [AI disclosure](#ai-disclosure).
  Commits with AI-made changes carry an `AI-assisted:` trailer naming the model.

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
