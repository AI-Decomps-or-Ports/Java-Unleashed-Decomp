# Object and player-state catalog

This catalog describes the meanings that can be inferred from the checked-in
decompiled Java at revision `39766fa`. It is a source-reading aid for port
maintainers, not an asset catalog or a specification for reproducing the game. No game files, artwork,
level records from the original JAR, or external source material were used.
Visual identities and names that would depend on those files remain **unverified**.

## Conventions and where to look

- **Record kind** is the kind in a level actor record (see
  [Level data](formats/levels.md)). It is not the same number as the runtime
  `Actor.type`. The loader, `Game.instantiateLevelActor(int, short[])`, selects a runtime
  type, sprite selector, and parameters. Some record kinds do not instantiate actors.
- **Type** below means the runtime integer, written in decimal.
- **State** is `Actor.state`. States are local to a type; a 1 on a collectible
  does not mean the same thing as a 1 on an enemy. Some types have no meaningful
  state switch. The labels below are descriptive, not proposed constants. An **unverified** label
  means the cited source does not establish that interpretation; actual level use
  and visual identities have not been tested.
- **Authored parameters** (`p[n]`) are indices into the payload passed to
  `Actor.initActor`, after the loader separates the common record fields.
  **Runtime parameters** (`params[n]`) are the corresponding indices in the
  instantiated actor's array, often repacked or initialized by
  `Actor.initFromParams(short[])`. They must not be confused.
- Parameter lists here identify established roles, not every array slot,
  default, unit conversion, or flag. Unlisted roles are unverified or transient.
  Animation numbers do not by themselves establish the identity of an object.

Start with [Game.java](../src/Game.java), `Game.instantiateLevelActor(int, short[])` (record
dispatch), then [Actor.java](../src/Actor.java), `Actor.createDynamicActor(int,
int, int, int, short[])`, `Actor.initActor(Actor, int, int, int, int, short[])`
and `Actor.initFromParams(short[])` / `Actor.initTypeParams(int[])`
(construction). The main behavior and
rendering dispatches are `Actor.updateActor()`, `Actor.drawActor()`, and `Actor.handleActorCollisions()` (player
contact checks). `Actor.updateBoundingBox()` prepares bounds and `Actor.onActorInteraction(Actor, int)` handles
many rewards and hit reactions. `Player.updateActor()` overrides the ordinary actor
update; see the player section below.

## Runtime type directory

This table is an index to the detailed sections. A dash in Record kind means
the type is dynamic, only referenced elsewhere, or not selected by the level
loader. It does not imply that a level record of that number is valid.

| Type | Record kind(s) | Established role | Main behavior |
| --- | --- | --- | --- |
| -2147483648 (`Integer.MIN_VALUE`) | 5, 7, 8, 15, 16, 18, 22, 23, 24, 32, 33, 36, 40; some 11 | Generic sprite / scenery / flagged collision object | `Actor.setAnimationFromParams()`, `Actor.handleActorCollisions()`, `Actor.drawActor()` |
| 37 | 102 | Spatial condition/action trigger | `Actor.updateRegionActorTrigger(boolean)` (false) |
| 38 | 103 | Spatial condition/task trigger | `Actor.updateRegionActorTrigger(boolean)` (true) |
| 39 | 104 | Actor-status condition trigger | `Actor.updateActorStateTrigger()` |
| 40 | 106 | Camera constraint region | `Actor.updateCameraBoundsTrigger()` |
| 41 | 9 | Contact-animated object (appearance unverified) | `Actor.updateProximityAnimation()` |
| 42 | 10 | Segmented swinging attachment | `Actor.updateSwingingActor()`, `Actor.positionActorAtAngle(Actor)`, `Actor.drawActor()` |
| 43 | — | Identity unverified; special bounds and visibility handling | `Actor.updateBoundingBox()`, `Actor.updateVisibility()`, `Actor.drawActor()` |
| 44 | 12 | Moving/collapsing platform | `Actor.updateMovingPlatform()`, `Actor.handleActorCollisions()` |
| 45 | 13 | Upward carrying/lifting object | `Actor.updateLiftingActor()`, `Actor.handleActorCollisions()` |
| 47 | — | Damageable support/obstacle (exact identity unverified) | `Actor.onActorInteraction(Actor, int)`, `Actor.updateBoundingBox()`, `Actor.handleActorCollisions()` |
| 48 | 20 | Enemy-group encounter controller | `Actor.updateEncounterZone()`, `Actor.drawActor()` |
| 49 | — | Transient animated effect, sometimes damaging | `Actor.updateEffectActor()`, `Actor.handleActorCollisions()` |
| 50 | 25 | Moving contact hazard | `Actor.updateRegionHazard()` |
| 51 | 26 | Checkpoint | `Actor.updateCheckpointTrigger()` |
| 52 | 7 (variant) | Ring-reward activation object | `Actor.updateRingRewardPickup()` |
| 53 | 27 | Bounded moving platform/obstacle | `Actor.updateCrushingPlatform()`, `Actor.handleActorCollisions()` |
| 54 | 28 | Touch hazard (appearance unverified) | `Actor.updateTouchHazard()` |
| 55 | 30 (usual variant) | Boss encounter actor | `Actor.updateScrollingBoss()`, `Actor.prepareScrollingBossState()`, `Actor.updateScrollingBossEncounterStates()`, `Actor.onActorInteraction(Actor, int)` |
| 56 | 31 | Identity unverified; no active type-specific update | `Actor.initFromParams(short[])`, `Actor.updateActor()` |
| 57 | — | Referenced type; unverified | `Actor.updateBoundingBox()`, `Actor.drawActor()` |
| 58 | — | Encounter falling hazard | `Actor.updateEncounterFallingHazard()`, `Actor.spawnBossFallingHazards()` |
| 59 | — | Encounter moving hazard | `Actor.updateEncounterHorizontalHazard()` |
| 60 | — | Linked boss companion | `Actor.updateBossAuxiliaryActor()`, `Actor.createBossAuxiliaryActor()` |
| 61 | 30 (variant) | Camera-relative animated sprite | `Actor.updateParallaxPosition()` |
| 62 | 34 | Encounter activation/synchronization object | `Actor.updateEncounterSwitch()` |
| 63 | — | Falling-hazard emitter | `Actor.updateFallingHazardEmitter()` |
| 64 | — | Falling hazard | `Actor.updateFallingActor()` |
| 65 | — | Animated moving hazard/projectile | `Actor.updateProjectile()` |
| 68 | — | Dynamic task-dialog display actor | `Game.showTaskDialog(int, int)` |
| 99 | — | Display helper actor | `Actor(int, int, int, int)`, `Actor.drawActor()` |
| 65537 | 1, 37 | Spring/launch object | `Actor.updatePlayerLauncher()`, `Actor.handleActorCollisions()` |
| 65538 | 11 (usual variants) | Breakable interactable (specific visual identity unverified) | `Actor.updateBreakableActor()`, `Actor.onActorInteraction(Actor, int)` |
| 65539 | 14 | Boss encounter actor | `Actor.updateLaserBoss()`, `Actor.prepareBossState()`, `Actor.onActorInteraction(Actor, int)` |
| 65540 | — | Initialized but no established active behavior | `Actor.initFromParams(short[])` |
| 65542 | 4; normalized 39 | Patrolling enemy | `Actor.updatePatrollingEnemy()`, `Actor.onActorInteraction(Actor, int)` |
| 65543 | 6 | Ring and other reward collectibles | `Actor.updateCollectibleState()`, `Actor.onActorInteraction(Actor, int)` |
| 65545 | 38 | Leaping enemy | `Actor.updateLeapingEnemy()`, `Actor.onActorInteraction(Actor, int)` |
| 65547 | 17 | Tether / hook attachment | `Actor.updatePlayerLinkActor(Actor)`, `Actor.attachPlayerLinkToActor(Actor)` |
| 65548 | 39 | Input alias normalized to enemy type 65542 | `Actor.initFromParams(short[])` |
| 196608 | 0, 19 | Player | `Player.updateActor()`, `Player.setPlayerState(int, int)` |
| 1073741824 | — | Transient animated effect | `Actor.updateEffectActor()`, `Actor.drawActor()` |

**Exceptions in the record dispatch:** kind 7 with p[1] = 3 uses 52. Kind 11 with p[1] = 20 or 21
uses the generic-object type rather than 65538. Kind 30 with p[1] = 25 uses
61 instead of 55. Kinds 100 and 101 register raw path segments via
`Game.addRawPathSegment(int[])` rather than returning an actor; 105 appends a rectangle to `Game.levelRegionRects`. Kind 106 is
instantiated only when the loader is called with slot argument -1. Other unsupported kinds return no actor in the
dispatch. Runtime type 0 is also used as a reset value, not an identified object
kind. These distinctions come from `Game.instantiateLevelActor(int, short[])`, not a sample level.

## Rewards, launch objects and progression

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 65537 — spring/launch object | No meaningful separate state switch in `Actor.updatePlayerLauncher()`; the launch and rearm status is kept in parameters. | Authored: p[0] orientation, p[1] animation variant, p[2–3] launch components, p[4] layer, p[5–6] launch modifiers. Runtime: params[0] variant, [1–2] launch components, [3–4] animation selectors, [5] player destination state, [6–7] initialization/rearm flags, [8–9] launch modifiers. The contact path changes the player's velocity/animation and state. |
| 65538 — breakable interactable | 0 setup; 1 enabled and interacts with a player hit; 3 reset after leaving its operating area. No distinct state 2 handler was found. | Authored p[0] orientation and p[1] animation variant. `Actor.updateBreakableActor()` initializes and gates interaction; `Actor.onActorInteraction(Actor, int)` reacts to hits. This supports a breakable object label; whether it is a particular item box is unverified. |
| 65543 — collectible | 1 selects reward/animation; 2 interactive (including scattered/bouncing and attracted rings); 4 collected animation/cleanup; 8 noninteractive reward display. | Authored p[0] orientation, p[1] variant, p[2] layer; optional p[3–5] repeat count and positional increment metadata read by `Game.instantiateLevelActor(int, short[])`. Runtime params[0] variant, [1] reward kind, [2] scattered flag, [3] age, [4] gravity-related value, [5] display flag, [6] attraction flag, [7–9] repeat metadata. `Actor.updateCollectibleState()` chooses reward and contact mode; `Actor.onActorInteraction(Actor, int)` actually changes player resources. |
| 51 — checkpoint | 0 inactive (contact saves); 1 activation animation; 2 activated. | Authored p[0] orientation, p[1] initial animation/activation variant, p[2] layer. `Actor.updateCheckpointTrigger()` calls `Game.saveCheckpointState()` on activation; the latter saves player and actor-record status for restart. |
| 52 — ring-reward object | 0 waits for contact; 1 activation animation and reward; 2 cleanup. | p[0] orientation and p[2] layer; record p[1] selects this special type in the loader, but its update chooses animations directly. `Actor.updateRingRewardPickup()` calls `Player.scatterRingsOrUseProtection(int, int, int)` with a positive reward amount, which creates dynamic collectible actors rather than subtracting held rings. Visual identity unverified. |

The reward selector in runtime type 65543 is distinct from its state and
animation selector. Evidence is the resource changes in
`Actor.onActorInteraction(Actor, int)` and the resource consumption in `Player.updateActor()`,
`Player.scatterRingsOrUseProtection(int, int, int)`, and `Player.applyMeteredSpeedBoost(int)`:

| params[1] | Established reward |
| --- | --- |
| 1 | Ring count and charge increment |
| 4 | Larger ring-count and charge reward |
| 2 | Charge/boost resource |
| 8 | Timed protection (contact with type 65542 redirects to the enemy hit handler; broader immunity unverified) |
| 16 | One-hit shield |
| 32 | Extra life |

Level completion is a behavior, not an independently established sprite
identity: the action branch of `Actor.updateRegionActorTrigger(boolean)` can call `Game.onLevelCompleted()`
(level success), and boss completion branches also call it. This is the
source-established goal mechanism; a specific signpost or goal sprite is
**unverified**.

## Triggers and environmental objects

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| -2147483648 — generic sprite | No type-specific state switch. | Authored p[0] orientation, p[1] animation variant, p[2] layer. `Actor.setAnimationFromParams()` and `Actor.drawActor()` handle animation/display; `Game.instantiateLevelActor(int, short[])` assigns differing flags to some record kinds and variants. Appearance and exact decorative/solid distinctions are unverified. |
| 37, 38 — spatial condition triggers | No distinct state machine. Check a region and perform a selected action. | Authored/runtime parameters include p[0–1] region size, p[2] action selector, p[3–5] monitored actor IDs, p[6–8] action target/task IDs. `Actor.updateRegionActorTrigger(boolean)` does the region checks and conditionally enables/disables actors or starts/stops tasks; checkpoint/completion actions also reside here. |
| 39 — actor-status trigger | No distinct state machine. Check actor status and perform an action. | p[0] condition/action selector, p[1–3] monitored IDs, p[4–6] target/task IDs. `Actor.updateActorStateTrigger()` inspects IDs/status and invokes actions; it is not a sprite enemy. |
| 40 — camera region | 0 outside/inactive; 1 active while entered; resets on exit. | p[0–1] camera region extent, p[2] bound-selection flags, p[3–6] trigger region geometry. `Actor.updateCameraBoundsTrigger()` and `Actor.enforceHorizontalCameraBounds(Actor)` inspect entry/exit and adjust camera limits. |
| 41 — contact-animated object | 0 idle; 1 contact-triggered animation; 2 waits/rearms. | p[0] orientation, p[1] base animation, p[2] layer. Overlap and animation completion checks in `Actor.updateProximityAnimation()` establish its behavior, not its visual identity. |
| 42 — swinging attachment | 0 available to attach; 1 attached player follows segmented swinging actor; 2 resets. | Authored p[0] base animation, p[2] layer, p[3] segment count, p[4] palette, p[5] initial swing direction. Runtime parameters include [6] angular value, [7] player segment selection, [8] angular step, [9] swing direction, [10] reset counter. `Actor.updateSwingingActor()`, `Actor.positionActorAtAngle(Actor)` and `Actor.drawChain(Graphics)` (called by `Actor.drawActor()`) provide evidence. |
| 44 — moving/collapsing platform | 0 setup; 1 wait; 2 movement; 3 collapse/removal. | Authored p[0] animation variant, p[3] axis, p[4] speed, p[5] wait, p[6] travel amount. Runtime [7–8] reference coordinates, [9] counter. `Actor.updateMovingPlatform()` updates position/duration; `Actor.handleActorCollisions()` attaches the player on contact. |
| 45 — lifting object | 1 setup; 2 idle; 4 carries player (moves upward if no boss actor exists); 8 disappear/reset; 16 return animation. | Authored p[1] carry duration, p[2] layer. Runtime [0] duration, [1–2] original position, [3] elapsed counter. `Actor.updateLiftingActor()` and `Actor.handleActorCollisions()` maintain attachment and release. Exact object identity unverified. |
| 53 — moving platform/obstacle | 0 initializes; 1 travels/reverses and can carry the player. | Authored p[1–4] movement rectangle, p[5] movement axis, p[6] direction, p[7] speed, p[8] layer. Runtime [0–3] bounds, [4] axis, [5] direction, [6] speed. `Actor.updateCrushingPlatform()` and `Actor.handleActorCollisions()` provide movement, attachment and crush/contact handling. |
| 61 — camera-relative sprite | No state-specific branch. | p[0] orientation and p[1] animation; runtime [2–3] original position in pixels. `Actor.updateParallaxPosition()` uses ordinary sprite update and camera-relative position. |
| 65547 — tether attachment | 0 hidden; 1 extending/moving; 2 returning; 3 anchored/pulling the player; 4 attachment transfer. | `Actor.initFromParams(short[])` copies its payload; runtime [3] is launch-angle-related, also transferred to player parameters. Other roles unverified. `Actor.updatePlayerLinkActor(Actor)` and `Actor.attachPlayerLinkToActor(Actor)` apply position/contact to the tether; corresponding player attachment behavior is in `Player.updateActor()`. |

## Enemies and other hazards

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 65542 — patrolling enemy | 1024 initialization; 1 patrol; 2 turn; 4 windup; 8 active movement/attack; 16 defeated knockback; 32 finish/removal; 64 return toward path; 128 recovery; 256 hit reaction; 512 combat reaction; 2048 recovery. | Authored p[0] orientation, p[1] variant, p[2–5] patrol region, p[6] layer, p[7–8] group/order identifiers, p[9] durability. Runtime [0–5] region and boundaries, [6–7] reference/return position, [8–15, 22–24] animation selectors, [16–17] group/order, [18] hit capacity, [21] special encounter flag. `Actor.updatePatrollingEnemy()` governs update; `Actor.onActorInteraction(Actor, int)` changes durability/state; `Actor.updateEncounterZone()` consumes group/order information. |
| 65545 — leaping enemy | 1 waits; 2 leap or hit movement; 4 defeat animation. | Authored p[0] orientation, p[2–5] activation/movement region, p[6] layer. Runtime [0–3] region, [4] defeat/hit flag. `Actor.updateLeapingEnemy()` and `Actor.onActorInteraction(Actor, int)` establish leap and hit reactions. Specific species or enemy name unverified. |
| 48 — enemy-group controller | 0 watches group/region; 1 appearance; 2 completion/retry; 3 fade/cleanup. | Authored p[1–4] region geometry, p[5] group/limit, p[6] layer. Runtime [0–3] region, [4–5] group progression/limit, [7] count, [8–15] display/position bookkeeping. `Actor.updateEncounterZone()` references enemy params[16–17] and handles progression. |
| 49 — transient effect | No separate state switch; removes when animation completes. | Constructed through `Actor.spawnAnimatedActor(int, int, int, int, int, int, int)` with animation/position/display inputs. `Actor.updateEffectActor()` handles cleanup, and the flag-gated `Actor.collideWithLinkedActors()` path can damage a linked actor or the player on contact with a type-49 actor. |
| 50 — moving hazard | 0 waits for activation and can hurt on contact; 1 starts animation; 2 moves. Contact in states 1 or 2 enters the player death state directly. | Authored p[1–4] region geometry and p[5] layer, runtime [0–3] bounds. `Actor.updateRegionHazard()` checks region and contact, calls player hit handling in state 0, and sets player state 20 in states 1/2. |
| 54 — touch hazard | 0 setup; 2 active contact hazard. | p[0] orientation and p[1] animation variant. Other roles unverified. `Actor.updateTouchHazard()` checks overlap, hurts the player and includes stage-dependent cleanup. |
| 58 — falling hazard | 1 setup/linked-group selection; 2 waits for encounter; 4 activation; 8 travel; 16 impact animation; 32 cleanup/group completion; 64 finished/hidden. | Authored/creation p[0] animation and p[1] linked group index or sentinel. `Actor.updateEncounterFallingHazard()` handles movement and group participation; `Actor.spawnBossFallingHazards()` creates linked hazards. |
| 59 — moving hazard | 1 setup; 2 waits for encounter; 4 activation; 8 movement/contact; 32 cleanup; 64 terminal. | Creation p[0] animation, p[1] direction. `Actor.updateEncounterHorizontalHazard()` provides motion, encounter gating and contact checks. |
| 63 — hazard emitter | 0 initialization; 1 waits for animation and emits hazards, then repeats or removes itself. | Creation/runtime p[0] count. `Actor.updateFallingHazardEmitter()` constructs type 64. A caller creating type 63 is unverified. |
| 64 — falling hazard | 0 setup; 1 falling/contact followed by removal. | Creation p[0] destination height in pixels. `Actor.updateFallingActor()` checks the target position, contact and cleanup. |
| 65 — moving hazard/projectile | 0 animation wait; 1 travel; 2 impact animation; 3 horizontal travel; 4 removal; 5 skips state-specific movement (the common contact check still runs). | Payload meanings unverified; initialization only sets tile collision flags. `Actor.updateProjectile()` provides evidence via its movement and hit paths. Creation context unverified. |
| 1073741824 — transient effect | No state switch; animation completion removes it. | Dynamic construction and removal through `Actor.spawnAnimatedActor(int, int, int, int, int, int, int)` and `Actor.updateEffectActor()`. |

## Boss encounters and linked actors

The two boss types have larger state switches and linked actors. The following
is a reading index of state meanings, not an encounter sequence or AI
implementation. Specific character names and animation appearance are unverified.

### Type 65539 (record kind 14)

`Actor.updateLaserBoss()` contains the type-specific update dispatch;
`Actor.prepareBossState()` handles setup for selected transitions, and
`Actor.onActorInteraction(Actor, int)` records damage. The loader
assigns the actor to `Actor.bossActor`, which other encounter helpers reference.
Authored p[1] is copied into runtime params[0]; its meaning for this boss is
unverified.
Runtime [1] is durability, [10] is the pending state; other runtime slots
include encounter timing, position and phase bookkeeping.

| State | Meaning from update or transition code |
| --- | --- |
| 0 | Encounter entry |
| 1 | Fly-by movement (`Actor.updateBossFlyBy()`) |
| 2 | Approach/positioning (`Actor.updateBossLaser()`) |
| 3 | Attack preparation animation |
| 4 | Active attack |
| 5 | Phase transition |
| 6 | Chase/positioning before drop (`Actor.updateBossChase()`) |
| 7 | Windup |
| 8 | Descent (`Actor.updateBossDrop()`) |
| 9 | Grounded contact/damage opportunity |
| 10 | Landing animation |
| 11 | Retreat |
| 12 | Completion, eventually calls `Game.onLevelCompleted()` |
| 13 | Dispatch pending state |
| 14 | Turning/exiting movement (`Actor.updateBossSweep()`) |
| 15 | Horizontal attack |
| 16 | Waiting |
| 27 | Transition selection/setup |
| 35 | Target alignment (`Actor.updateBossBeams()`) |
| 36 | Hazard action |
| 37 | Damaging action |
| 38 | Target response |
| 39 | Recovery |

Other values have no separately established active handler. Labels distinguish
broad purposes only; they do not name individual attacks.

### Type 55 (record kind 30)

The second encounter is dispatched by `Actor.updateActor()` to
`Actor.updateScrollingBoss()`, which delegates to `Actor.prepareScrollingBossState()`, `Actor.updateScrollingBossEncounterStates()`,
`Actor.updateBossRiseState()` and `Actor.updateBossGrabStates()`.
`Actor.onActorInteraction(Actor, int)` handles hits and `Actor.drawActor()`
handles rendering. The loader sets `Actor.bossActor`, and
`Actor.createBossAuxiliaryActor()` creates a linked type-60 actor. Authored
p[1] is copied into runtime params[0]; apart from the loader exception for
kind 30, its meaning is unverified. Runtime [1] is
durability, [10] is pending state, [15–17] include timing/target bookkeeping,
[21–22] include arena bounds, [24] relates to hazard creation position, and
[25] tracks encounter phase.

| State | Meaning from update or transition code |
| --- | --- |
| 0 | Entry animation |
| 1 | Waiting / encounter preparation |
| 2, 3 | Preparation animations |
| 4 | Attack in progress / waits for completion |
| 5 | Phase transition |
| 12 | Completion after linked actor animation |
| 13 | Dispatch pending state |
| 17 | Targeted hazard action |
| 19 | Horizontal encounter movement |
| 20, 21, 22 | Descent/attack setup |
| 23, 24 | Contact/attack animations |
| 25 | Interaction with player and linked actor |
| 26 | Recovery |
| 27 | Next-phase selection in transition code |
| 28 | Hazard spawning period |
| 30 | Referenced by hit handler; effect otherwise unverified |
| 32, 33, 34 | Linked encounter stages |

### Other linked encounter actors

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 60 — linked companion | 0 setup; 1 hidden/pending phase; 2 tracks encounter actor; 3 encounter interaction; 4 referenced transition, no established active handler; 5 completion. | Runtime [1] pending state; others unverified. `Actor.updateBossAuxiliaryActor()` references the boss and `Actor.createBossAuxiliaryActor()` creates it. |
| 62 — encounter activation/synchronization object | 0 setup; 1 waits/activates; 2 interaction/reset; 3 no separate update. | Authored p[0] orientation, p[1] variant, p[2] layer. `Actor.updateEncounterSwitch()` checks the player and encounter actor. |

## Types with incomplete identification

| Type | What the code establishes | What remains unverified |
| --- | --- | --- |
| 43 | `Actor.updateBoundingBox()` reads runtime params[0–3] as bounding rectangle; referenced in collision/render paths. | Creation path, authored payload, identity and states. |
| 47 | Attachment/contact references; runtime params[0–3] are bounds in `Actor.updateBoundingBox()`; `Actor.onActorInteraction(Actor, int)` decrements params[12], uses state 16 for hit reaction and 2 for depletion. | Creation path, authored payload and complete state handling. |
| 56 | Created by record kind 31, initializes state 0, copies p[0] orientation and p[2] layer; no meaningful update or hit branch. | Intended use and appearance. |
| 57 | `Actor.updateBoundingBox()` reads runtime params[0–3] as bounds; referenced in rendering. | Creation path, state machine, authored payload and identity. |
| 68 | Dynamically created by `Game.showTaskDialog(int, int)` when the dialog selector is 3. | Exact visual identity and type-specific state machine; movement is managed by the task-dialog code in `Game.drawLevelAndHud()`. |
| 99 | Set by separate constructor `Actor(int, int, int, int)` for display. | Gameplay state and level-record selector unverified; task code uses this constructor for independently displayed actors. |
| 65540 | Initialization sets state 1 and copies parameters; uses an allocated runtime array. | No confirmed creation/use or type-specific update; meanings of array entries unverified. |
| 65548 | Input alias selected by kind 39; normalized to 65542 during initialization. | Not a separate active state machine; exact visual variant unverified. |

## Player states

The player uses type 196608 with `Player.updateActor()` as the update entry
point.
`Player.initPlayer(int, int, int, boolean, int)` initializes the player; the final
argument distinguishes authored player kinds. Authored p[0] determines
horizontal orientation through the boolean argument; the kind also changes
initial ability flags and charge. `Player.setPlayerState(int, int)` changes
the inherited state along with the companion `Actor.stateArg` field. The
movement modes,
flags and animation IDs are distinct, so there is not a one-to-one mapping
between every visual action and a numeric state.

| State | Meaning | Evidence |
| --- | --- | --- |
| 0 | Ground movement (including standing, running, acceleration/braking) | Main `Player.updateActor()` branch; `Player.handleGroundControls()` and related movement calls. |
| 1 | Path-following movement | `Player.updateActor()`, `Player.handlePathControls()`, `Player.resolveMovementStep()`. |
| 2 | Related path-following movement mode; exact named distinction unverified | `Player.updateActor()`, `Player.resolveMovementStep()`, `Player.updatePathSlopeAcceleration()`. |
| 3 | Riding / supported by an attached actor | `Player.updateOnAttachedActor()` checks `Actor.attachedActor` and runs ground controls when supported; loss of support enters state 16. |
| 5 | Launch / attachment transition | `Player.updateGrabLaunch()` advances launch/grab animations and attachment. |
| 7 | Swinging on segmented attachment | `Player.updateSwinging()` follows/releases the attachment managed by `Actor.updateSwingingActor()`. |
| 10 | Melee/attack behavior | `Player.updateActor()`, `Player.updateComboAnimation(boolean)`, hit checks against actors. |
| 11 | Pull toward a target actor before a combo | `Player.updateGrabbedPull()` moves toward the pending interaction actor, then returns to state 10. |
| 16 | Airborne movement, jump/fall with targeting and special actions | `Player.updateAirborne()` contains airborne movement and action branches. |
| 19 | Hurt/knockback airborne | Set in `Player.onActorInteraction(Actor, int)`; `Player.updateHurt()` handles hurt motion/recovery. |
| 20 | Death / restart transition | `Player.z()` and `Player.startDeathSequence()` set it; `Player.updateActor()` handles life/restart flow. |

States 4, 6, 8, 9, 12–15, 17 and 18 do not have a separately identified
active handler in the main update dispatch; their independent meanings are
unverified. **Boost is an action/movement modifier, not a separate top-level state:**
`Player.applyMeteredSpeedBoost(int)` consumes the charge resource and modifies movement while
testing action flags. Running, falling, attacking, and their individual
animation phases likewise need not have distinct top-level state numbers.

Selected player runtime parameter roles, separate from both the state and
authored actor parameters:

| params index | Meaning | Evidence |
| --- | --- | --- |
| 0, 1 | Prior movement components | Movement/update bookkeeping in `Player.updateActor()`. |
| 11, 12 | Prior position | Position bookkeeping in `Player.updateActor()`. |
| 13 | Ring count | Collectible rewards; `Player.scatterRingsOrUseProtection(int, int, int)` checks and clears held rings on damage. |
| 14 | Life count | Extra-life reward and player death/restart paths. |
| 15 | Boost/charge resource | Collectibles replenish it; `Player.applyMeteredSpeedBoost(int)` consumes it. |
| 17 | Damage protection cooldown | `Player.updateActor()` and `Player.onActorInteraction(Actor, int)`. |
| 24 | One-hit shield | `Player.scatterRingsOrUseProtection(int, int, int)` consumes it before losing rings. |
| 25 | Timed protection | Decremented in `Player.updateActor()`; `Player.onActorInteraction(Actor, int)` redirects contact damage to type 65542 enemies while active. |

See the [name mapping](../MAPPING.md) for original-to-current identifier
correspondence. A short method name is retained where the current source
still uses it.
