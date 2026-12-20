# Contributing

These rules apply to everyone, including AI assistants.

## Clean-room policy

- Work **only** from the retail game file you own, the exact build in
  [docs/BUILD-TARGET.md](docs/BUILD-TARGET.md).
- **Never** use, open, or reference leaked Gameloft source archives: no names, comments,
  build scripts, or file layouts from them. Every name must come from what the retail
  bytecode does.
- **Never** commit game files (the `.jar`, sprites, levels, sounds). Keep your copy in
  `game/`, which git ignores. The asset guard (`unleashed-tools guard`) blocks them.

## Zero logic drift

- Do not change game logic: physics, fixed-point math (`>> 8`, `<< 16`), random numbers,
  collision bounds, or timing, even where it looks redundant or quirky. Mark oddities with
  an `// ORIGINAL BEHAVIOR:` comment instead of "fixing" them.
- A change may never make a matching method stop matching. CI checks this on every push and
  pull request: any method that doesn't match must already be listed in
  `mappings/nonmatching.tsv` on the target branch. A method matches only when its
  instructions are identical to the original's, either straight from javac or after one of the
  ProGuard runs in `scripts/rebuild.sh` (3 passes or 1 pass); only local-variable slot numbers, and stores into
  local variables that are never read, may differ.
- A *matching aid* (a helper the original didn't have, which either does nothing or wraps code
  the original had inline, and only exists to make the ProGuard replay match) is
  allowed only when no real reconstruction is found, and must be marked in its Javadoc with
  `MATCHING AID (not original code)` and why it is needed.
- Class headers and fields must stay as in the original (verify fails otherwise). Named
  constants you add are fine: javac inlines them and the ProGuard replay removes the field.
- Code must compile with `scripts/rebuild.sh`: Java 1.3 source, Java 1.1 class files,
  CLDC 1.0 / MIDP 2.0 APIs. No generics, lambdas, streams, or reflection.

## Naming conventions

| What | Style | Examples |
| --- | --- | --- |
| Classes | `PascalCase` nouns | `Player`, `Sprite`, `GameLib` |
| Methods | `camelCase` verbs | `openPack`, `getText`, `updatePhysics` |
| Fields and variables | `camelCase` nouns | `ringCount`, `screenWidth` |
| Booleans | read as a yes/no | `paused`, `isOnGround`, `hasShield` |
| Constants | `UPPER_SNAKE_CASE` | `ANGLE_90`, `LANG_EN` |

- Name things by what the code **does**, not by guesses about the original source.
- If you are not sure, choose a plain descriptive name (`unusedMinus9999`) rather than a
  confident wrong one. Names can be improved later.
- Fixed-point values: say so in the name or a comment when it is not obvious
  (`speedFixed8` for a value with 8 fractional bits).

## Editing the source

`src/` is maintained by hand (see `src/.maintained`). Until all classes had names it was
regenerated from the retail jar by `scripts/decompile.sh`, which now refuses to overwrite it.

- **Renaming:** rename with your IDE's refactoring (it updates every caller), and record the
  name in `mappings/names.txt` (ProGuard mapping format, `clean name -> original name`) so
  `MAPPING.md` stays correct. A rename never changes the bytecode, so `verify` must report the
  same count before and after.
  ```
  GameLib -> d:
      int screenWidth -> o
      void openPack(java.lang.String) -> a
  ```
- **Matching:** change a method's source until `verify` reports it as matching. Where the
  original's optimizer inlined a small method, write that method back as its own (private or
  static) method and call it; the ProGuard pass in `scripts/rebuild.sh` inlines it again.
  `scripts/permute.sh` can search for small edits automatically.
- **Readability:** local variable names, constants, `switch` labels and Javadoc are all
  welcome; they don't change the bytecode either.

## Before submitting a change

Run these from the repository root and include the match count in your pull request:

```sh
gradle -p tools test installDist deps        # tool tests
scripts/rebuild.sh                           # compile src/ to Java 1.1 bytecode
tools/build/install/unleashed-tools/bin/unleashed-tools verify game/game.jar build/rebuilt
scripts/smoke.sh game/game.jar               # boot test in an emulator (needs Xvfb, ImageMagick)
scripts/update-progress.sh game/game.jar     # refresh the progress chart, MAPPING.md, PLATFORM.md
```

`verify` must report at least as many matching methods as `docs/PROGRESS.md`. Commit the
refreshed progress files with your change. Do not edit `MAPPING.md`, `docs/PLATFORM.md`, or
the progress files by hand.

## Commits

Work in small batches, one logical change per commit. Mark AI-made commits with an
`AI-assisted: <model>` trailer.

## License of contributions

By contributing you agree that code in `tools/`, `scripts/` and `extract/` is released under
the MIT license (`LICENSE-tools`), and documentation and name data under CC BY 4.0
(`LICENSE-docs`). No license is claimed over `src/`.
