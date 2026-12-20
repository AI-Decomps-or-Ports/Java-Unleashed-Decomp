# Object and player-state catalog

This catalog describes the meanings that can be inferred from the checked-in
decompiled Java at revision `71defe4470b50e74904ea1eaaeab2988fc76546d`. It is a source-reading aid for port maintainers, not an asset
catalog or a specification for reproducing the game. No game files, artwork,
level records from the original JAR, or external source material were used.
Visual identities and names that would depend on those files remain **unsure**.

## Conventions and where to look

- **Record kind** is the kind in a level actor record (see
  [Level data](formats/levels.md)). It is not the same number as the runtime
  `Actor.type`. The loader, `Game.a(int, short[])`, selects a runtime type,
  sprite selector, and parameters. Some record kinds do not instantiate actors.
- **Type** below means the runtime integer, written in decimal.
- **State** is `Actor.state`. States are local to a type; a 1 on a collectible
  does not mean the same thing as a 1 on an enemy. Some types have no meaningful
  state switch. The labels below are descriptive, not proposed constants.
- **Authored parameters** (`p[n]`) are indices into the payload passed to
  `Actor.initActor`, after the loader separates the common record fields.
  **Runtime parameters** (`params[n]`) are the corresponding indices in the
  instantiated actor's array, often repacked or initialized by
  `Actor.initFromParams(short[])`. They must not be confused.
- Parameter lists here identify established roles, not every array slot,
  default, unit conversion, or flag. Unlisted roles are unknown or transient.
  Animation numbers do not by themselves establish the identity of an object.

Start with [Game.java](../src/Game.java), `Game.a(int, short[])` (record
dispatch), then [Actor.java](../src/Actor.java), `Actor.createDynamicActor(int,
int, int, int, short[])`, `Actor.initActor(Actor, int, int, int, int, short[])`
and `Actor.initFromParams(short[])` (construction). The main behavior and
rendering dispatches are `Actor.q()`, `Actor.r()`, and `Actor.t()` (player
contact checks). `Actor.p()` prepares bounds and `Actor.a(Actor, int)` handles
many rewards and hit reactions. `Player.q()` overrides the ordinary actor
update; see the player section below.

## Runtime type directory

This table is an index to the detailed sections. A dash in Record kind means
the type is dynamic, only referenced elsewhere, or not selected by the level
loader. It does not imply that a level record of that number is valid.

| Type | Record kind(s) | Established role | Main behavior |
| --- | --- | --- | --- |
| -2147483648 (`Integer.MIN_VALUE`) | 5, 7, 8, 15, 16, 18, 22, 23, 24, 32, 33, 36, 40; some 11 | Generic sprite / scenery / flagged collision object | `Actor.Y()`, `Actor.t()`, `Actor.r()` |
| 37 | 102 | Spatial condition/action trigger | `Actor.e(boolean)` (false) |
| 38 | 103 | Spatial condition/task trigger | `Actor.e(boolean)` (true) |
| 39 | 104 | Actor-status condition trigger | `Actor.W()` |
| 40 | 106 | Camera constraint region | `Actor.X()` |
| 41 | 9 | Contact-animated object (appearance unsure) | `Actor.aa()` |
| 42 | 10 | Segmented swinging attachment | `Actor.ab()`, `Actor.b(Actor)`, `Actor.r()` |
| 43 | — | Referenced in collision/bounds handling; unsure | `Actor.p()`, `Actor.t()` |
| 44 | 12 | Moving/collapsing platform | `Actor.ac()`, `Actor.t()` |
| 45 | 13 | Upward carrying/lifting object | `Actor.ad()`, `Actor.t()` |
| 47 | — | Damageable support/obstacle; unsure | `Actor.a(Actor, int)`, `Actor.p()`, `Actor.t()` |
| 48 | 20 | Enemy-group encounter controller | `Actor.ae()`, `Actor.r()` |
| 49 | — | Transient animated effect, sometimes damaging | `Actor.q()`, `Actor.t()` |
| 50 | 25 | Moving contact hazard | `Actor.af()` |
| 51 | 26 | Checkpoint | `Actor.ai()` |
| 52 | 7 (variant) | Ring-reward activation object | `Actor.ah()` |
| 53 | 27 | Bounded moving platform/obstacle | `Actor.aj()`, `Actor.t()` |
| 54 | 28 | Touch hazard (appearance unsure) | `Actor.H()` |
| 55 | 30 (usual variant) | Boss encounter actor | `Actor.q()`, `Actor.L()`, `Actor.M()`, `Actor.a(Actor, int)` |
| 56 | 31 | Unsure; no active type-specific update | `Actor.initFromParams(short[])`, `Actor.q()` |
| 57 | — | Referenced type; unsure | `Actor.p()`, `Actor.r()` |
| 58 | — | Encounter falling hazard | `Actor.N()`, `Actor.O()` |
| 59 | — | Encounter moving hazard | `Actor.P()` |
| 60 | — | Linked boss companion | `Actor.Q()`, `Actor.y()` |
| 61 | 30 (variant) | Camera-relative animated sprite | `Actor.Z()` |
| 62 | 34 | Encounter activation/synchronization object | `Actor.J()` |
| 63 | — | Falling-hazard emitter | `Actor.ak()` |
| 64 | — | Falling hazard | `Actor.al()` |
| 65 | — | Animated moving hazard/projectile | `Actor.am()` |
| 68 | — | Dynamically created help/tutorial display actor | `Game.g(int, int)` |
| 99 | — | Display helper actor | `Actor.Actor(int, int, int, int)`, `Actor.r()` |
| 65537 | 1, 37 | Spring/launch object | `Actor.q()`, `Actor.t()` |
| 65538 | 11 (usual variants) | Breakable interactable (specific visual identity unsure) | `Actor.I()`, `Actor.a(Actor, int)` |
| 65539 | 14 | Boss encounter actor | `Actor.q()`, `Actor.K()`, `Actor.a(Actor, int)` |
| 65540 | — | Initialized but no established active behavior | `Actor.initFromParams(short[])` |
| 65542 | 4; normalized 39 | Patrolling enemy | `Actor.T()`, `Actor.a(Actor, int)` |
| 65543 | 6 | Ring and other reward collectibles | `Actor.U()`, `Actor.a(Actor, int)` |
| 65545 | 38 | Leaping enemy | `Actor.V()`, `Actor.a(Actor, int)` |
| 65547 | 17 | Tether / hook attachment | `Actor.e(Actor)`, `Actor.d(Actor)` |
| 65548 | 39 | Input alias normalized to enemy type 65542 | `Actor.initFromParams(short[])` |
| 196608 | 0, 19 | Player | `Player.q()`, `Player.i(int, int)` |
| 1073741824 | — | Transient animated effect | `Actor.q()`, `Actor.r()` |

**Exceptions in the record dispatch:** kind 7 with p[1] = 3 uses 52. Kind 11 with p[1] = 20 or 21
uses the generic-object type rather than 65538. Kind 30 with p[1] = 25 uses
61 instead of 55. Kinds 100 and 101 register metadata rather than returning an
actor; 105 registers a region. Other unsupported kinds return no actor in the
dispatch. Runtime type 0 is also used as a reset value, not an identified object
kind. These distinctions come from `Game.a(int, short[])`, not a sample level.

## Rewards, launch objects and progression

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 65537 — spring/launch object | No meaningful separate state switch in `Actor.q()`; the launch and rearm status is kept in parameters. | Authored: p[0] orientation, p[1] animation variant, p[2–3] launch components, p[4] layer, p[5–6] launch modifiers. Runtime: params[0] variant, [1–2] launch components, [3–4] animation selectors, [5] player destination state, [6–7] initialization/rearm flags, [8–9] launch modifiers. The contact path changes the player's velocity/animation and state. |
| 65538 — breakable interactable | 0 setup; 1 enabled and interacts with a player hit; 3 reset after leaving its operating area. No distinct state 2 handler was found. | Authored p[0] orientation and p[1] animation variant. `Actor.I()` initializes and gates interaction; `Actor.a(Actor, int)` reacts to hits. This supports a breakable object label; identifying it as a particular item box requires more evidence. |
| 65543 — collectible | 1 selects reward/animation; 2 interactive (including scattered/bouncing and attracted rings); 4 collected animation/cleanup; 8 noninteractive reward display. | Authored p[0] orientation, p[1] variant, p[2] layer; optional p[3–5] repeat count and positional increment metadata read by `Game.a(int, short[])`. Runtime params[0] variant, [1] reward kind, [2] scattered flag, [3] age, [4] gravity-related value, [5] display flag, [6] attraction flag, [7–9] repeat metadata. `Actor.U()` chooses reward and contact mode; `Actor.a(Actor, int)` actually changes player resources. |
| 51 — checkpoint | 0 inactive (contact saves); 1 activation animation; 2 activated. | Authored p[0] orientation, p[1] initial animation/activation variant, p[2] layer. `Actor.ai()` calls `Game.q()` on activation; the latter saves player and actor-record status for restart. |
| 52 — ring-reward object | 0 waits for contact; 1 activation animation and reward; 2 cleanup. | Uses the generic sprite orientation/variant/layer arrangement. `Actor.ah()` calls `Player.d(int, int, int)` with a positive reward amount, which creates dynamic collectible actors rather than subtracting held rings. Visual identity unsure. |

The reward selector in runtime type 65543 is distinct from its state and
animation selector. Evidence is the resource changes in
`Actor.a(Actor, int)` and the resource consumption in `Player.q()`,
`Player.d(int, int, int)`, and `Player.D(int)`:

| params[1] | Established reward |
| --- | --- |
| 1 | Ring count and charge increment |
| 4 | Larger ring-count and charge reward |
| 2 | Charge/boost resource |
| 8 | Timed protection |
| 16 | One-hit shield |
| 32 | Extra life |

Level completion is a behavior, not an independently established sprite
identity: the action branch of `Actor.e(boolean)` can call `Game.t()`
(level success), and boss completion branches also call it. This is the
source-established goal mechanism; a specific signpost or goal sprite is
**unsure**.

## Triggers and environmental objects

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| -2147483648 — generic sprite | No type-specific state switch. | Authored p[0] orientation, p[1] animation variant, p[2] layer. `Actor.Y()` and `Actor.r()` handle animation/display; `Game.a(int, short[])` assigns differing flags to some record kinds and variants. Appearance and exact decorative/solid distinctions are unsure. |
| 37, 38 — spatial condition triggers | No distinct state machine. Check a region and perform a selected action. | Authored/runtime parameters include p[0–1] region size, p[2] action selector, p[3–5] monitored actor IDs, p[6–8] action target/task IDs. `Actor.e(boolean)` does the region checks and conditionally enables/disables actors or starts/stops tasks; checkpoint/completion actions also reside here. |
| 39 — actor-status trigger | No distinct state machine. Check actor status and perform an action. | p[0] condition/action selector, p[1–3] monitored IDs, p[4–6] target/task IDs. `Actor.W()` inspects IDs/status and invokes actions; it is not a sprite enemy. |
| 40 — camera region | 0 outside/inactive; 1 active while entered; resets on exit. | p[0–1] camera region extent, p[2] bound-selection flags, p[3–6] trigger region geometry. `Actor.X()` and `Actor.a(Actor)` inspect entry/exit and adjust camera limits. |
| 41 — contact-animated object | 0 idle; 1 contact-triggered animation; 2 waits/rearms. | p[0] orientation, p[1] base animation, p[2] layer. Overlap and animation completion checks in `Actor.aa()` establish its behavior, not its visual identity. |
| 42 — swinging attachment | 0 available to attach; 1 attached player follows segmented swinging actor; 2 resets. | Authored p[0] base animation, p[2] layer, p[3] segment count, p[4] palette, p[5] orientation-related value. Runtime parameters include [6] angular value, [7] player segment selection, [8] angular step, [9] orientation, [10] reset counter. `Actor.ab()`, `Actor.b(Actor)` and the segmented draw branch in `Actor.r()` provide evidence. |
| 44 — moving/collapsing platform | 0 setup; 1 wait; 2 movement; 3 collapse/removal. | Authored p[0] animation variant, p[3] axis, p[4] speed, p[5] wait, p[6] travel amount. Runtime [7–8] reference coordinates, [9] counter. `Actor.ac()` updates position/duration; `Actor.t()` attaches the player on contact. |
| 45 — lifting object | 1 setup; 2 idle; 4 carries player upward; 8 disappear/reset; 16 return animation. | Authored p[1] carry duration, p[2] layer. Runtime [0] duration, [1–2] original position, [3] elapsed counter. `Actor.ad()` and `Actor.t()` maintain attachment and release. Exact object identity unsure. |
| 53 — moving platform/obstacle | 0 initializes; 1 travels/reverses and can carry the player. | Authored p[1–4] movement rectangle, p[5] movement axis, p[6] direction, p[7] speed, p[8] layer. Runtime [0–3] bounds, [4] axis, [5] direction, [6] speed. `Actor.aj()` and `Actor.t()` provide movement, attachment and crush/contact handling. |
| 61 — camera-relative sprite | No state-specific branch. | p[0] orientation and p[1] animation; runtime [2–3] reference position. `Actor.Z()` uses ordinary sprite update and camera-relative position. |
| 65547 — tether attachment | 0 hidden; 1 extending/moving; 2 returning; 3 anchored/pulling the player; 4 attachment transfer. | `Actor.initFromParams(short[])` copies its payload; runtime [3] is launch-angle-related, also transferred to player parameters. Other roles unsure. `Actor.e(Actor)` and `Actor.d(Actor)` apply position/contact to the tether; corresponding player attachment behavior is in `Player.q()`. |

## Enemies and other hazards

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 65542 — patrolling enemy | 1024 initialization; 1 patrol; 2 turn; 4 windup; 8 active movement/attack; 16 defeated knockback; 32 finish/removal; 64 return toward path; 128 recovery; 256 hit reaction; 512 combat reaction; 2048 recovery. | Authored p[0] orientation, p[1] variant, p[2–5] patrol region, p[6] layer, p[7–8] group/order identifiers, p[9] durability. Runtime [0–5] region and boundaries, [6–7] reference/return position, [8–15, 22–24] animation selectors, [16–17] group/order, [18] hit capacity, [21] special encounter flag. `Actor.T()` governs update; `Actor.a(Actor, int)` changes durability/state; `Actor.ae()` consumes group/order information. |
| 65545 — leaping enemy | 1 waits; 2 leap or hit movement; 4 defeat animation. | Authored p[0] orientation, p[2–5] activation/movement region, p[6] layer. Runtime [0–3] region, [4] defeat/hit flag. `Actor.V()` and `Actor.a(Actor, int)` establish leap and hit reactions. No evidence for a specific species or enemy name. |
| 48 — enemy-group controller | 0 watches group/region; 1 appearance; 2 completion/retry; 3 fade/cleanup. | Authored p[1–4] region geometry, p[5] group/limit, p[6] layer. Runtime [0–3] region, [4–5] group progression/limit, [7] count, [8–15] display/position bookkeeping. `Actor.ae()` references enemy params[16–17] and handles progression. |
| 49 — transient effect | No separate state switch; removes when animation completes. | Constructed through `Actor.a(int, int, int, int, int, int, int)` with animation/position/display inputs. `Actor.q()` handles cleanup, and `Actor.t()` can apply damaging contact. |
| 50 — moving hazard | 0 waits for activation; 1 starts animation; 2 moves and hurts on contact. | Authored p[1–4] region geometry and p[5] layer, runtime [0–3] bounds. `Actor.af()` checks region and contact and calls player hit handling. |
| 54 — touch hazard | 0 setup; 2 active contact hazard. | p[0] orientation and p[1] animation variant. Other roles unsure. `Actor.H()` checks overlap, hurts the player and includes stage-dependent cleanup. |
| 58 — falling hazard | 1 setup/linked-group selection; 2 waits for encounter; 4 activation; 8 travel; 16 impact animation; 32 cleanup/group completion; 64 finished/hidden. | Authored/creation p[0] animation and p[1] linked group index or sentinel. `Actor.N()` handles movement and group participation; `Actor.O()` creates linked hazards. |
| 59 — moving hazard | 1 setup; 2 waits for encounter; 4 activation; 8 movement/contact; 32 cleanup; 64 terminal. | Creation p[0] animation, p[1] direction. `Actor.P()` provides motion, encounter gating and contact checks. |
| 63 — hazard emitter | 0 initialization; 1 waits for animation and emits hazards, then repeats or removes itself. | Creation/runtime p[0] count. `Actor.ak()` constructs type 64. |
| 64 — falling hazard | 0 setup; 1 falling/contact followed by removal. | Creation p[0] destination height. `Actor.al()` checks the target position, contact and cleanup. |
| 65 — moving hazard/projectile | 0 animation wait; 1 travel; 2 impact animation; 3 horizontal travel; 4 removal; 5 no active update. | No firm payload meanings recovered. `Actor.am()` provides evidence via its movement and hit paths. Creation context is less clear than for 63/64. |
| 1073741824 — transient effect | No state switch; animation completion removes it. | Dynamic construction and removal through `Actor.a(int, int, int, int, int, int, int)` and `Actor.q()`. |

## Boss encounters and linked actors

The two boss types have larger state switches and linked actors. The following
is a reading index of state meanings, not an encounter sequence or AI
implementation. Specific character names and animation appearance are unsure.

### Type 65539 (record kind 14)

`Actor.q()` contains the update dispatch; `Actor.K()` handles setup for
selected transitions, and `Actor.a(Actor, int)` records damage. The loader
assigns the actor to `Actor.A`, which other encounter helpers reference.
Authored p[1] is an animation/encounter variant (stored as runtime [0]).
Runtime [1] is durability, [10] is the pending state; other runtime slots
include encounter timing, position and phase bookkeeping.

| State | Meaning from update or transition code |
| --- | --- |
| 0 | Encounter entry |
| 1 | Patrol/movement between encounter actions |
| 2 | Approach/positioning |
| 3 | Attack preparation animation |
| 4 | Active attack |
| 5 | Phase transition |
| 6 | Attack preparation |
| 7 | Windup |
| 8 | Descent |
| 9 | Grounded contact/damage opportunity |
| 10 | Landing animation |
| 11 | Retreat |
| 12 | Completion, eventually calls `Game.t()` |
| 13 | Dispatch pending state |
| 14 | Turning/exiting movement |
| 15 | Horizontal attack |
| 16 | Waiting |
| 27 | Transition selection/setup |
| 35 | Target alignment |
| 36 | Hazard action |
| 37 | Damaging action |
| 38 | Target response |
| 39 | Recovery |

Other values have no separately established active handler. Labels distinguish
broad purposes only; they do not name individual attacks.

### Type 55 (record kind 30)

The second encounter uses the inline type-55 branch of `Actor.q()`,
`Actor.L()`, `Actor.M()`, `Actor.a(Actor, int)` and `Actor.r()`. The loader
assigns `Actor.A`, and `Actor.y()` creates a linked type-60 actor. Authored
p[1] selects the variant and is stored in runtime [0]. Runtime [1] is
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
| 30 | Referenced by hit handler; effect otherwise unsure |
| 32, 33, 34 | Linked encounter stages |

### Other linked encounter actors

| Type | Observed states | Parameter roles and evidence |
| --- | --- | --- |
| 60 — linked companion | 0 setup; 1 hidden/pending phase; 2 tracks encounter actor; 3 encounter interaction; 4 referenced transition, no established active handler; 5 completion. | Runtime [1] pending state; others unsure. `Actor.Q()` references the boss and `Actor.y()` creates it. |
| 62 — encounter activation/synchronization object | 0 setup; 1 waits/activates; 2 interaction/reset; 3 no separate update. | Authored p[0] orientation, p[1] variant, p[2] layer. `Actor.J()` checks the player and encounter actor. |

## Types with incomplete identification

| Type | What the code establishes | What remains unsure |
| --- | --- | --- |
| 43 | `Actor.p()` reads runtime params[0–3] as bounding rectangle; referenced in collision/render paths. | Creation path, authored payload, identity and states. |
| 47 | Attachment/contact references; runtime params[0–3] are bounds in `Actor.p()`; `Actor.a(Actor, int)` decrements params[12], uses state 16 for hit reaction and 2 for depletion. | Creation path, authored payload and complete state handling. |
| 56 | Created by record kind 31, initializes state 0, copies p[0] orientation and p[2] layer; no meaningful update or hit branch. | Intended use and appearance. |
| 57 | `Actor.p()` reads runtime params[0–3] as bounds; referenced in rendering. | Creation path, state machine, authored payload and identity. |
| 68 | Dynamically used by `Game.g(int, int)` in help/tutorial display. | Exact visual identity, no type-specific update/state found. |
| 99 | Set by separate constructor `Actor(int, int, int, int)` for display. | No gameplay state or level selector established. |
| 65540 | Initialization sets state 1 and copies parameters; uses an allocated runtime array. | No confirmed creation/use or type-specific update; meanings of array entries unknown. |
| 65548 | Input alias selected by kind 39; normalized to 65542 during initialization. | Not a separate active state machine; exact visual variant unsure. |

## Player states

The player uses type 196608 with `Player.q()` as the update entry point.
`Player.a(int, int, int, boolean, int)` initializes the player; the final
argument distinguishes authored player kinds. Authored p[0] determines horizontal orientation through the boolean argument; the kind also changes initial action flags and charge. `Player.i(int, int)` changes
the inherited state along with a companion flag field. The movement modes,
flags and animation IDs are distinct, so there is not a one-to-one mapping
between every visual action and a numeric state.

| State | Meaning | Evidence |
| --- | --- | --- |
| 0 | Ground movement (including standing, running, acceleration/braking) | Main `Player.q()` branch; `Player.V()` and related movement calls. |
| 1 | Path-following movement | `Player.q()`, `Player.W()`, `Player.J()`. |
| 2 | Related path-following movement mode; exact named distinction unsure | `Player.q()`, `Player.J()`, `Player.H()`. |
| 3 | Riding / supported by an attached actor | `Player.q()` checks attached actor and updates player position; platforms establish attachment. |
| 5 | Launch / attachment transition | `Player.q()` checks movement and attachment references. |
| 7 | Swinging on segmented attachment | `Player.q()` consumes attachment information from `Actor.ab()`. |
| 10 | Melee/attack behavior | `Player.q()`, `Player.d(boolean)`, hit checks against actors. |
| 11 | Movement toward attack target | `Player.q()` updates toward the target actor. |
| 16 | Airborne movement, jump/fall with targeting and special actions | `Player.q()` contains airborne movement and action branches. |
| 19 | Hurt/knockback airborne | Set in `Player.a(Actor, int)`; `Player.q()` handles hurt motion/recovery. |
| 20 | Death / restart transition | `Player.z()` and `Player.Z()` set it; `Player.q()` handles life/restart flow. |

States 4, 6, 8, 9, 12–15, 17 and 18 do not have a separately identified
active handler in the main update dispatch; no independent meaning is assigned
here. **Boost is an action/movement modifier, not a separate top-level state:**
`Player.D(int)` consumes the charge resource and modifies movement while
testing action flags. Running, falling, attacking, and their individual
animation phases likewise need not have distinct top-level state numbers.

Selected player runtime parameter roles, separate from both the state and
authored actor parameters:

| params index | Meaning | Evidence |
| --- | --- | --- |
| 0, 1 | Prior movement components | Movement/update bookkeeping in `Player.q()`. |
| 11, 12 | Prior position | Position bookkeeping in `Player.q()`. |
| 13 | Ring count | Collectible rewards; `Player.d(int, int, int)` checks and clears held rings on damage. |
| 14 | Life count | Extra-life reward and player death/restart paths. |
| 15 | Boost/charge resource | Collectibles replenish it; `Player.D(int)` consumes it. |
| 17 | Damage protection cooldown | `Player.q()` and `Player.a(Actor, int)`. |
| 24 | One-hit shield | `Player.d(int, int, int)` consumes it before losing rings. |
| 25 | Timed protection | Collectible reward and player update/damage checks. |

For proposed descriptive replacements of obfuscated method/field names, see
[naming proposals](naming-proposals.md). The current identifiers above are kept
so a maintainer can find the relevant method immediately in this revision.
