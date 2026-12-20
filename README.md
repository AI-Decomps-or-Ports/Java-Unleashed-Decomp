# Sonic Unleashed (Java Edition) Decompilation

![methods matched](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/AI-Decomps-or-Ports/Java-Unleashed-Decomp/main/docs/progress.json)

> **🚧 Work in progress.** The code decompiles, compiles back to Java 1.1 bytecode, and the
> rebuilt game boots in an emulator. **447 of 451 methods (99.11%) currently match the
> original bytecode exactly**; the rest differ mainly because of how Gameloft's optimizer
> rearranged the original. Matching the remaining methods, renaming variables and methods,
> extracting constants, and writing Javadoc comments are actively underway. Live numbers are
> in the chart below and in [docs/PROGRESS.md](docs/PROGRESS.md).

## Status

| | Task | Status |
| --- | --- | --- |
| ✅ | Decompile, then recompile to Java 1.1 bytecode | Done: all 8 classes compile |
| ✅ | Emulator boot test (rebuild vs. original) | Done: same screen, pixel for pixel |
| ✅ | Automated bytecode verifier, progress chart, `MAPPING.md`, `PLATFORM.md` | Done |
| 🚧 | Bytecode matching | 447 of 451 methods (99.11%) |
| ✅ | Class names | 8 of 8 |
| 🚧 | Field and method names | 891 of 927 (the rest are uncertain and kept as-is until their purpose is clear) |
| ⬜ | Magic numbers to named constants, `switch` state labels | Not started |
| ⬜ | Javadoc comments | Not started |
| 🚧 | CI on GitHub | Compiles on every push and pull request; full verification also needs the private game-file setup |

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
  check blocks them from being committed. You need your own copy of the game.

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

- **JDK 21** to build and run the tools.
- **JDK 8** to compile the game code to Java 1.1 bytecode (`-source 1.3 -target 1.1`). The
  scripts look for it at `/usr/lib/jvm/java-8-openjdk-amd64`; set `JAVA8_HOME` if it is
  elsewhere.
- **Gradle 8**. It downloads the CLDC 1.0 / MIDP 2.0 API stubs (MicroEmulator) and the
  Vineflower decompiler automatically.
- Optional, for the emulator boot test: `Xvfb` and ImageMagick.

### Steps

Run everything from the repository root.

```sh
# 1. Put your retail .jar in game/ (this folder is ignored by git).
mkdir -p game
cp /path/to/your/SonicUnleashed.jar game/game.jar

# 2. Build the tools and check that your .jar is the supported build.
gradle -p tools installDist deps
tools/build/install/unleashed-tools/bin/unleashed-tools check-target game/game.jar

# 3. Compile src/ to Java 1.1 bytecode (build/rebuilt/), then optimize a copy (build/optimized/).
scripts/rebuild.sh            # javac, then the ProGuard runs

# 4. Compare the rebuilt bytecode with the original, method by method.
#    Prints the match count and writes build/report.md.
tools/build/install/unleashed-tools/bin/unleashed-tools verify game/game.jar build/rebuilt

# 5. Optional: boot the original and the rebuild side by side in an emulator.
scripts/smoke.sh game/game.jar
```

## Progress

![Progress: methods matched overall, over time, and by class](docs/progress.svg)

The chart shows how many of the game's methods are proven to match the original (see "How
correctness is checked" below).

## For porters and contributors

- **[docs/PORTING.md](docs/PORTING.md): start here if you want to port the game.** How the
  game is put together, what a port has to replace, and what's easy to get wrong.
- [docs/NONMATCHING.md](docs/NONMATCHING.md): every method that isn't byte-identical yet, and
  why. Generated automatically.
- [MAPPING.md](MAPPING.md): every clean name mapped back to its original obfuscated name.
  Generated automatically.
- [docs/PLATFORM.md](docs/PLATFORM.md): every class and method that uses the phone's APIs
  (`javax.microedition`), which is what a port must reimplement. Generated automatically.
  The code keeps Gameloft's original structure so it can be verified, so these calls are not
  moved behind a new interface; most are already grouped in `GameLib`, `Sprite`, and the sound
  code in `Entity`.
- [docs/formats/README.md](docs/formats/README.md): byte layouts, resource roles, reader
  methods, and code-inferred format notes for porters.
- [extract/README.md](extract/README.md): standalone local extractor for your own retail
  file, with synthetic tests and no bundled assets.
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

AI output is not trusted on its own. Every change is rebuilt and compared, **method by
method**, against the bytecode of the original game. A method only counts as matched when its
instructions are identical to the original's. Only two things about local variables may
differ, because neither can change what the code does: which slot number each variable uses,
and stores into local variables that are never read (Gameloft's optimizer left some behind). Any method that cannot match is listed in `mappings/nonmatching.tsv` with the reason.

Gameloft ran the compiled game through an optimizer, and its fingerprints match ProGuard's:
inlined methods, `if (...) break;` merged into a single jump, reused local variables. So the
rebuild has two stages, like the original: `scripts/rebuild.sh` compiles `src/` with javac into
`build/rebuilt/`, then runs ProGuard 4.2 (March 2008, settings in `scripts/proguard.pro`) over
that output twice, with 3 optimization passes into `build/optimized/` and with 1 pass into
`build/optimized-1pass/`. Gameloft's exact settings aren't known, and some methods come out
identical only with one of the two. A method counts as matched if it is identical in any of the
three builds; the report says which build each method needed. Some methods still can't match, mostly
where the optimizer inlined a method that the source no longer has as a separate method (its
inliner leaves values on the operand stack while it stores a local, which javac never does).
A few methods match only through a *matching aid*: a tiny helper in the source, marked
`MATCHING AID (not original code)`, that does nothing (or returns a constant) and exists only
so our ProGuard replay keeps the same leftovers Gameloft's optimizer kept. They don't change
behavior and the optimizer removes them; `docs/NONMATCHING.md` lists every method that uses one.
Methods known to be impossible this way are listed in `mappings/nonmatching.tsv` with the
reason; the rest of the non-matching methods are still being worked on (`docs/PROGRESS.md`
lists every one). Besides the instructions, a method's flags (static, synchronized,
visibility) must be the same, and each parameter must be used in the same places.

Until all classes had names, `src/` was generated by `scripts/decompile.sh`, which reshaped the decompiler's output with edits that never
change behavior: swapping an if/else with the condition negated, turning a trailing `if` into an
early `return`, mirroring a comparison (`a < b` to `b > a`), and similar. Which method gets which
edit is recorded in `mappings/matchfix-*.txt` and `mappings/permuter.txt`; `scripts/permute.sh`
searches for new ones and keeps only edits that make a method match exactly. `src/` is now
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
