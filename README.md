# Sonic Unleashed (Java Edition) Decompilation

<!-- Badge: replace AI-Decomps-or-Ports/Java-Unleashed-Decomp once the repository exists. -->
![methods matched](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/AI-Decomps-or-Ports/Java-Unleashed-Decomp/main/docs/progress.json)

A work-in-progress decompilation of **Sonic Unleashed for J2ME mobile phones**
(Gameloft, 2009): the 2D version of Sonic Unleashed.

This repository contains **code only**. It contains no game assets: no sprites,
sounds, levels, or game files. To use it, you need your own copy of the game.

## Progress

**Work in progress.** The code compiles and the rebuilt game boots, but most of it
still has placeholder names and much of it does not yet match the original exactly.

![Progress: methods matched overall, over time, and by class](docs/progress.svg)

The chart shows how many of the game's methods are proven to match the original
(see "How correctness is checked" below). The full per-class breakdown is in
[docs/PROGRESS.md](docs/PROGRESS.md).

## AI disclosure

**This decompilation was made with heavy AI assistance.** Please read this
before using or contributing to it.

### Why AI was used

I wanted a Sonic Unleashed (Java) port, but I didn't see that anyone had made
one or even started one. So I decided to make my own with ai but then I thought maybe people would like it if it’s here so I'm sharing the decompilation publicly so anyone can port the game themselves, while keeping a port to myself

### What the AI did

- Cleaned up the decompiler's output.
- Gave the obfuscated classes, fields, and methods readable names.
- Wrote comments and documented the game's data formats.
- Wrote the tools in `tools/` and `scripts/`.

The AI used was Claude (Anthropic), with ChatGPT (OpenAI) helping on some
parts. Commits containing AI-produced changes carry an `AI-assisted:` trailer
naming the model.

### What I did

I directed the project, reviewed the work, and tested it on real devices.

### How correctness is checked

AI output is not trusted on its own. Every change is rebuilt and compared,
**method by method**, against the bytecode of the original game. A method only
counts as matched when it is identical to the original. Any method that cannot
match is listed in `mappings/nonmatching.tsv` with the reason.

<!-- verification statement added in Task 11 -->

This decompilation is built only from a legally owned copy of the released
game. It does not use any leaked source code.

## Credits

- **Gameloft**: original developer of Sonic Unleashed for mobile phones.
- **Sega**: owner of Sonic the Hedgehog and Sonic Unleashed.
- **Vineflower** and **CFR** decompilers, and the **ASM** bytecode library.

This is an unofficial fan project. It is not affiliated with or endorsed by
Gameloft or Sega. It is not for sale and never will be.

## Target build

This decompilation targets one exact retail build, **Sonic Unleashed 1.2.9 (English),
176x220 screen**, for CLDC 1.0 / MIDP 2.0 phones. Its SHA-1 and details are in
[docs/BUILD-TARGET.md](docs/BUILD-TARGET.md). Other builds (such as 240x320) differ and are
not supported yet. Screen coordinates in the code are for 176x220.

The code is rebuilt the way the original was: Java 1.1 class files compiled against
CLDC 1.0 / MIDP 2.0 APIs.

## Porting

The code keeps Gameloft's original structure, so it can be verified against the retail
game. Calls to the phone's APIs (`javax.microedition`) are not moved behind a new
interface, because that would change the bytecode. Most of them are already grouped
in a few classes, mainly `GameLib`, `Sprite`, and the sound code in `Entity`.

- [docs/PLATFORM.md](docs/PLATFORM.md) lists every class and method that uses the phone APIs:
  the parts a port must reimplement.
- [MAPPING.md](MAPPING.md) maps every clean name back to the original obfuscated name.

## Using it

You need your own copy of the game. The exact build this decompilation targets
is identified by its SHA-1 in [docs/BUILD-TARGET.md](docs/BUILD-TARGET.md).

Build the tools (Java 21):

```
gradle -p tools installDist
```

Check that your copy is the right build:

```
tools/build/install/unleashed-tools/bin/unleashed-tools check-target path/to/your/game.jar
```

## License

The tools in `tools/` and `scripts/` are MIT-licensed (see `LICENSE-tools`).
No license is claimed over the reconstructed game code in `src/`.
