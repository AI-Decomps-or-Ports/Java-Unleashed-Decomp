# Contributing

These rules apply to everyone, including AI assistants.

## Clean-room policy

- Work **only** from the retail game file you own, the exact build in
  [docs/BUILD-TARGET.md](docs/BUILD-TARGET.md).
- **Never** use, open, or reference leaked Gameloft source archives: no names, comments,
  build scripts, or file layouts from them. Every name must come from what the retail
  bytecode does.
- **Never** commit game files (the `.jar`, sprites, levels, sounds, text or extracted
  JSON/TSV). Keep the retail file in the ignored `game/` directory and extraction
  output under the ignored `extract/out/` directory or outside the checkout.
  The asset guard (`unleashed-tools guard`) checks tracked paths for known asset
  extensions and `game/`; it does not detect all game content. Review staged changes
  before committing.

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
  CLDC 1.0 / MIDP 2.0 APIs. No generics, lambdas, streams, or reflection. The tools and the extractor use
  modern Java; see the [README build requirements](README.md#requirements).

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

## Naming array slots

Gameloft keeps much of the game's state in `int`, `short` and `byte` arrays used as records:
`params[20]` is the player's air meter, `bbox[2]` an actor's right edge, `record[2]` a level
record's kind. Every such fixed index gets a name. A `static final int` index compiles to the
same instruction as the number, so names cost nothing in matching.

- **Where names live.** In the class that owns the array's meaning, as package-private
  `static final int` constants: Actor kinds' `params`, `levelParams`, `scratchInts`, `pathData`,
  `tileCollisionResults` in `Actor`; the player's `params` in `Player` (`P_*`); level records in
  `Game` (`REC_*`); shared layouts in `Entity` (`BOX_*`, `RECT_*`, `MAP_LAYER_*`, which `Actor`
  and `Player` inherit); image cache pools in `Sprite` (`CACHE_POOL_*`). Other classes qualify
  them (`Player.P_RINGS`, `Entity.BOX_TOP`). No new classes and no new interfaces: the rebuilt
  jar keeps exactly the original's classes. The constants exist only in the javac build; the
  ProGuard replay removes them (`mappings/proguard-keep.pro` keeps only the original's members),
  so the verifier sees no extra field. Do not add names to `Constants`, an original class.
- **Style.** `UPPER_SNAKE_CASE`, prefixed by the object kind when a slot's meaning depends on
  the kind (`SWING_ANGLE`, `COLLECTIBLE_SCATTERED`, `P_AIR_LEFT`), by the array's layout when it
  is truly shared (`BOX_LEFT`, `REC_KIND`, `LP_LAYER`), and by the method that fills a shared
  output buffer (`SCRATCH_VEL_X`). Two kinds that use the same index differently get two names.
  Each name has a one-line Javadoc saying what the slot holds and where that is seen.
- **Unknown slots stay numbers.** If nothing in the code or the game shows what a slot means,
  leave the literal, end the line with `// TODO-SLOT: <what is known>` (e.g. `written 0 at
  spawn, never read`), and add a line `File.java<TAB>array<TAB>index<TAB>what is known` to
  `mappings/slot-todo.txt`. Never invent a meaning to get rid of a number.
- **"Probably" names.** A name whose meaning is inferred but not confirmed says "probably" in
  its Javadoc. It is firmed up only with evidence: a behaviour seen in the game or in a port
  running this code, cited in the Javadoc (what was done, what happened).
- **Same bytecode.** Replace `arr[5]` with `arr[NAME]`. javac folds only constant expressions:
  `i + ZERO` (a constant 0) compiles to `iconst_0; iadd`, so never add a zero offset; write
  `arr[i]` and say in a comment which slot it is. Keep the operand order of every sum, and
  parenthesize constant parts so they fold: `a[i + (1 + K)]` is `a[i + 3]`, but `a[i + 1 + K]`
  is two additions.
- **Checks.** `unleashed-tools slot-lint` fails on a numeric index into one of the arrays in
  `mappings/slot-arrays.txt` unless the line has `TODO-SLOT` and the slot is listed in
  `mappings/slot-todo.txt` (stale entries fail too). `scripts/check-bytecode.sh` proves that a
  naming change left every method's instructions as they were:
  ```sh
  scripts/rebuild.sh
  scripts/check-bytecode.sh save /tmp/before.tsv     # on the commit you start from
  # ...name slots, then:
  scripts/rebuild.sh
  scripts/check-bytecode.sh compare /tmp/before.tsv  # fails on any changed method, status or class
  ```

## Editing the source

`src/` is maintained by hand (see `src/.maintained`). Until all classes had names it was
regenerated from the retail jar by `scripts/decompile.sh`, which now refuses to overwrite it.

- **Renaming:** use your IDE's refactoring to update declarations, callers and
  overrides, then record the name in `mappings/names.txt` (ProGuard mapping format,
  `clean name -> original name`) so the verifier and `MAPPING.md` use the same names.
  Regenerate `mappings/proguard-keep.pro` after changing readable member names in the mapping;
  the optimizer uses it to preserve the corresponding readable members. After a
  rename-only change, `verify` must report the same match count before and after.
  ```
  GameLib -> d:
      int screenWidth -> o
      void openPack(java.lang.String) -> a
  ```
  From the repository root, after building the tools and checking the retail JAR
  with `check-target`, regenerate the keep rules with:

  ```sh
  tools/build/install/unleashed-tools/bin/unleashed-tools proguard-keeps game/game.jar mappings/proguard-keep.pro
  ```

- **Matching:** change a method's source until `verify` reports it as matching. Where the
  original's optimizer inlined a small method, write that method back as its own (private or
  static) method and call it; the ProGuard pass in `scripts/rebuild.sh` inlines it again.
  `scripts/permute.sh` can search for small edits automatically and may edit
  `src/` and `mappings/permuter.txt`; inspect the diff and verify its result.
- **Readability:** descriptive local names, constants, `switch` labels and Javadoc
  are welcome when they preserve behavior and matching methods. Check that
  compiler transformations (for example, constant inlining) have not caused a
  regression.

## Before submitting a change

Set up the tools and the exact target file as described in
[README.md](README.md#building--verifying). Record the baseline match count before
editing game source. Run these from the repository root before submitting a change,
and include the match count and test results in your pull request:

```sh
gradle -p tools test installDist deps
gradle -p extract check                      # synthetic tests; no retail JAR required
tools/build/install/unleashed-tools/bin/unleashed-tools guard
tools/build/install/unleashed-tools/bin/unleashed-tools slot-lint  # numbered array slots named or TODO-SLOT
tools/build/install/unleashed-tools/bin/unleashed-tools check-target game/game.jar
scripts/rebuild.sh                           # javac + both ProGuard runs
tools/build/install/unleashed-tools/bin/unleashed-tools verify game/game.jar build/rebuilt
scripts/smoke.sh game/game.jar               # emulator boot test (needs Xvfb, ImageMagick)
scripts/update-progress.sh game/game.jar     # refresh generated documentation and README figures
```

`verify` must report at least as many matching methods as the baseline in
`docs/PROGRESS.md` before the change; check the report, not just the command's
exit status. Commit refreshed progress files with your change. Do not edit
`MAPPING.md`, `docs/PLATFORM.md`, `docs/NONMATCHING.md` or the progress files by hand.

The CI tools, asset-guard, compile and extractor checks do not need access to the
retail file. Full comparison and emulator boot testing do. If you cannot run a
required check, state exactly what was not run and why in the pull request so a
maintainer can review it; do not report an unavailable check as passed.

## Commits

Work in small batches, one logical change per commit. Mark AI-made commits with an
`AI-assisted: <model>` trailer.

## License of contributions

By contributing you agree that code in `tools/`, `scripts/` and `extract/` is released under
the MIT license (`LICENSE-tools`), and documentation and name data under CC BY 4.0
(`LICENSE-docs`). No license is claimed over `src/`.
