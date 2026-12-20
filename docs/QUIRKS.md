# Original-behavior quirks and matching notes

This is an index of the source annotations at revision
`67326b504913ddab88496af112432c36759b6885` (English 1.2.9, 176 × 220 target)
and three additionally requested examples. Line references below are to that
revision, not necessarily to later revisions. Findings are from the maintained
decompiled Java and its call graph only. No retail JAR, assets, or leaked
source were used. Whether a particular branch or defect is encountered with
the retail assets is **unverified**; no original developer intent is assumed.

A faithful port should preserve observable source behavior, including
unusual arithmetic, guards, and error behavior. The suggestions in the
“Enhanced port” column are possible, separately documented changes for a
non-matching port, not proposed edits to this decompilation. Even an apparent
no-op can matter to bytecode identity. See [CONTRIBUTING.md](../CONTRIBUTING.md)
for the matching policy.

## Runtime behavior

These entries cover the runtime-oriented `ORIGINAL BEHAVIOR` annotations in
`Actor` and `Player`. Where the code supports a suspected defect, that
does not establish what the original author intended.

| Location (annotation line) | What the code actually does | Faithful port | Enhanced port (optional) |
| --- | --- | --- | --- |
| [Actor.updatePlayerLauncher](../src/Actor.java#L1862), line 1862 | Passes `4096` as the second argument of `Actor.setAnim`. This is a draw-flag value, not a recognized animation option; the option checks in [Actor.setAnim](../src/Actor.java#L3184) ignore that bit. Consequently this call has the same animation-option behavior as passing zero, rather than requesting play-once. | Retain that behavior, including default motion resets on an animation change. | If the desired animation is experimentally established to be one-shot, use the actual animation option; merely replacing the value with zero preserves runtime behavior but changes the bytecode. |
| [Actor.drawActor](../src/Actor.java#L2908), line 2908 | During the specified boss-state marker draw, the first marker rendering path subtracts `cameraY` from its world Y; after the marker counter becomes negative the second path subtracts `cameraX` from world Y as well as from world X (lines 2918–2919, 2931–2932). It can produce a displaced marker when the camera axes differ. | Preserve both coordinate formulas. | Suspected visual defect: use vertical camera offset for vertical position in that second path, after comparison tests. |
| [Actor.getActorContactMask](../src/Actor.java#L3614), line 3614 | The initial guard requires at least one of `CONTACT_TOP`, `CONTACT_BOTTOM`, or `CONTACT_FRONT`. A back-only request returns zero, even with `CONTACT_ALWAYS_TEST`. The back-contact test itself exists at line 3648 and can run when another qualifying side is requested. | Keep the early return and distinction between a back-only and combined request. | Include the back bit in the guard if correcting back-only detection; test callers such as `Actor.collideWithActor` and contact direction/approach rules. |
| [Actor.sampleTileCollisions](../src/Actor.java#L3858), line 3858 | Downward/ground sampling explicitly divides by zero before attempting the eighth tile in the row. Collision storage is a three-by-eight byte array (allocation at lines 942–945); slot zero stores a summary, leaving seven slots for tile codes (lines 3881–3887). The eighth tile condition throws `ArithmeticException`, rather than merely indexing beyond the array. | Preserve the seven-code capacity and exception behavior for this branch. | A robustness change could support larger bounds using a redesigned result representation; do not silently truncate codes or change the summary format without reviewing its consumers. |
| [Actor.sampleTileCollisions](../src/Actor.java#L3949), line 3949 | The separate wall probe has the same explicit eighth-tile divide-by-zero guard and stores its summary in slot zero (line 3967). | Preserve independently of the ground probe. | Apply a bounds-safe representation consistently if expanding capacity. These two explicit guards are separate annotation occurrences. |
| [Actor.advanceAlongPath](../src/Actor.java#L4145), line 4145 | Step subdivision compares the maximum absolute displacement, in pixels, to 16 first. The subsequent `> 32` and `> 64` branches cannot execute: for normal displacements the divider is 2 up through 16 pixels and 8 above 16, never 16 or 32. This affects the movement substeps that feed collision testing (lines 4154 onward). | Keep the comparison order. | A descending-threshold implementation would change the step sizes and potentially the collision/path results, so treat it as a deliberate physics change. |
| [Actor.updateScrollingBossEncounterStates](../src/Actor.java#L5380), line 5380 | In a specific scrolling-boss landing state, the companion's horizontal velocity denominator is a conditional expression whose subtraction applies only to its false arm. Both divisions (lines 5384 and 5388) are already under the `params[1] > 1` guard, so the denominator is always 29696 there; the companion Y position is not subtracted. | Preserve the constant-denominator result and integer arithmetic. | An alternative trajectory formula would need separate evidence and tests; simply moving the subtraction outside the conditional changes behavior (and may change denominator validity). No intended formula is established. |
| [Player.updateGrabbedPull](../src/Player.java#L986), line 986 | In the approach-animation branch with nonzero `velX`, two consecutive updates add and then subtract the same velocity from `xFixed` (lines 987–988). The net coordinate is unchanged even under Java integer wraparound. Actual movement follows via `Actor.moveTowardPosition` at line 996. | Preserve the net displacement; retain both operations in matching source. | Removing the redundant pair is a readability optimization in single-threaded equivalent code, not a gameplay correction. |
| [Player.applyPathMovement](../src/Player.java#L1249), line 1249 | The reversal branch for an action-chain animation writes a diagnostic to standard output, then reverses facing, resets path speed to `PATH_ACCEL`, and returns. It is not a gameplay UI message. | Preserve the control flow and, if log fidelity matters, the diagnostic. | Suppress or route the diagnostic through a configurable logger without changing the motion. |
| [Player.beginBrakeOrTurnAnimation](../src/Player.java#L1812), line 1812 | The three animation exclusions are joined with AND, then combined with an OR for not being in the turn-strike animation. Because the four animation IDs are distinct (lines 161–163, 201–203), the overall guard is always true: if already turning, the first three comparisons are true; otherwise the final comparison is true. It therefore executes the sound and brake/turn selection (lines 1814–1825) whenever invoked. | Preserve unconditional entry into that selection. | A guard excluding all four animations is a possible behavioral change; it is not a demonstrated original intent and should be evaluated against repeat braking, animation restart, and sound behavior. |
| [Player.selectPathAnimation](../src/Player.java#L2849), line 2849 | The negative-slope-step guard is unreachable at that point in the ordinary nonzero-width segment branch: the variable starts at 2 (line 2739) and is assigned only 0 or 1 before the test. If reached, the explicit integer division by zero would throw `ArithmeticException`. | Keep the reachable slope-selection behavior and preserve the unreachable guard in matching source. | Removing the unreachable guard is possible in an independent implementation, but do not alter the later orientation/inversion mapping. |
| [Player.tryAttachToPath](../src/Player.java#L2968), line 2968 | **Annotation correction, not a confirmed defect.** The comment claims that loop filtering uses the last segment's endpoints. In fact, the very next statement calls [Actor.getSegmentOrientationCode](../src/Actor.java#L4507) with the current path and segment; it calls [Actor.loadSegmentEndpoints](../src/Actor.java#L4629) before reading them (line 4508). Thus the shared endpoint fields are refreshed from the current segment before the comparisons. The directional exclusion is conditional on orientation and facing, not a universal “only from the right” rule. The loop branch also tests horizontal speed and the horizontal/vertical velocity ratio (line 2994). | Preserve the actual endpoint refresh, orientation/facing tests and speed gate. Do **not** emulate stale endpoint values based on the comment. | No stale-endpoint fix is warranted by this code. Clarify the misleading comment instead; independent behavior changes require evidence. |
| [Player.scatterRingsOrUseProtection](../src/Player.java#L3392), line 3392 | The condition that would round the ring-actor count up, `ringCount % 5 > 5`, cannot hold: Java's remainder has magnitude less than 5. The count is therefore integer division by five, with a minimum of one for nonnegative counts entering this branch and a maximum of three, plus a separate override to one when `rewardRings == 0` (lines 3391–3404). For example, a positive reward of six gives one actor rather than two. | Preserve rounding down, both limits, and the zero-reward override. | Rounding up on a nonzero positive remainder is a possible reward/scatter adjustment, not a proven intended rule. Verify recovery and reward accounting before changing it. |

## Additional examples not marked with the literal annotation

### RGB565 magenta transparency

[Sprite.loadImageData](../src/Sprite.java#L604), lines 604–615; the format
comment at line 60 and the signedness warning at lines 608–609 describe this
case. RGB565 color words are read into a signed Java `short`. The magenta
word `0xF81F` then has signed value −2017; its comparison against the positive
`int` literal 63519 cannot succeed. The transparent-alpha assignment and
`hasTransparency` update in that branch are unreachable for every signed
short, not just for magenta. The actual emitted ARGB value for that word is
`0xFFF800F8` because the code shifts the channel bits without expanding them
to the full 8-bit range. It is opaque. This is specific to this palette
reader branch; the other palette formats have their own alpha handling.

- **Faithful port:** retain opaque RGB565 magenta and the exact channel
  shifts. Do not assume a conventional chroma key or make the RGB ramps
  brighter.
- **Enhanced port:** matching the *unsigned* 16-bit word to the magenta key
  would enable the dormant transparent-alpha path, but is an intentional
  deviation. The intended color-key behavior and whether the target data
  actually uses it are unverified.

### Negative angles

[GameLib.sin](../src/GameLib.java#L486), lines 486–503 (note at line 484),
uses 256 angle units per turn. Negative inputs are negated **before** the
bitmask wraps the angle into 0–255, so ordinarily `sin(-a)` and `sin(a)` use
the same index and sign treatment. The extreme Java `Integer.MIN_VALUE`
negates to itself due to overflow but the wrap mask still yields zero. In
particular input −64 and input 64 take the same table entry; the code does
not implement conventional odd-symmetry sine. Nor should a port assume a
standard generated table or standard quadrant sign rules: the source uses
the loaded quarter-turn table directly for the first and final branches and
negates the reflected/index-shifted table values in the middle branches.
[GameLib.cos](../src/GameLib.java#L478) delegates to `sin(ANGLE_90 - angle)`,
so replacing either helper with a standard trigonometric function can change
motion. The actual retail sine table values are unverified here.

- **Faithful port:** preserve Java integer operations, index calculation,
  branch signs, and the exact input transformation with the user's own
  table data.
- **Enhanced port:** conventional signed-angle trigonometry would be a
  separate math/physics change, not a safe local correction. Compare
  callers and motion results before changing it.

### Time bonus

[Game.runLevelResultsPhase](../src/Game.java#L2042), lines 2042–2053; the
threshold fields at lines 631–632 are 300,000 and 150,000 milliseconds.
Upon entering the results phase, the integer score is:

| Measured level elapsed time | Time score |
| --- | ---: |
| Less than 150,000 ms | 10,000 |
| At least 150,000, but less than 300,000 ms | 5,000 plus 500 per complete 15,000 ms since 150,000 ms |
| At least 300,000 ms | 5,000 |

Computed examples (no retail gameplay recordings): 149,999 ms → 10,000;
150,000 ms → 5,000; 165,000 ms → 5,500; 285,000 ms → 9,500;
299,999 ms → 9,500; 300,000 ms → 5,000. The score is not globally increasing with time; it rises in steps
only within the middle interval, with downward discontinuities at both
thresholds. It contributes to the total score and rank (lines 2075–2083).

- **Faithful port:** keep the thresholds, branch order, integer truncation,
  and discontinuities.
- **Enhanced port:** a deliberately monotone-decreasing score could
  subtract the middle-interval increments from 10,000 instead. This is a
  plausible alternative, not an established original intention; it changes
  results and potentially rank.

## Static initialization and bytecode shape (not runtime defects)

These three literal annotations describe how a field is initialized, not a
known malfunction. Using a compile-time constant can change Java compiler
inlining and hence field-read instructions. The present code deliberately
uses static initialization; for a source-level or compiler-independent port
that does not require instruction identity, keeping the same value and
initialization semantics is what matters.

| Location (annotation line) | Actual behavior and evidence | Compatibility guidance |
| --- | --- | --- |
| [Entity.SOUND_CHANNELS](../src/Entity.java#L105), line 105 (static initializer, lines 106–109) | A blank static final integer is assigned 2 in a static initializer. Sound channel and queue arrays use it (lines 286–294). | Preserve the two-channel capacity. Keep field access/static initialization in matching source; a modern port may use a named constant if its startup behavior is equivalent. |
| [GameLib.ANGLE_90](../src/GameLib.java#L106), line 106 (static initializer, lines 107–110) | A blank static final integer is assigned from `GameLib.degreesToAngle(90)` after `angleUnits` is initialized to 256, yielding 64. It is used in the trigonometric helpers. | Preserve the 64-unit quarter-turn and initialization; do not replace it with mathematical radians or let the compiler inline it in matching source. |
| [GameLib.ANGLE_180](../src/GameLib.java#L112), line 112 (static initializer, lines 113–116) | Analogous assignment for 180 degrees yields 128, the half-turn value used in angle helpers. | Preserve 128 and field-read shape in matching source; an equivalent named constant outside matching code is not a bug fix. |

## Non-byte-identical method notes (not behavioral defect reports)

Four literal annotations specifically describe a compiler/optimizer
reconstruction discrepancy, not an observed gameplay difference. The
following summarizes the comments from the pinned source and distinguishes
them from claims independently checked against instructions. The actual
retail disassembly and current verifier status were **not** part of this
audit, so the reported instruction differences and claimed equivalence to
the retail bytecode remain unverified here. The comments are not proof of
a current match or a full behavioral equivalence.

| Location (annotation line) | Discrepancy reported by source annotation | Port guidance |
| --- | --- | --- |
| [Entity.drawLayer](../src/Entity.java#L698), line 698 | The source note reports a redundant addition of zero to a tile-buffer blit Y coordinate in retail bytecode, which the replay optimizer removes. | Preserve the actual destination coordinates; adding zero to an integer does not change its value. Do not treat the optimizer discrepancy as a required rendering bug. |
| [Entity.drawLayerTiles](../src/Entity.java#L872), line 872 | The note reports a loop decrement encoded using separate load/duplicate/subtract/store instructions rather than the increment-local instruction favored by the reconstruction toolchain. | Preserve the loop bounds, number/order of tile draws and counter semantics, not a particular Java compiler instruction shape in a separate port. |
| [Game.runStatePhase](../src/Game.java#L1022), line 1022 | For the stage-intro draw case, the note reports leftover argument evaluation and pair discard after inlining; the replay either removes that evaluation or discards operands differently. | Keep actual stage-phase behavior and evaluate any side effects before eliminating computations. The comment reports no runtime difference; that claim has not been independently tested here. |
| [Sprite.decodePixels](../src/Sprite.java#L1244), line 1244 | The note likewise reports separate decrement instructions instead of the local-increment instruction and an unused color-local initialization store. | Preserve the decoder's run/literal counts, pixel order and palette indexing; a dead local store is not inherently a rendering requirement. |

## Coverage

A case-insensitive search for the literal annotation across all eight Java
classes in the pinned source yielded 20 occurrences:

| Class | Literal annotation occurrences | Additional requested examples |
| --- | ---: | --- |
| Actor | 7 | — |
| Constants | 0 | — |
| Entity | 3 | — |
| Game | 1 | Time bonus |
| GameLib | 2 | Negative angles |
| GloftSOUN | 0 | — |
| Player | 6 | — |
| Sprite | 1 | RGB565 magenta |
| **Total** | **20** | **3** |

Every occurrence is indexed above: 13 runtime-oriented annotations
(including the misleading loop-endpoint comment), three static field-shape
annotations and four non-byte-identical method notes. The coverage is of
those explicitly marked sites and the three requested examples, not every
possible bug or all general matching aids in the source.
