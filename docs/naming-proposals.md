# Naming proposals (review queue)

**Source revision:** `71defe4470b50e74904ea1eaaeab2988fc76546d` (English
1.2.9, 176×220 target). These are proposed names inferred from the checked-in
decompiled source, not original Gameloft names. No retail assets or external
source material were consulted. See [MAPPING.md](../MAPPING.md) for the
existing clean-to-obfuscated mappings and [CONTRIBUTING.md](../CONTRIBUTING.md)
for how approved names should be applied.

## How to review

- Each row concerns the **current declaration** in its named class, not
  a same-named overload, inherited field, or original bytecode name.
  Method descriptors are written in Java source form:
  `name(parameterTypes): returnType`. A field uses `name: type`.
  Unqualified `String` and `Graphics` refer to the types imported or in
  scope in the declaration. Parameter types, not local names, identify
  an overload.
- A proposed name describes observed responsibilities, not assumed intent.
  A row marked `unsure` is **not** a rename recommendation. Some methods
  are multi-purpose dispatchers; some field values are reused differently
  for different runtime types. Descriptive names preserve those limits.
- References to line numbers refer to the pinned revision. Read the
  cited caller, field writes and control flow before accepting a name.
  The [object catalog](objects.md) provides related semantic context.
- Treat overrides as coordinated rename groups; private and static
  declarations may have distinct meanings even with an identical short
  name. Check the renamer for inherited signature and field clashes.
- These proposals do not change any source, mappings or bytecode counts.
  Apply only after review through the project's automated renamer.

**Coverage:** 537 declarations (505 proposed names, 32 marked unsure), including the keyword-escaped Game field `do_`.

**Coordinated Actor/Player overrides:** both `q(): void` → `updateActor`,
`r(): void` → `drawActor`, and `a(Actor, int): void` →
`onActorInteraction`. Both `z(): boolean` declarations remain **unsure**
because their semantics differ. Private same-named methods and static
members must be reviewed separately rather than treated as overrides.

## Actor

145 declarations: 125 proposed, 20 unsure.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Actor | `i: int` | `aframeOffsetXFixed` | Actor.java:6; Actor.F (1047–1050) reads Sprite.aframeX and scales to fixed point; Actor.p applies it to bbox. |
| Actor | `j: int` | `aframeOffsetYFixed` | Actor.java:7; Actor.F (1052–1054) reads Sprite.aframeY and scales to fixed point; Actor.p applies it to bbox. |
| Actor | `q: int` | `stateArg` | Actor.java:14; Player.i(int,int) (1009–1017) saves previous state/arg and assigns second argument; Actor.saveState/loadState persist it. |
| Actor | `ab: int` | unsure | Actor.java:15; Actor.resetActor initializes to 1; Actor.z tests nonpositive (5684). No other write found. |
| Actor | `ac: boolean` | `isUpdatingMotion` | Actor.java:18; Actor.w (3404–3538) sets before movement and clears afterward; reentry guard. |
| Actor | `ad: boolean` | `animationCompleted` | Actor.java:24; Actor.q(int) (2592–2648) clears before stepping animation and sets on reaching end; Actor.s returns it. |
| Actor | `z: Actor` | `playerLinkActor` | Actor.java:26; Actor.initFromParams (923–928) stores type 65547; Actor.r (2280–2318) draws connection to player; exact object label unconfirmed. |
| Actor | `A: Actor` | `bossActor` | Actor.java:27; Game initializes type 55 (4054); Game.G (2232–2305) displays gauge from its params. |
| Actor | `B: Actor` | `bossAuxiliaryActor` | Actor.java:28; Actor.y (5096–5108) creates secondary type 60 actor; Actor.Q updates it in coordination with boss. |
| Actor | `C: Actor[]` | `spawnedType58Actors` | Actor.java:29; Actor.O (4942–4957) creates array of type 58 actors; Actor.N (4932–4937) removes them. |
| Actor | `D: Actor` | `encounterZoneActor` | Actor.java:30; Actor.initFromParams (659–678) initializes type 48 zone reference; Game.S (4287–4351) reads zone bounds. |
| Actor | `ae: int[]` | unsure | Actor.java:31; Used for different positional arrays in Actor.q (1302–1318, 2080–2085), then Actor.r and Actor.O read. |
| Actor | `af: boolean[]` | `encounterPositionEnabled` | Actor.java:32; Actor.q (2080–2149) applies boolean masks and toggles indices; Actor.r (2421) tests indices. |
| Actor | `E: Actor` | `collisionProbeActor` | Actor.java:33; Player initialization (66–68) allocates helper; Actor.t (2793, 2842, 2869–2880) and Actor.w (3517–3533) copy and test collision state. |
| Actor | `F: Actor` | `attachedActor` | Actor.java:34; Actor.t (2797–2827) assigns player.F on contact; Actor.ac (6029–6033) carries player alongside actor; Actor.e transfers reference (6202). |
| Actor | `ag: Actor` | `encounterTargetActor` | Actor.java:35; Actor.ae (6272–6315) stores selected actor, reads its position and activates it, then clears reference. |
| Actor | `G: int[]` | `scratchInts` | Actor.java:36; Actor.y(int) writes bbox values (3238–3251); path helpers and Player reuse it for assorted outputs. |
| Actor | `H: byte[][]` | `tileCollisionResults` | Actor.java:37; Actor.v (3253–3401) zeros and fills sample data; Actor.u (2917–2978) resolves tile collisions using samples. |
| Actor | `I: int` | `tileCollisionFlags` | Actor.java:38; Actor.v (3266–3274) selects samples; Actor.u (2924–2975) changes pos/velocity per flags. |
| Actor | `J: int[][]` | `pathData` | Actor.java:39; Game.T (4798–4863) builds path rows; Actor.g (3997–4006) reads segment endpoints. |
| Actor | `K: int` | `pathCount` | Actor.java:40; Game.T (4800, 4863) counts path rows; Actor.G (3002–3007) iterates them. |
| Actor | `L: int` | `segmentStartXFixed` | Actor.java:41; Actor.g (3997–4006) assigns first endpoint X; Actor.a(Graphics) draws segment (2572). |
| Actor | `M: int` | `segmentEndXFixed` | Actor.java:42; Actor.g (3997–4006) assigns second endpoint X; Actor.a(Graphics) draws segment (2574). |
| Actor | `N: int` | `segmentStartYFixed` | Actor.java:43; Actor.g (3997–4006) assigns first endpoint Y; Actor.a(Graphics) draws segment (2573). |
| Actor | `O: int` | `segmentEndYFixed` | Actor.java:44; Actor.g (3997–4006) assigns second endpoint Y; Actor.a(Graphics) draws segment (2575). |
| Actor | `P: short` | `pathIndex` | Actor.java:45; Actor.G (3021) stores matched path; Actor.d(int,int) traverses it; -1 means not attached. |
| Actor | `Q: short` | `pathSegmentIndex` | Actor.java:46; Actor.G (3022) stores matched segment; Actor.d(int,int) (3612) advances it. |
| Actor | `R: int` | `pathXFixed` | Actor.java:47; Actor.G (3028) saves path attachment X; Actor.d(int,int) (3542, 3590) advances it. |
| Actor | `S: int` | `pathYFixed` | Actor.java:48; Actor.G (3029) saves path attachment Y; Actor.d(int,int) (3543, 3602) advances it. |
| Actor | `T: boolean` | `pathForward` | Actor.java:49; Actor.d(int,int) and Actor.a(int,int,int,int,boolean,boolean) use direction for traversing path; Actor.x signs speed. |
| Actor | `U: int` | `pathSpeedFixed` | Actor.java:50; Actor.a(int,boolean) (3698–3708) writes instead of velX if attached; Actor.x returns speed with path-dependent sign. |
| Actor | `V: int` | `pathSlopeAccelerationFixed` | Actor.java:51; Player.H (1305–1354) computes signed adjustment from selected path segment geometry; Player.q (804–809) adds it to path speed; Actor.d(int,int) (3631) also uses it. |
| Actor | `W: int` | `pathSegmentTagFilter` | Actor.java:52; Player (1429) assigns low tag bits from Actor.f; Player path-entry checks read it (2252), clear at 2329. |
| Actor | `ai: boolean` | `isHandlingTileCollision` | Actor.java:54; Actor.d(boolean) (2980–2991) tests reentry boolean, changes velocity and clears boolean. |
| Actor | `aj: int[]` | `bossActionPattern` | Actor.java:55; Actor.K (4426–4442) cycles this final table when selecting next boss action. |
| Actor | `X: int` | unsure | Actor.java:56; Actor.K (4407, 4418) sets 0 or 10; Game code decrements/tests (4573). Exact timer purpose unclear. |
| Actor | `ak: boolean[][]` | `encounterPositionPatterns` | Actor.java:57; Actor.q (2107–2114) copies selected final boolean row into active positional boolean array. |
| Actor | `al: int[][]` | `lineRectIntersectionPoints` | Actor.java:64; Actor.b(int,int,int,int,int,int,int,int) (4508–4514) stores two intersection points; no later read found. |
| Actor | `Y: byte` | `stateFrameCounter` | Actor.java:65; Actor.H (4261–4269), Actor.P (4983–5002), Actor.ad (6078–6081) increment/test/reset in timed states. |
| Actor | `am: byte[][]` | `playerLinkStartOffsets` | Actor.java:66; Actor.r (2304–2314) uses for shared start vertex of paired triangles connecting player and linked actor. |
| Actor | `an: byte[][]` | `playerLinkFirstEndOffsets` | Actor.java:67; Actor.r (2306–2309) uses paired offsets for end vertices of first triangle. |
| Actor | `ao: byte[][]` | `playerLinkSecondEndOffsets` | Actor.java:85; Actor.r (2315–2318) uses paired offsets for end vertices of second triangle. |
| Actor | `Z: int` | `suppressRingSpawnSoundFlag` | Actor.java:103; Actor.ah (6734) sets 1 before calling Player.d; Player.d(int,int,int) (2614–2616) tests before playing sound and spawns ring actors. |
| Actor | `aa: int` | `updatedDynamicSlot` | Actor.java:104; Actor.ai (6758–6761) stores slot after updating saved animation; Game code (5019–5020) clears record field for slot. |
| Actor | `n(int): boolean` | `isCollisionCodeOne` | Actor.java:263; Player terrain check uses Actor.n(Game.e(...)) (Player 1954); implementation tests code 1, exact meaning not assumed. |
| Actor | `o(int): boolean` | `isCollisionCodeZero` | Actor.java:271; Player checks Actor.o for Game.e-derived value (Player 2019); implementation tests code 0. |
| Actor | `a(int[], int, int[], int): boolean` | `rectsOverlapScratch` | Actor.java:372; Actor.b(Actor,boolean) (3232) populates scratch rectangles then tests overlap; offset args unused in visible body. |
| Actor | `p(int): void` | `setActivationFlags` | Actor.java:978; Game initialization (4001, 4104) passes activation value; sets draw flags read by Game.c (4188). |
| Actor | `m(): void` | `activate` | Actor.java:993; Actor.e(boolean) (5593–5596) and Actor.W toggle activation; sets enabled bit read by Game.c. |
| Actor | `n(): void` | `deactivate` | Actor.java:997; Actor.e(boolean) (5593–5596) and Actor.W toggle activation; clears flags, can release camera trigger. |
| Actor | `E(): boolean` | `isActivated` | Actor.java:1007; Actor.W (5641–5658) evaluates linked actor status using same bit set by Actor.m. |
| Actor | `c(boolean): void` | `setFacingFlipped` | Actor.java:1015; Sets horizontal flip flag and updates bbox; Actor.C (5928–5935) orients player. |
| Actor | `v(int): void` | `setFacingFlag` | Actor.java:1025; Actor.initFromParams uses this to set/clear horizontal flip; unlike Actor.c(boolean), does not refresh bbox. |
| Actor | `o(): int` | `getClampedAFrame` | Actor.java:1034; Actor.updateVisibility and Actor.F use to obtain frame index bounded by animation frame count. |
| Actor | `F(): void` | `updateAFrameOffsets` | Actor.java:1043; Actor.p and Actor.w(int) call to update current aframe offsets in fixed point. |
| Actor | `p(): int[]` | `updateBoundingBox` | Actor.java:1058; Actor.updateVisibility and Actor.setAnim use recomputed bbox from frame or actor params. |
| Actor | `w(int): void` | `updateBoundingBoxFromRect` | Actor.java:1122; Actor.U (5420) selects frame rectangle and this routine recomputes bbox. |
| Actor | `b(int[]): void` | `getWorldAFrameBounds` | Actor.java:1139; Actor.I (4282) calls on player with scratch array; sprite aframe bounds in world-fixed coordinates. |
| Actor | `a(int, boolean, int): void` | `adjustVerticalVelocityMagnitude` | Actor.java:1157; Adjusts velY relative to sign and clamps crossing zero; other args unused in visible body. |
| Actor | `a(int, boolean, boolean, int): void` | `adjustFacingRelativeVelocityX` | Actor.java:1165; Player uses helper to change velX relative to facing and optional clamp. |
| Actor | `q(): void` | `updateActor` | Actor.java:1203; Game.S (4431–4438) updates actors; dispatches type update/collision logic. OVERRIDE Player.q():void must share name. |
| Actor | `r(): void` | `drawActor` | Actor.java:2182; Game.G (2186) renders actor; computes camera-relative coordinates and calls sprite paint. OVERRIDE Player.r():void must share name. |
| Actor | `a(Graphics): void` | `drawPathSegments` | Actor.java:2566; Iterates paths and draws line segments using supplied Graphics viewport. |
| Actor | `q(int): void` | `advanceAnimation` | Actor.java:2592; Updates aframeTimer by elapsed input, steps frame and maintains completion flag and bbox. |
| Actor | `s(): boolean` | `hasAnimationCompleted` | Actor.java:2654; Returns flag set by Actor.q(int); Actor.q() and many state handlers test. |
| Actor | `t(): boolean` | `handleActorCollisions` | Actor.java:2716; Actor.q calls before type dispatch; handles contact/interaction and may remove transient actor; true skips update. |
| Actor | `u(): boolean` | `resolveTileCollisions` | Actor.java:2917; Reads samples from Actor.v, changes position/velocity; Actor.w calls. |
| Actor | `d(boolean): boolean` | `handleTileCollisionCallback` | Actor.java:2980; Actor.u (2941, 2971) invokes when collision not handled by simple stop flag; guarded by Actor.ai. |
| Actor | `G(): boolean` | `tryAttachToPath` | Actor.java:2994; Selects intersected loaded path/segment and updates attachment fields; Actor.w calls (3483). |
| Actor | `c(Actor): void` | `copyCollisionStateFrom` | Actor.java:3044; Actor.t (2793 onward) and Actor.w use scratch actor; copies bbox, position, velocity, path state. |
| Actor | `b(Actor, int): int` | `getActorContactMask` | Actor.java:3060; Actor.t uses returned bitmask to choose contact-side handling; checks overlap and predicted positions. |
| Actor | `b(int, int, int): boolean` | `moveTowardPosition` | Actor.java:3174; Moves xFixed/yFixed toward passed position capped by step, returns whether reaches target pixel. |
| Actor | `a(Actor, boolean): boolean` | `overlapsActorWithVerticalAdjustment` | Actor.java:3220; Writes both bounds into scratch via Actor.y, adjusts vertical bound and tests overlap. |
| Actor | `b(Actor, boolean): boolean` | `overlapsActorBounds` | Actor.java:3232; Actor.t (2740, 2749, 2760) tests overlap; Actor.y supplies world bounds. |
| Actor | `y(int): void` | `writeWorldBoundsToScratch` | Actor.java:3238; Actor.a/b(Actor,boolean) call to populate four bound values at requested scratch offset. |
| Actor | `v(): void` | `sampleTileCollisions` | Actor.java:3253; Reads Game collision map around bbox, stores samples in H; Actor.w uses before collision resolution. |
| Actor | `w(): void` | `moveWithCollisionChecks` | Actor.java:3404; Guards repeated movement; advances path or samples/handles tile collisions as position changes. |
| Actor | `d(int, int): int` | `advanceAlongPath` | Actor.java:3541; Player movement (Player 137) and Actor.w invoke; updates attachment position/segment. |
| Actor | `a(int, boolean): void` | `setFacingRelativeSpeed` | Actor.java:3698; Sets velX with orientation sign or path speed when attached. |
| Actor | `x(): int` | `getSignedSpeed` | Actor.java:3710; Returns signed velX/path speed; Player use (1245, 1625, 2419). |
| Actor | `z(int): void` | `clearPathOnModeOne` | Actor.java:3722; Only clears pathIndex when arg is 1. Private method independent of Player.z(int). |
| Actor | `a(int, int, int, int, boolean): boolean` | `projectVelocityOntoPath` | Actor.java:3728; Checks motion direction relative to segment and writes projected speed to scratch; Actor.G (3026–3027) reads result. |
| Actor | `c(int, int, int): void` | `writeSegmentNormalVelocity` | Actor.java:3790; Derives perpendicular-style velocity from segment endpoints, stores in scratch; orientation bits code-defined. |
| Actor | `a(int, int, int, int, int, boolean): void` | `writePositionAlongSegment` | Actor.java:3832; Actor.d(int,int) (3548) gets projected position at supplied path distance from scratch. |
| Actor | `e(int, int): int` | `getSegmentOrientationCode` | Actor.java:3900; Endpoint ordering and tag bits determine orientation code; Actor.c(int,int,int) uses it. |
| Actor | `r(int): int` | `getPathFlags` | Actor.java:3930; Returns first path row value; Game.T (4802) initializes metadata, Actor.G (3004) reads. |
| Actor | `s(int): int` | `getPathSegmentCount` | Actor.java:3938; Returns second path row value; Game.T constructs it; Actor.A(int) reads. |
| Actor | `f(int, int): int` | `getSegmentFlags` | Actor.java:3945; Reads segment flags if path flag selects them; Actor.e(int,int) uses to derive orientation. |
| Actor | `i(int, int): int` | `getSegmentLengthFixed` | Actor.java:3955; Reads length area; Game.T (4815–4820) stores approximate fixed-point segment lengths. |
| Actor | `a(int, int, int, int, boolean, boolean): boolean` | `tryAdvancePathSegment` | Actor.java:3961; Actor.d(int,int) (3603) calls on segment transition; helper updates shared scratch if succeeds. |
| Actor | `g(int, int): void` | `loadSegmentEndpoints` | Actor.java:3997; Loads selected row endpoint coordinates into shared fields; used by line drawing/path tests. |
| Actor | `b(int, int, int, int, int, int): boolean` | `findMovementSegmentIntersection` | Actor.java:4008; Actor.G (3007) calls and reads scratch intersection X/Y. |
| Actor | `b(int, int, int, int): boolean` | `isWithinSegmentBounds` | Actor.java:4102; Tests point against endpoint range with near-axis exceptions; not exact point-on-line test. |
| Actor | `a(int, int, int, boolean): int` | `adjustSpeedForSegmentTransition` | Actor.java:4115; Actor.d(int,int) (3605) uses returned path speed at segment change; exact scaling intent unverified. |
| Actor | `A(int): void` | `attachToNearestPathEndpoint` | Actor.java:4195; Actor.h calls if needed; chooses closer endpoint and sets attachment fields. |
| Actor | `h(int, int): boolean` | `getPathTraversalDirection` | Actor.java:4214; Returns direction and outputs location/segment data via scratch; calls bounds/endpoint helper. |
| Actor | `H(): void` | unsure | Actor.java:4253; Type 54 dispatch (Actor.q 1257); timed state changes and Player contact callback. Object identity unknown. |
| Actor | `I(): void` | unsure | Actor.java:4274; Type 65538 dispatch (Actor.q 1621); collision/state/animation logic. Object identity unknown. |
| Actor | `J(): void` | unsure | Actor.java:4308; Type 62 dispatch (Actor.q 1429); coordinates state with boss. Object identity unknown. |
| Actor | `K(): void` | `prepareBossState` | Actor.java:4378; Actor.q (1965, 1974) calls when boss state changes; sets animation/motion/next-state pattern. |
| Actor | `b(int, int, int, int, int, int, int, int): int` | `intersectLineWithRect` | Actor.java:4450; Calculates boundary intersection points in al and returns 0/1/2 count; not necessarily finite segment clipping. |
| Actor | `L(): void` | unsure | Actor.java:4520; Actor.q (1386) boss-state branch; updates motion and animation. Exact action unknown. |
| Actor | `M(): void` | unsure | Actor.java:4594; Actor.q (1338) boss-state branch; movement/animation state changes. Exact action unknown. |
| Actor | `N(): void` | unsure | Actor.java:4848; Type 58 dispatch (Actor.q 1417); uses encounter position data and spawned actors. Identity unknown. |
| Actor | `O(): void` | `spawnType58Actors` | Actor.java:4942; Actor.q (1324) calls to create group of type 58 actors and retain references. |
| Actor | `P(): void` | unsure | Actor.java:4958; Type 59 dispatch (Actor.q 1420); state transitions refer to boss flags. Identity unknown. |
| Actor | `Q(): void` | unsure | Actor.java:5007; Type 60 dispatch (Actor.q 1423); reacts to boss state. Identity unknown. |
| Actor | `y(): void` | `createBossAuxiliaryActor` | Actor.java:5096; Game initialization (4054) calls on type 55; creates auxiliary type 60 if absent. |
| Actor | `R(): boolean` | `isPlayerAboveSpeedThreshold` | Actor.java:5111; Actor.V calls before contact; tests path speed or horizontal velocity against threshold. |
| Actor | `S(): boolean` | unsure | Actor.java:5123; Checks specific player animation IDs and player/actor states; Actor.I/T use in contact decisions. Exact action labels unknown. |
| Actor | `T(): void` | unsure | Actor.java:5139; Type 65542 dispatch (Actor.q 2166); complex movement/contact/animation transitions. Identity unknown. |
| Actor | `U(): void` | `updateCollectibleState` | Actor.java:5375; Actor.q type 65543 dispatch (2169); moves actor toward player/screen and processes pickup via counter changes in Actor.a(Actor,int). |
| Actor | `a(short): void` | `spawnHudPickupAnimation` | Actor.java:5486; Actor.a(Actor,int) calls on some item collection (6446, 6451); creates screen-space type 65543 actor. |
| Actor | `V(): void` | unsure | Actor.java:5500; Type 65545 dispatch (Actor.q 2172); speed check, overlap and animation before removal. Identity unknown. |
| Actor | `e(boolean): void` | `updateRegionActorTrigger` | Actor.java:5552; Actor.q dispatches types 37/38 (1211–1219); tests linked actors inside region and dispatches actions. |
| Actor | `W(): void` | `updateActorStateTrigger` | Actor.java:5614; Actor.q dispatches type 39 (1220–1223); tests linked actor state and acts on other actors. |
| Actor | `z(): boolean` | unsure | Actor.java:5684; Base Actor checks ab <= 0; Actor.W tests. OVERRIDE Player.z():boolean performs player state changes (2578–2588); reconcile before renaming. |
| Actor | `A(): void` | `resetCameraBounds` | Actor.java:5692; Actor.X and Actor.n call on leaving camera trigger; restores selected bounds. |
| Actor | `a(Actor): void` | `enforceHorizontalCameraBounds` | Actor.java:5711; Player calls on current camera trigger (Player 1001); clamps actor position and zeros velX. |
| Actor | `X(): void` | `updateCameraBoundsTrigger` | Actor.java:5724; Type 40 dispatch; tests player in region, changes camera bounds, resets on exit. |
| Actor | `Y(): void` | `setAnimationFromParams` | Actor.java:5764; Copies ID from params to setAnim; Actor.q and Actor.Z invoke. |
| Actor | `Z(): void` | `updateParallaxPosition` | Actor.java:5768; Calls animation setup and computes position using camera-relative scaling; type 61 dispatch. |
| Actor | `a(int, int, int, int, int, int, int): Actor` | `spawnAnimatedActor` | Actor.java:5780; Wraps createDynamicActor, assigns layer/draw flags and initial animation; Actor.B(int) spawns effects using it. |
| Actor | `B(): void` | `applyParamDisplacement` | Actor.java:5788; Updates fixed world position with coordinate offsets in params, refreshes bbox. |
| Actor | `aa(): void` | `updateProximityAnimation` | Actor.java:5796; Type 41 dispatch; activates animation on player overlap then resets outside update region. |
| Actor | `ab(): void` | `updateSwingingActor` | Actor.java:5821; Type 42 dispatch; changes angular params and attachment state; Actor.r draws it as series (2191–2218). |
| Actor | `C(): void` | `updateAttachedPlayerFrame` | Actor.java:5926; Chooses player aframe using angle/direction flag and sets animation; Actor.ab calls. |
| Actor | `b(Actor): void` | `positionActorAtAngle` | Actor.java:5946; Actor.ab and Actor.e call to set another actor's position from local position, radius and trig angle params. |
| Actor | `ac(): void` | `updateMovingPlatform` | Actor.java:5958; Type 44 dispatch; updates movement/animation and carries attached player (6029). |
| Actor | `ad(): void` | unsure | Actor.java:6037; Type 45 dispatch; contact/animation states and player attachment. Identity unknown. |
| Actor | `d(Actor): void` | unsure | Actor.java:6097; Actor.e(Actor) calls during type 65547 interaction; changes actor/player pos and state. Action label unverified. |
| Actor | `e(Actor): void` | `updatePlayerLinkActor` | Actor.java:6115; Actor.q invokes type 65547 with null (2175); Actor.t passes other actor (2741); state of Actor.z-linked actor. |
| Actor | `t(int): int` | `getLinkAngleIndex` | Actor.java:6223; Actor.r (2286) reduces angle to select connection vertex offsets. |
| Actor | `ae(): void` | `updateEncounterZone` | Actor.java:6233; Actor.q dispatch type 48 (1242); checks zone overlap and scans matching actors then updates zone state. |
| Actor | `af(): void` | `updateRegionHazard` | Actor.java:6321; Type 50 dispatch (Actor.q 1250); player overlap calls contact handler, updates movement/tile collision; identity unknown. |
| Actor | `a(Actor, int): void` | `onActorInteraction` | Actor.java:6419; Actor.q/t helpers dispatch interaction by type. OVERRIDE Player.a(Actor,int):void must share name. |
| Actor | `B(int): void` | `spawnContactEffect` | Actor.java:6686; Actor.a(Actor,int) calls after contact; spawns animated actor at location. |
| Actor | `ag(): boolean` | unsure | Actor.java:6706; Tests player animation IDs; Actor.I uses when contact occurs. Exact action label unknown. |
| Actor | `ah(): void` | `updateRingRewardPickup` | Actor.java:6721; Type 52 dispatcher; player overlap triggers animation then Player.d(int,int,int) with positive amount; Player.d (2652–2673) spawns collectible actors without deducting rings. |
| Actor | `ai(): void` | `updateCheckpointTrigger` | Actor.java:6745; Type 51 dispatch; overlap calls Game.q() (6751), records animation/slot in saved data. Game.q (4926–4949) saves player state and camera bounds for restoration; checkpoint label supported. |
| Actor | `aj(): void` | `updateCrushingPlatform` | Actor.java:6770; Type 53 dispatch; moves/bound updates then applies special player state if tightly enclosed. Exact object identity unknown. |
| Actor | `u(int): void` | `positionBossAtMarker` | Actor.java:6862; Moves boss to Game.X marker coordinates and sets next state. |
| Actor | `ak(): void` | unsure | Actor.java:6869; Type 63 dispatch (Actor.q 1432); animation and spawning/removal. Identity unknown. |
| Actor | `al(): void` | `updateFallingActor` | Actor.java:6896; Type 64 dispatch; advances Y, spawns effect/removes on player overlap or boundary. |
| Actor | `am(): void` | unsure | Actor.java:6911; Type 65 dispatch (Actor.q 1438); player overlap, motion, collision, animation/removal. Identity unknown. |

## Game

329 declarations: 319 proposed, 10 unsure.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Game | `Z: Display` | `unusedDisplay` | L6: Game.Game line 3060 assigns Display; no other direct read in Game. |
| Game | `k: int` | `gameState` | L7: Game.x(int) line 405 dispatches on it; Game.onFrame lines 3215–3220 changes it on state transition. |
| Game | `aa: int` | `pendingGameState` | L8: Game.w(int) line 399 assigns; Game.onFrame line 3219 copies into game state. |
| Game | `ab: boolean` | `stateChangePending` | L9: Game.w(int) line 400 sets it; Game.onFrame lines 3215–3220 consumes it. |
| Game | `ac: boolean` | `stateEntryPending` | L10: Game.onFrame lines 3093–3097 calls the phase-0 entry handler on this flag, then clears it. |
| Game | `ad: int` | `stateElapsedMs` | L12: Game.onFrame lines 3096, 3224 resets then increments by frameDeltaMs; Game.x(int) uses it for splash timing. |
| Game | `o: int` | `viewHeight` | L15: Game.Q lines 3544–3547 initializes it with screen height minus borders; Game.G and Actor drawing use it in clip rectangle. |
| Game | `q: int` | `layerHeightTiles` | L17: Game.Q lines 3572–3574 sets it from layer height divided by tile size; distinguish already named mapHeightTiles (used differently by Actor). |
| Game | `v: int` | `cameraMaxY` | L22: Game.Q line 3574 computes the bound; Game.c(boolean) lines 4589–4590 clamps cameraY to it. |
| Game | `x: int` | `cameraMinY` | L24: Game.c(boolean) lines 4597–4598 clamps cameraY to it; Actor.X sets bound from region origin. |
| Game | `ae: int` | unsure | L25: Game.q and Game.t(int) lines 4940, 5043 save/restore this otherwise unreferenced field; semantic unknown. |
| Game | `af: int` | unsure | L26: Game.q and Game.t(int) lines 4941, 5044 save/restore this otherwise unreferenced field; semantic unknown. |
| Game | `y: Actor` | `activeCameraRegionActor` | L27: Actor.X lines 5728–5758 assigns on region entry; Game.r() clears and restores bounds; also used as active region in actor AI. |
| Game | `ag: int` | `cameraMode` | L30: Game.x(int) lines 1146–1153 selects follow versus task-driven camera; Game.X can set via event. |
| Game | `B: int` | `levelIndex` | L31: Game.Q lines 3440, 3538 uses as level pack offset; Game.I advances current level. |
| Game | `ah: int` | `timeTrialLevelIndex` | L32: Game.B(int) lines 2771–2789 clamps selection and starts timed mode; Game.a(long) uses it to index best times. |
| Game | `ai: boolean` | unsure | L33: Game.C/D/E save/load/reset this flag, but no other usage establishes its purpose in Game. |
| Game | `aj: int` | `highestUnlockedLevel` | L34: Game.z and Game.B(int) use it to filter level lists; Game.x(int) state 18 raises after completion (lines 1314–1315). |
| Game | `ak: int` | `highestTimeTrialLevel` | L35: Game.B(int) lines 2759–2781 computes available timed levels from completion/unlock bits and uses it to bound selection. |
| Game | `al: int[]` | `soundVolumeLevels` | L36: Game.v() line 333 passes selected element to Entity.setSoundVolume. |
| Game | `am: int` | unsure | L37: Game.C/D lines 2055, 2104 persist index; startup sets it alongside an, no consumer establishes semantics. |
| Game | `an: int` | unsure | L38: Game.C/D lines 2053, 2102 persist index; startup sets it alongside am, no consumer establishes semantics. |
| Game | `ao: byte[]` | `musicDurationSeconds` | L39: Game.onFrame line 3228 uses indexed durations times 1000 before restarting current sound. |
| Game | `ap: long` | `musicLoopStartMs` | L40: Game.a(int,int,boolean) lines 352–355 records currentTimeMillis when repeating; Game.onFrame uses elapsed difference. |
| Game | `aq: int` | `interruptedSoundId` | L41: Game.hideNotify lines 257–270 stores playing sound; Game.showNotify line 279 resumes; original log labels it interruptedSoundID. |
| Game | `ar: int` | `currentSoundId` | L42: Game.a(int,int,boolean) line 359 sets it after sound playback; Game.hideNotify records it. |
| Game | `as: boolean` | `resumeSoundLoop` | L43: Game.hideNotify lines 262–264 chooses loop behavior; Game.showNotify passes it to sound player. |
| Game | `at: int` | `activeLoadKind` | L44: Game.x(int) state 4 line 580 copies requested load kind; selects loading/unloading step. |
| Game | `au: int` | `screenStepOrScrollY` | L45: Game.x(int) state 4 increments as load progress; state 24 and Game.A(int) use as scrolling text Y. |
| Game | `av: int` | `loadStepCount` | L46: Game.x(int) state 4 sets max by load kind (585–592), tests completion and displays progress. |
| Game | `aw: int` | `requestedLoadKind` | L47: Game.x(int) state 4 copies into active load kind; Game.t() and Game.u() select unload. |
| Game | `ax: int` | `deferredGameState` | L48: Game.x() line 1612 transitions to it on completed load; Game.b(boolean) line 1807 transitions after animation. |
| Game | `ay: int` | `menuReturnState` | L49: Game.x(int) lines 870, 1205 uses as return destination from settings/help. |
| Game | `az: boolean` | `loadTransitionPending` | L50: Game.x(int) line 578 sets; Game.x() lines 1611–1614 waits for completion and clears. |
| Game | `aA: boolean` | `loadComplete` | L51: Game.x(int) lines 641–645 sets when step count reached; Game.x() consumes. |
| Game | `aB: boolean` | `drawLoadingProgress` | L52: Game.x(int) lines 595, 650, 656 enables loading screen/progress drawing. |
| Game | `aC: boolean` | unsure | L53: Game.x(int) lines 596, 652 always sets true for loading screen; exact intended distinction from bC unknown. |
| Game | `aD: String` | `loadStatusText` | L54: Game.v() and Game.Q assign diagnostic strings describing load steps. |
| Game | `aE: int` | `leftSoftKeyTextId` | L55: Game.b(int,int,boolean) assigns; Game.a(Graphics) draws at left bottom, with sentinel arrow. |
| Game | `aF: int` | `rightSoftKeyTextId` | L56: Game.b(int,int,boolean) assigns; Game.a(Graphics) draws at right bottom. |
| Game | `aG: boolean` | unsure | L57: Game.b(int,int,boolean) assigns and Game.onFrame line 3185 preserves/restores; no behavior consumes it. |
| Game | `aH: int[]` | `savedMenuSelectionIndices` | L58: Game.a(int,int[],int) line 1703 restores indexed selection; exiting state 6 saves at line 768. |
| Game | `aI: int[]` | `menuSourceTextIds` | L59: Game.a(int,int[],int) line 1693 stores input; Game.a(Graphics,int) line 1848 tests presence. |
| Game | `aJ: int[]` | `menuTextIds` | L60: Game.a(int,int[],int) copies into array; Game.a(Graphics,int) uses masked text IDs and disabled bit. |
| Game | `aK: int` | `menuSelectionIndex` | L61: Game.y() moves cursor and Game.a(Graphics,int) compares item against it. |
| Game | `aL: int` | `menuFirstVisibleIndex` | L62: Game.y() scrolls this bound with cursor; Game.a(Graphics,int) uses it to choose visible list entries. |
| Game | `aM: int` | `menuItemCount` | L63: Game.a(int,int[],int) sets to source length; Game.b(int,boolean) decrements after removing item. |
| Game | `aN: int` | `menuVisibleItemLimit` | L64: Game.a(int,int[],int) sets limit; Game.y and Game.a(Graphics,int) use it as viewport length. |
| Game | `aO: int` | `pendingMenuAction` | L65: Game.b(boolean) lines 1789–1819 dispatches deferred action when transition reaches endpoint. |
| Game | `aP: boolean` | `hasEnabledMenuItems` | L66: Game.y lines 1739–1748 tests menu disabled flags; callers guard selection with this value. |
| Game | `aQ: boolean` | `showMenuScrollArrows` | L67: Game.a(Graphics,int) lines 1829–1839 draws up/down arrow sprites only when true. |
| Game | `aR: int` | `selectedStageGroup` | L68: Game.A() changes group; Game.B() draws matching tab; Game.y(int) maps local row to global level. |
| Game | `aS: int` | `maxSelectableStageGroup` | L69: Game.B(int) line 2781 computes from max time trial level; Game.A caps group selection. |
| Game | `aT: int[]` | `stageTabColors` | L70: Game.b(int,int,int) line 2001 chooses tab fill color by group. |
| Game | `aU: int[]` | `mainMenuTextIds` | L71: Game.x(int) state 6 creates main menu with this array (line 749). |
| Game | `aV: int[]` | `pauseMenuTextIds` | L72: Game.x(int) state 11 creates in-game pause menu from this array (line 991). |
| Game | `aW: int[]` | `levelTitleTextIds` | L73: Game.x(int) state 24 and Game.C(int) use per-level text IDs in screen header. |
| Game | `aX: int[]` | `timeTrialResultMenuTextIds` | L74: Game.x(int) state 23 initializes timed result menu from this array (line 1428). |
| Game | `aY: int[]` | `stageGroup0TextIds` | L75: Game.bb array initializer line 78 combines three groups; Game.z selects group from bb. |
| Game | `aZ: int[]` | `stageGroup1TextIds` | L76: Game.bb array initializer line 78 combines three groups; Game.z selects group from bb. |
| Game | `ba: int[]` | `stageGroup2TextIds` | L77: Game.bb array initializer line 78 combines three groups; Game.z selects group from bb. |
| Game | `bb: int[][]` | `stageGroupTextIds` | L78: Game.z line 1923/1926 initializes menu with selected group; Game.D(int) maps global level to group. |
| Game | `bc: boolean` | `dialogVisible` | L79: Game.onFrame line 3100 selects modal draw/input branch; Game.b(boolean) toggles visibility on actions. |
| Game | `bd: boolean` | `dialogResultPending` | L80: Game.onFrame lines 3107–3115 marks dismissal/choice; screen handlers clear and inspect selected response. |
| Game | `be: int` | `dialogKind` | L81: Game.onFrame lines 3132, 3138 draws different dialog forms for values 0 and 1. |
| Game | `bf: int` | `dialogTextId` | L82: Game.c(int,int,boolean) stores text ID; Game.x(int) inspects which prompt returned. |
| Game | `bg: String` | `dialogRawText` | L83: Game.c(int,int,boolean) gets raw text and wraps it into cc. |
| Game | `bh: int` | `dialogSelection` | L84: Game.onFrame lines 3101–3102 toggles answer selection; screen handlers branch on it. |
| Game | `bi: boolean` | `dialogAllowsCancel` | L85: Game.onFrame line 3111 handles cancel when true; controls soft-key labels. |
| Game | `bj: int` | `dialogTextHeight` | L86: Game.c(int,int,boolean) measures wrapped text; Game.onFrame uses it to size dialog. |
| Game | `bk: int` | `elapsedTimeScore` | L87: Game.x(int) state 18 lines 1254–1259 derives score component from dK. |
| Game | `bl: int` | `actorInteractionScore` | L88: Game.x(int) state 18 lines 1276–1277 derives score from C and D counters; exact categories not confirmed. |
| Game | `bm: int` | `collectedItemScore` | L89: Game.x(int) state 18 lines 1263–1273 derives score from player parameter 13, also shown as HUD counter. |
| Game | `bn: int` | `totalStageScore` | L90: Game.x(int) state 18 line 1280 sums three score components; draws it on results screen. |
| Game | `bo: int` | `stageRankIndex` | L91: Game.x(int) state 18 derives rank from total score and indexes rank label array. |
| Game | `bp: String[]` | `rankLabels` | L92: Game.x(int) line 1355 and Game.a(Graphics,int) line 1906 display indexed rank labels. |
| Game | `bq: long` | `slowerTimeScoreThresholdMs` | L93: Game.x(int) state 18 compares elapsed time for scoring (line 1254). |
| Game | `br: long` | `fasterTimeScoreThresholdMs` | L94: Game.x(int) state 18 compares elapsed time for scoring (line 1256). |
| Game | `C: int` | `scoreCounter300` | L95: Game.x(int) state 18 line 1276 weights this counter by 300; Actor increments during interactions (line 6494). Avoid guessing entity category. |
| Game | `D: int` | `scoreCounter200` | L96: Game.x(int) state 18 line 1276 weights this counter by 200; Actor increments on interactions and state changes. |
| Game | `bs: boolean` | `soundEnabled` | L97: Game.a(int,int,boolean) gates playback on it; settings toggles it; persisted by Game.C/D. |
| Game | `bt: int` | `unlockedRewardBits` | L98: Game.F(int) lines 2928–2930 marks animation unlocks; Game.x(int) state 6 uses it to filter menu. |
| Game | `bu: boolean` | unsure | L99: Game.C and Game.D persist this boolean in record byte 0; no other observed behavior. |
| Game | `bv: boolean` | unsure | L100: Game.C and Game.D persist this boolean in record byte 1; no other observed behavior. |
| Game | `bw: int[]` | `bestLevelRanks` | L101: Game.x(int) state 18 improves per-level rank; Game.a(Graphics,int) displays ranks. |
| Game | `bx: int[]` | `bestLevelTimesMs` | L102: Game.a(long) lines 2863–2873 inserts elapsed time in 5-element sorted list per selected level. |
| Game | `by: int` | `unusedStartupValue` | L103: Game.x(int) startup sets zero; no other direct use in Game. |
| Game | `bz: int` | `levelDrawWarmupCounter` | L104: Game.G lines 2167–2172 delays full level draw; Game.a(Graphics) suppresses softkeys until ready. |
| Game | `bA: int` | `bootLoadStep` | L105: Game.x(int) startup phase 2 increments between sprite/sound loading stages. |
| Game | `bB: String[]` | `startupTextLines` | L106: Game.x(int) phase 2 splits text into lines for timed startup display; releases on exit. |
| Game | `bC: boolean` | `loadingScreenDirty` | L107: Game.x(int) state 4 lines 574, 652, 718–720 controls one-time drawing of load screen furniture. |
| Game | `bD: int[]` | `loadingTipTextIds` | L108: Game.x(int) state 4 selects indexed randomized text ID (line 708) to display during loading. |
| Game | `bE: int` | `loadingTipState` | L109: Game.x(int) state 4 initializes to zero then sets one after choosing wrapped tip. |
| Game | `bF: int` | `restartMenuMusic` | L110: Game.x(int) state 6 consumes this flag to start sound 0; settings and exit screens set it. |
| Game | `bG: int` | `settingsSelectionIndex` | L111: Game.x(int) state 7 changes with menu input; Game.H highlights indexed setting row. |
| Game | `bH: boolean` | `showAlternateAboutText` | L112: Game.A(int) lines 2648–2669 chooses alternate static text vs scrolling credits on this flag. |
| Game | `bI: String[]` | `creditsTextLines` | L113: Game.A(int) splits formatted version-dependent text and scrolls line array. |
| Game | `bJ: int` | `helpPageIndex` | L114: Game.x(int) state 15 increments modulo four and draws page number/header. |
| Game | `bK: int` | `helpSectionIndex` | L115: Game.x(int) state 15 derives grouping from page index; uses it to select heading text. |
| Game | `bL: int` | `resultsDismissedState` | L116: Game.x(int) state 18 sets 1 after continuing and guards results drawing. |
| Game | `bM: int` | `nextStageRoute` | L117: Game.I sets route for advancing level, reward screen or end; Game.J dispatches route. |
| Game | `bN: boolean` | `timeTrialMode` | L118: Game.B(int) sets true on timed selection, Game.t/u dispatch to timed result instead of normal completion/failure. |
| Game | `bO: int` | `newTimeRankIndex` | L119: Game.x(int) state 23 stores return of best-time insert; displays record position if nonnegative. |
| Game | `bP: long` | `resultTimeMs` | L120: Game.t() captures elapsed dK; Game.u() zeros it on failure; timed result screen displays it. |
| Game | `bQ: Actor` | `rewardDisplayActor` | L121: Game.F(int) allocates Actor for reward animation and paints surrounding reward slots. |
| Game | `bR: int[][]` | `levelRewardAnimationIds` | L122: Game.F(int) uses indexed reward IDs to check unlocked bits and start animation. |
| Game | `bS: int[]` | `rewardSlotAnimationIds` | L123: Game.F(int) maps slot index to animation and position in reward display. |
| Game | `bT: int` | `rewardDisplayState` | L124: Game.F(int) state machine controls animation, reveal and continue. |
| Game | `bU: int` | `rewardRevealAnimationId` | L125: Game.F(int) saves selected reveal animation then reuses it to identify unlocked slot. |
| Game | `bV: int` | `rewardSlotX` | L126: Game.F(int) computes slot X from index and positions reveal actor there. |
| Game | `bW: boolean` | `hasAutoPaused` | L127: Game.x(int) gameplay checks justResumed and this flag to pause once; pause exit clears. |
| Game | `bX: Sprite[]` | `tilesetSprites` | L129: Game.Q loads two tilesets and passes to Entity.loadLayer. |
| Game | `F: Sprite[]` | `fontSprites` | L130: Game.x(int) loads font sprite and char map; all text drawing uses index 0. |
| Game | `bY: Sprite` | `splashSprites` | L131: Game.x(int) state 2 draws first two frames during timed startup. |
| Game | `bZ: Sprite` | `hudSprites` | L132: Game.G uses for playfield overlays/meter graphics; also draws menu scroll arrows. |
| Game | `ca: Sprite` | `menuSprites` | L133: Game.x(int) loads pack 5 entry 3; Game.a(Graphics,int) and dialog UI paint menu decoration. |
| Game | `cb: Sprite` | `titleBackgroundSprite` | L134: Game.M loads from pack 5 entry 1; Game.N draws centered background. |
| Game | `cc: String` | `currentWrappedText` | L135: Game.c(int,int,boolean), Game.x(int), Game.A(int) and Game.g(int,int) prepare and draw it. |
| Game | `cd: int` | `currentTextHeight` | L136: Game.A(int) and Game.x(int) state 24 measure text and use for scroll extent. |
| Game | `ce: int` | `menuTransitionDirection` | L137: Game.b(boolean) tests positive vs negative to grow or shrink transition time and dispatch actions. |
| Game | `cf: long` | `menuTransitionElapsedMs` | L138: Game.b(boolean) increments/decrements using frame delta; Game.x(int) state 18 derives reveal clip. |
| Game | `cg: boolean` | `unusedInstanceFlag` | L139: Game.Game initializes false; no observed other direct field use. |
| Game | `ch: boolean` | `screenDirty` | L140: Game.x(int) and Game.onFrame use this flag to choose whether to redraw screens. |
| Game | `ci: boolean` | `pauseMenuDirty` | L141: Game.y sets during state 11 to redraw pause UI without full scene; Game.x(int) traces lines 1096–1121. |
| Game | `cj: Entity[]` | `tileLayerEntities` | L142: Game.Q allocates Entity array before loading two tile layers (lines 3546, 3565–3568). |
| Game | `ck: byte[]` | `levelActorData` | L143: Game.Q stores entry bytes and parses actor data; Game.t(int) reuses raw bytes on restart. |
| Game | `cl: long` | `requiredSpriteMask` | L144: Game.Q initializes mask and tests each sprite-slot bit; Game.a(byte[]) and Game.a(int,short[]) set bits. |
| Game | `cm: int` | `spriteLoadIndex` | L145: Game.Q increments across sprite entries while loading. |
| Game | `cn: int` | `levelPackBaseId` | L146: Game.Q uses base plus current level index for level pack name. |
| Game | `co: int` | `tilesetPackBaseId` | L147: Game.Q adds low-byte stage selector to tileset pack base ID. |
| Game | `cp: int[]` | `stageTypeFlags` | L148: Game.Q uses low byte for tileset pack selection; Game.n/o/p test high flags; no asset-dependent semantic claims. |
| Game | `cq: byte[][]` | `layerEntryPayloads` | L149: Game.Q reads six layer entries; passes triples to Entity.loadLayer and clears. |
| Game | `I: short[][]` | `levelActorParams` | L153: Game.a(byte[]) parses permanent actor definitions here; Game.S scans them to spawn active actors. |
| Game | `cs: byte[]` | `savedActorRemovedFlags` | L154: Game.q() stores removed flags per actor definition; Game.t(int) uses on restore. |
| Game | `ct: short[][]` | `regionActorParams` | L155: Game.a(byte[]) collects type 106 definitions separately; Game.S checks player containment for activation. |
| Game | `cu: int` | `regionActorCount` | L156: Game.a(byte[]) increments for each region record; Game.S scans this number. |
| Game | `cv: int` | `levelActorParamCount` | L158: Game.a(byte[]) counts actors in definition table; Game.K(int), Game.S use to iterate. |
| Game | `M: Actor[]` | `activeActors` | L161: Game.e(Actor) appends to active list; Game.S updates these actors; Player and Actor iterate. |
| Game | `N: int` | `activeActorCount` | L162: Game.e(Actor) increments and log calls list Active Actors; Game.S loops up to count. |
| Game | `cw: Actor[]` | `actorDrawList` | L163: Game.g(Actor) sorts actor into draw list; Game.G iterates drawing; overflow log explicitly names actorDrawList. |
| Game | `cx: int` | `actorDrawCount` | L164: Game.g(Actor) increments inserted count; Game.G uses loop limit. |
| Game | `cy: int[]` | `savedCameraState` | L166: Game.q() captures camera fields; Game.t(int) restores them. |
| Game | `cz: int[]` | `savedPlayerState` | L167: Game.q() sets from Actor.player.saveState; Game.t(int) restores via loadState. |
| Game | `cA: int` | `savedLevelIndex` | L168: Game.q() snapshots current level; Game.t(int) restores only if same level. |
| Game | `cB: int` | `removedActorIdCount` | L169: Game.b(Actor) increments on recording removed unique ID. |
| Game | `cC: short[]` | `removedActorIds` | L170: Game.b(Actor) records unique IDs of removed actors; no direct read in Game. |
| Game | `cD: byte[]` | `collisionTileData` | L171: Game.Q reads level entry 7; Game.e(int,int) extracts tile code. |
| Game | `P: int` | `actorScanFrameInterval` | L172: Game.S and Game.x(int) use frame count modulo interval for periodic actor scans. |
| Game | `cE: int` | `cameraLeadX` | L173: Game.c(boolean) adjusts and adds speed/facing-driven X offset to camera target. |
| Game | `Q: int` | `cameraCatchupXFixed8` | L174: Player sets at current fixed X when speed event starts; Game.c(boolean) adjusts toward player then resets. |
| Game | `R: int` | `cameraCatchupElapsedMs` | L175: Player resets alongside Q; Game.c(boolean) accumulates frameDeltaMs. |
| Game | `S: boolean` | `cameraCatchupLatched` | L176: Player toggles alongside Q; Game.c(boolean) clears on key release. |
| Game | `cF: boolean` | `unusedStaticFlag` | L177: No reads or writes observed beyond declaration in Game. |
| Game | `cG: int` | `cameraShakeOffsetX` | L178: Game.G toggles sign during shake; Game.c(boolean) adds offset to target X. |
| Game | `cH: int` | `cameraShakeOffsetY` | L179: Game.G toggles sign during shake; Game.c(boolean) adds offset to target Y. |
| Game | `cI: int` | `cameraShakeElapsedMs` | L180: Game.a(int,int,int) resets; Game.G increments until duration. |
| Game | `cJ: int` | `cameraShakeDurationMs` | L181: Game.a(int,int,int) computes duration from frame count and delta; Game.G compares elapsed time. |
| Game | `cK: int` | `cameraShakeAmplitudeX` | L182: Game.a(int,int,int) sets; Game.G alternates X offset magnitude. |
| Game | `cL: int` | `cameraShakeAmplitudeY` | L183: Game.a(int,int,int) sets; Game.G alternates Y offset magnitude. |
| Game | `cM: int` | `rawKeyMask` | L186: Game.keyPressed ORs key mask, Game.keyReleased clears; Game.onFrame derives held/pressed fields. |
| Game | `cN: int` | `releasedBeforeFrameMask` | L187: Game.keyReleased ORs key when not present in keysPressed; Game.onFrame clears raw input if nonzero. |
| Game | `cO: int[][]` | `rawPathSegmentRecords` | L188: Game.a(int[]) appends path records; Game.T resolves references and builds Actor.J paths; overflow log says segment_raw_data. |
| Game | `cP: int` | `rawPathSegmentCount` | L189: Game.a(int[]) increments, Game.T iterates and resets. |
| Game | `cQ: int` | `regionRectCapacity` | L190: Game.a(byte[]) allocates V with this count. |
| Game | `V: int[][]` | `levelRegionRects` | L191: Game.a(int,short[]) stores tile-aligned fixed-point rectangles for type 105; Game.d(Actor) tests containment. |
| Game | `cR: int` | `levelRegionRectCount` | L192: Game.a(int,short[]) increments on creating region; Game.d(Actor) checks up to count. |
| Game | `cS: String` | `debugCodeInput` | L193: Game.U constructs from numeric release buffer; compares against debug selectors. |
| Game | `cT: int[]` | `debugKeyHistory` | L194: Game.keyReleased records key code minus digit base; Game.U reads to construct code. |
| Game | `cU: boolean` | `debugCodeSubmitPending` | L195: Game.keyReleased sets on delimiter; Game.U consumes and clears. |
| Game | `cV: int` | `debugFlags` | L196: Game.U toggles bit by matching input; Game.s(int) tests bit. |
| Game | `cW: int` | `debugKeyHistoryIndex` | L197: Game.keyReleased increments modulo history length; Game.U resets after submission. |
| Game | `cX: String[]` | `debugCodeStrings` | L198: Game.U compares submitted string to each entry to toggle debug bit; values not reproduced. |
| Game | `cY: byte[]` | `levelTaskData` | L199: Game.Q reads level entry 9; Game.u(int) locates task and Game.X interprets data. |
| Game | `W: boolean` | `taskRunning` | L200: Game.u(int) sets when starting; Game.s clears; Game.x(int) checks before stepping task. |
| Game | `cZ: boolean` | `taskSkipEnabled` | L201: Game.X toggles in response to event; Game.S allows input to skip task iff this flag true. |
| Game | `da: int` | `taskScanIndex` | L202: Game.u(int) initializes and advances while finding task by index. |
| Game | `db: int` | `taskStartOffset` | L203: Game.u(int) advances across task records then initializes instruction offset. |
| Game | `dc: int` | `taskEndOffset` | L204: Game.u(int) computes from length and start; Game.X tests instruction cursor against end. |
| Game | `dd: int` | `taskInstructionOffset` | L205: Game.X reads and advances byte offset and rewinds for animation wait. |
| Game | `de: int` | `taskInstructionCount` | L206: Game.X increments per instruction and decrements when rewinding; used in diagnostics. |
| Game | `df: int` | `taskWaitFrames` | L207: Game.X sets from wait command and decrements each task frame. |
| Game | `dg: int` | `taskCameraXFixed8` | L208: Game.u(int) initializes from camera position; Game.X interpolates and Game.x(int) uses it for camera mode. |
| Game | `dh: int` | `taskCameraYFixed8` | L209: Game.u(int) initializes from camera position; Game.X interpolates and Game.x(int) uses it for camera mode. |
| Game | `di: int` | `taskCameraTargetXFixed8` | L210: Game.X sets on camera MoveTo event; interpolation reads it. |
| Game | `dj: int` | `taskCameraTargetYFixed8` | L211: Game.X sets on camera MoveTo event; interpolation reads it. |
| Game | `dk: int` | `taskCameraMoveFrames` | L212: Game.X sets camera move duration and decrements during interpolation. |
| Game | `X: Actor[]` | `taskActors` | L213: Game.u(int) allocates; Game.X creates/deletes and animates actors in this array; Game.S draws. |
| Game | `dl: int[]` | `taskAnimationBases` | L214: Game.X stores animation base values and combines with requested animation in task commands. |
| Game | `dm: boolean` | `taskFastForward` | L215: Game.W sets while skipping and Game.X bypasses animation wait when true. |
| Game | `dn: boolean` | `taskDialogWaiting` | L216: Game.X sets when displaying dialog wait and Game.onFrame clears when pages complete. |
| Game | `do_: int` | `taskDialogWaitFrames` | L217: Game.X stores wait length to reuse in dialog waiting. |
| Game | `dp: int` | `dialogSpeakerSlot` | L218: Game.g(int,int) chooses source task actor or special display actor by speaker; Game.G uses to choose render mode. |
| Game | `dq: int` | `dialogMessageTextId` | L219: Game.g(int,int) stores parameter and retrieves localized text by it. |
| Game | `dr: boolean` | `taskDialogVisible` | L220: Game.g(int,int) sets; Game.G draws dialog when true; cleared on close. |
| Game | `ds: int` | `taskDialogX` | L221: Game.g(int,int) initializes near speaker; Game.G animates toward final position. |
| Game | `dt: int` | `taskDialogY` | L222: Game.g(int,int) initializes near speaker; Game.G animates toward final position. |
| Game | `du: int` | `taskDialogWidth` | L223: Game.g(int,int) initializes width; Game.G expands and uses in clipping. |
| Game | `dv: int` | `taskDialogHeight` | L224: Game.g(int,int) initializes height; Game.G expands and uses in clipping. |
| Game | `dw: int` | `taskDialogStepX` | L225: Game.g(int,int) calculates X increment toward target; Game.G applies it to dialog X. |
| Game | `dx: int` | `taskDialogStepY` | L226: Game.g(int,int) calculates Y increment toward target; Game.G applies it to dialog Y. |
| Game | `dy: int` | `taskDialogPage` | L227: Game.g(int,int) initializes to zero; Game.onFrame advances; Game.G draws indexed page. |
| Game | `dz: int` | `taskDialogPageCount` | L228: Game.g(int,int) assigns generated page array length; Game.onFrame checks completion. |
| Game | `dA: String` | `taskDialogContinueLabel` | L229: Game.G draws this flashing label near dialog bottom right. |
| Game | `dB: String[]` | `taskDialogPages` | L230: Game.g(int,int) constructs wrapped text pages; Game.G draws selected page. |
| Game | `dC: Actor` | `taskDialogActor` | L231: Game.g(int,int) creates dynamic actor for special speaker; Game.G moves and removes it. |
| Game | `dD: int` | `taskDialogActorFrames` | L232: Game.G increments per frame of actor motion; Game.g(int,int) resets or completes count. |
| Game | `dE: boolean` | `taskDialogActorLeaving` | L233: Game.X sets and reverses actor velocity on leave event; Game.G removes when finished. |
| Game | `dF: int` | `letterboxBarHeight` | L234: Game.G increments/decrements black bar height during letterbox effect. |
| Game | `dG: int` | `letterboxState` | L235: Game.X selects letterbox modes; Game.G draws and animates bars. |
| Game | `dH: int` | `letterboxTargetHeight` | L236: Game.X sets bar target; Game.G tests current size against it. |
| Game | `dI: int` | `screenOverlayState` | L237: Game.X selects overlay state; Game.S updates transitions; Game.G draws overlay. |
| Game | `dJ: int` | `screenOverlayAmount` | L238: Game.S increments/decrements overlay amount; Game.G uses overlay amount while drawing. |
| Game | `Y: boolean` | `pausePlayerMeterDrain` | L239: Player.aa checks false before decrementing parameter 20; Game.X toggles via event (lines 5475–5479). Meter meaning not inferred. |
| Game | `dK: long` | `levelElapsedMs` | L240: Game.G accumulates milliseconds; Game.t() saves on completion; Game.x(int) uses for elapsed-time score. |
| Game | `dL: String` | `levelTimerText` | L241: Game.G formats dK and draws in HUD. |
| Game | `dM: int[][]` | `timedIdSlots` | L242: Game.f(int,int) queues ID and timeout in fixed-length array; no direct consumer observed; exact purpose unknown. |
| Game | `dN: int` | `lastSpeedMeterWidth` | L243: Game.G computes bar from player velocity and redraws only when value changes. |
| Game | `dO: String` | `lastHudCounterText` | L244: Game.G formats player parameter 13 and compares string before redrawing. |
| Game | `dP: int` | `lastPlayerMeterWidth` | L245: Game.G caches player parameter 15 scaled to wide bar when second actor not present. |
| Game | `dQ: int` | `lastHudParam14` | L246: Game.G compares rendered counter to player parameter 14; semantics of counter not independently established. |
| Game | `dR: boolean` | `hudBackgroundDirty` | L247: Game.G clears after drawing HUD background; task and level transitions set. |
| Game | `dS: int` | `lastOtherActorMeterWidth` | L248: Game.G caches scaled Actor.A parameter 1 for second meter. |
| Game | `dT: int` | `lastPlayerNarrowMeterWidth` | L249: Game.G caches player parameter 15 scaled to narrow bar with second actor present. |
| Game | `dU: int` | `hudBarWidthScratch` | L250: Game.G uses temporary width in calculations for several different meters. |
| Game | `dV: boolean` | `hudValuesDirty` | L251: Game.G forces redraw of meter/counter values on this flag; task/level transitions set. |
| Game | `dW: boolean` | `timeTrialFailed` | L252: Game.u() sets true and resultTimeMs zero; Game.t() sets false; timed results choose corresponding text. |
| Game | `dX: boolean` | `creditsAdvanceRequested` | L253: Game.x(int) state 26 sets on input then transitions to state 14; Game.A(int) checks it to switch text behavior. |
| Game | `o(): void` | `ensureLevelMusic` | L283: Game.o() selects stage music only when channel 0 not playing; called from gameplay phase Game.x(int). |
| Game | `v(): void` | `initializeSoundEngine` | L326: Game.v() loads string table, initializes sound slots and loads common sound entries; startup handler calls it. |
| Game | `a(int, int, boolean): void` | `playGameSound` | L346: Game.a(int,int,boolean) gates sound enabled, calls Entity.playSound and tracks current ID/repeat. |
| Game | `k(int): void` | `stopPrimarySound` | L368: Game.k(int) stops channel 0 and clears repeat timer; argument unused. |
| Game | `w(): void` | `stopGameSounds` | L375: Game.w() clears repeat timer, calls Entity.stopAllSounds. |
| Game | `l(int): void` | `releasePrimarySound` | L380: Game.l(int) releases channel 0 when enabled; argument unused. |
| Game | `v(int): boolean` | `isPrimarySoundPlaying` | L386: Game.v(int) checks channel 0 playback, returns false on disabled/error. |
| Game | `w(int): void` | `requestGameState` | L398: Game.w(int) sets pending state and transition flag consumed by Game.onFrame. |
| Game | `x(int): void` | `runStatePhase` | L403: Game.x(int) dispatches game states with phases entry, update, render, exit; Game.onFrame calls with respective phases. |
| Game | `x(): boolean` | `tryFinishLoadTransition` | L1610: Game.x() transitions to queued state only when load flags pending/complete; clears both transition values. |
| Game | `a(int, int, boolean, boolean): Sprite` | `loadSpriteFromPack` | L1621: Game.a(int,int,boolean,boolean) delegates to Game.b with null sprite to allocate new; exact prior PR candidate. |
| Game | `a(Sprite, int, int, boolean, boolean): Sprite` | `loadSpriteFromPackInto` | L1625: Game.a(Sprite,int,int,boolean,boolean) delegates to Game.b with target sprite; name distinct from core to avoid same-signature clash. |
| Game | `b(Sprite, int, int, boolean, boolean): Sprite` | `loadSpriteFromPack` | L1629: Game.b(Sprite,int,int,boolean,boolean) reads entry, invokes Sprite.load, controls caching and module data release; exact prior PR candidate. |
| Game | `b(int, int, boolean): void` | `setSoftKeyLabels` | L1654: Game.b(int,int,boolean) stores left/right text IDs and extra flag; Game.onFrame saves/restores these around dialog display. |
| Game | `a(Graphics): void` | `drawSoftKeyLabels` | L1660: Game.a(Graphics) renders text at screen bottom left/right with sprite decoration. |
| Game | `a(int, int[], int): void` | `initializeMenuItems` | L1692: Game.a(int,int[],int) copies IDs, restores saved index and sets visible list bounds. |
| Game | `b(int, boolean): void` | `removeMenuItem` | L1712: Game.b(int,boolean) locates ID and shifts remainder; called from level and main menu filtering. |
| Game | `y(): void` | `updateMenuSelection` | L1738: Game.y() scans enabled entries and handles previous/next movement and scrolling. |
| Game | `b(boolean): boolean` | `updateMenuTransition` | L1789: Game.b(boolean) advances elapsed transition, opens/closes dialog or switches game state. |
| Game | `a(Graphics, int): void` | `drawMenuItems` | L1828: Game.a(Graphics,int) paints visible rows, selection, disabled state, scroll arrows and optional rank/time columns. |
| Game | `z(): void` | `initializeStageSelectionMenu` | L1917: Game.z() populates selected group stage rows, removes levels above allowed index. |
| Game | `A(): void` | `updateStageSelectionMenu` | L1933: Game.A() changes stage group with input and updates list cursor. |
| Game | `y(int): int` | `getLevelIndexForGroupRow` | L1968: Game.y(int) adds preceding group lengths to local row, returning global stage index. |
| Game | `B(): void` | `drawStageSelectionMenu` | L1979: Game.B() paints stage group tabs and list. |
| Game | `b(int, int, int): void` | `drawStageGroupTab` | L2000: Game.b(int,int,int) draws tab rectangle, sprite and indexed stage label. |
| Game | `c(int, int, boolean): void` | `prepareConfirmationDialog` | L2011: Game.c(int,int,boolean) stores dialog text/choice/cancel state and measures wrapped text. |
| Game | `z(int): void` | `setRgbColor` | L2023: Game.z(int) masks to low 24 bits before setting graphics color; avoid inherited GameLib.setColor signature. |
| Game | `e(int, int, int, int): void` | `fillClippedRect` | L2027: Game.e(int,int,int,int) fills intersection of requested rectangle and current clip. |
| Game | `C(): void` | `saveProgressRecord` | L2041: Game.C() writes settings/progress/ranks/times to RecordStore record; Game.x(int) calls on progress changes. |
| Game | `D(): void` | `loadProgressRecord` | L2088: Game.D() reads settings/progress and creates blank record if absent. |
| Game | `E(): void` | `resetProgress` | L2134: Game.E() clears level progress, reward bits, ranks and times. |
| Game | `F(): boolean` | `hasSavedLevel` | L2153: Game.F() checks current level index nonnegative; main menu uses to enable continue. |
| Game | `a(int, int, String, int, int, int): void` | `drawCenteredText` | L2161: Game.a(int,int,String,int,int,int) sets font palette and draws centered at requested coordinates; unused arguments ignored. |
| Game | `G(): void` | `drawLevelAndHud` | L2166: Game.G() renders tile layers, draw list and HUD/overlays; gameplay render calls it. |
| Game | `H(): void` | `drawSettingsMenu` | L2481: Game.H() draws current sound toggle and optional reset setting with selection highlight. |
| Game | `m(int): void` | unsure | L2529: Game.m(int) has empty body; Actor calls with duration-like values, but actual effect absent. |
| Game | `d(String): String[]` | `splitTextLines` | L2532: Game.d(String) splits string on newline into array; startup/credits callers. |
| Game | `A(int): void` | `runCreditsPhase` | L2560: Game.A(int) formats version text and handles scrolling display and alternate page. |
| Game | `I(): void` | `advanceStageRoute` | L2695: Game.I() chooses reward, advance or end route, then invokes Game.J. |
| Game | `J(): void` | `dispatchStageRoute` | L2736: Game.J() chooses state transition/unload according to route chosen by Game.I. |
| Game | `B(int): void` | `runTimeTrialSelectionPhase` | L2754: Game.B(int) prepares unlocked timed levels, handles selection and renders stage tabs. |
| Game | `C(int): void` | `runTimeTrialRecordPhase` | L2810: Game.C(int) renders selected level's saved times and handles start/back confirmation. |
| Game | `a(long): int` | `insertBestLevelTime` | L2854: Game.a(long) inserts positive elapsed time into sorted top-five per selected level and returns insert index. |
| Game | `D(int): int` | `getStageGroupForLevel` | L2880: Game.D(int) determines group by subtracting group lengths. |
| Game | `E(int): int` | `getLevelRowInSelectedGroup` | L2896: Game.E(int) converts overall level index to row in currently selected group. |
| Game | `F(int): void` | `runRewardDisplayPhase` | L2906: Game.F(int) runs reward animation/unlock display and continue action. |
| Game | `K(): void` | `initializeSpriteSlots` | L3245: Game.K() allocates or reinitializes 64 Sprite slots. |
| Game | `L(): void` | `releaseLevelResources` | L3261: Game.L() clears actors, caches, tile layers and resets state counters. |
| Game | `M(): void` | `ensureTitleBackgroundLoaded` | L3282: Game.M() lazily loads title/menu background sprite from pack. |
| Game | `N(): void` | `drawMenuBackground` | L3290: Game.N() paints title background if available or clears screen. |
| Game | `O(): void` | `unloadLevelStep` | L3300: Game.O() performs one resource-unload action depending on step counter; Game.x(int) state 4 calls. |
| Game | `P(): void` | `unloadAllLevelSteps` | L3324: Game.P() loops all unload steps then resets step to zero. |
| Game | `G(int): boolean` | `isBaseTilesetStageZero` | L3332: Game.G(int) tests selector low byte zero and excludes alternate mode bit. |
| Game | `H(int): boolean` | `hasStageFlag1And512` | L3340: Game.H(int) tests combined stage flags; used in music selection; avoid naming presumed stage type. |
| Game | `n(int): boolean` | `isAlternateModeStage` | L3348: Game.n(int) checks flag 256; Game.Q selects palette 1 based on result and Player uses for differing stage handling. |
| Game | `I(int): boolean` | `isTilesetStageOne` | L3356: Game.I(int) tests low-byte selector == 1; used to choose music. |
| Game | `J(int): boolean` | `isTilesetStageTwo` | L3364: Game.J(int) tests low-byte selector == 2; used to choose music. |
| Game | `o(int): boolean` | `hasStageFlag512` | L3372: Game.o(int) tests flag 512; used by Player/Actor and camera. Specific mode interpretation unverified. |
| Game | `p(int): boolean` | `hasStageFlag2And512` | L3380: Game.p(int) checks combined flags; used for music and Actor mode conditions. |
| Game | `Q(): void` | `loadLevelStep` | L3388: Game.Q() performs incremental level pack, sprite/tileset and runtime loading; invoked in loading state; prior PR candidate. |
| Game | `e(Actor): void` | `addActiveActor` | L3600: Game.e(Actor) appends to active array, logs active limit; Game.S calls when collecting active actors. |
| Game | `b(Actor): void` | `removeActorPermanently` | L3610: Game.b(Actor) marks actor removed, tracks ID, sets removal flag on actor definition, releases slot. |
| Game | `f(Actor): void` | `removeLevelActor` | L3643: Game.f(Actor) frees actor pool slot and removes from current list without permanent removal flag. |
| Game | `R(): void` | `cullDistantActors` | L3672: Game.R() removes actors outside distance from player (with explicit exceptions); called during gameplay update. |
| Game | `a(byte[]): void` | `parseLevelActorData` | L3722: Game.a(byte[]) initializes actor tables, parses raw entry records, collects special region/path definitions. |
| Game | `a(int, short[]): Actor` | `instantiateLevelActor` | L3846: Game.a(int,short[]) marks active definition, initializes actor and sets sprite; Game.S invokes when spawning. |
| Game | `K(int): void` | `sortActorParamsByX` | L4116: Game.K(int) sorts definitions by X before runtime scans; argument unused. |
| Game | `e(int, int): int` | `getCollisionTileCode` | L4128: Game.e(int,int) indexes collision data; Game.G displays codes in debug grid. |
| Game | `a(Actor[], Actor, int, int): void` | `insertActorIntoList` | L4144: Game.a(Actor[],Actor,int,int) shifts elements right then inserts; Game.g uses for sorted draw list. |
| Game | `q(int): Actor` | `findLevelActorById` | L4154: Game.q(int) searches current levelActors by actorId and returns matching Actor. |
| Game | `g(Actor): void` | `insertActorInDrawOrder` | L4169: Game.g(Actor) inserts actor into sorted draw list based on layer/X. |
| Game | `c(Actor): boolean` | `shouldUpdateActor` | L4188: Game.c(Actor) tests actor flags/visibility; Game.S uses when collecting active actor updates. |
| Game | `h(Actor): boolean` | `shouldDrawActor` | L4206: Game.h(Actor) tests actor flags/visibility; Game.S uses before adding actor to draw list. |
| Game | `S(): void` | `updateActorListsAndActors` | L4226: Game.S() collects actors, updates active actor list/draw list and invokes actor update methods. |
| Game | `c(int, int, int): int` | `clampInt` | L4470: Game.c(int,int,int) clamps within inclusive bounds; Game.c(boolean) and gameplay use for camera. |
| Game | `L(int): int` | `getSmoothedCameraDelta` | L4474: Game.L(int) adjusts requested signed delta; camera updates add it. |
| Game | `c(boolean): void` | `updateFollowCamera` | L4498: Game.c(boolean) computes player-relative camera target and clamps/smooths offsets. |
| Game | `a(int, int, int): void` | `startCameraShake` | L4602: Game.a(int,int,int) sets shake amplitudes and duration; Game.G alternates offsets while active. |
| Game | `M(int): int` | `mapKeyCodeToMask` | L4635: Game.M(int) maps phone key codes to internal bit masks; input callbacks use it. |
| Game | `a(boolean): boolean` | `hasNewKeyInput` | L4730: Game.a(boolean) checks keysHeld mask nonzero; Game.onFrame derives this from newly present bits despite legacy field naming. |
| Game | `a(int, boolean): boolean` | `isKeyMaskActive` | L4738: Game.a(int,boolean) tests requested mask against either full/raw current mask or new-key mask; preserve existing parameter meaning. |
| Game | `r(int): void` | `clearKeyMask` | L4754: Game.r(int) removes selected key bits from pressed, held and raw key masks; callers clear on state changes. |
| Game | `a(int[]): void` | `addRawPathSegment` | L4760: Game.a(int[]) appends segment definition; called by Game.a(int,short[]) for path records. |
| Game | `T(): void` | `buildPathSegments` | L4774: Game.T() resolves path-record links and builds actor path arrays; called after raw actor load. |
| Game | `d(Actor): int` | `findContainingLevelRegion` | L4872: Game.d(Actor) checks region rectangles and returns matching index; Player uses result. |
| Game | `U(): void` | `updateDebugInputAndOverlay` | L4882: Game.U() handles debug code submission and renders frame rate/memory overlays based on flags. |
| Game | `s(int): boolean` | `isDebugFlagSet` | L4918: Game.s(int) tests bit in debug mask; Game.G and Game.U use. |
| Game | `q(): void` | `saveCheckpointState` | L4926: Game.q() snapshots level ID, player state, removed flags and camera state. |
| Game | `r(): void` | `clearActiveCameraRegion` | L4949: Game.r() clears current region actor and restores boundaries; also resets camera catch-up. |
| Game | `V(): void` | `clearActorTables` | L4959: Game.V() releases actor pools, draw/active arrays and definitions. |
| Game | `t(int): void` | `restartLevelState` | L4975: Game.t(int) resets level actor data or restores saved checkpoint data depending on mode. |
| Game | `u(int): boolean` | `startLevelTask` | L5061: Game.u(int) finds task by index and initializes interpreter state; debug log labels StartTask. |
| Game | `s(): void` | `stopLevelTask` | L5103: Game.s() stops task, drops actor and animation-base arrays, resets camera mode; debug log labels StopTask. |
| Game | `W(): void` | `skipLevelTask` | L5118: Game.W() fast-forwards interpreter until end, removes dialog actor, stops task. |
| Game | `X(): void` | `stepLevelTask` | L5142: Game.X() processes task instructions, waits and motion; used by gameplay and skip. |
| Game | `g(int, int): void` | `showTaskDialog` | L5523: Game.g(int,int) prepares speaker position, animating dialog, wrapped pages and text. |
| Game | `a(Graphics, int, int, int, int, int): void` | `drawRoundedPanel` | L5620: Game.a(Graphics,int,int,int,int,int) paints panel with stepped rounded rows; Game.G calls for dialog layers. |
| Game | `f(int, int): void` | `queueTimedId` | L5666: Game.f(int,int) queues ID and duration in fixed-size slots; semantic of ID uncertain, second argument unused. |
| Game | `b(long): String` | `formatElapsedTime` | L5696: Game.b(long) turns milliseconds into minutes, seconds and centiseconds. |
| Game | `c(long): String` | `formatRecordTime` | L5710: Game.c(long) formats elapsed time or placeholder for absent record. |
| Game | `t(): void` | `onLevelCompleted` | L5719: Game.t() saves elapsed time, routes time-trial result or normal completion; Actor triggers at completion. |
| Game | `u(): void` | `onLevelFailed` | L5734: Game.u() marks failure and routes time-trial result or retry dialog; Player invokes on failure. |

## Player

61 declarations: 59 proposed, 2 unsure.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Player | `ah: int` | `previousState` | Player.i(int,int) saves Actor.state on entry; Player.d(boolean) restores it after an animation chain (Player.java:1010–1015, 2886–2925). |
| Player | `ai: int` | `previousStateArg` | Player.i(int,int) saves inherited Actor.q alongside the previous state; Player.d(boolean) restores the pair. Coordinate wording with Actor.q field's candidate name. |
| Player | `aj: int` | `maxMoveSpeedFixed` | Player.q() selects a cap according to mode/path and limits Actor.U or passes the cap to Actor.a(int,boolean,boolean,int); Player.D(int) can raise it; same 8-bit-fraction units as velocity. |
| Player | `ak: int` | unsure | Player.q() tests bit 0 for a synthetic directional-input branch and clears it when the direction test fails (Player.java:191–201); no setter found in this snapshot, so the reason for the flag is uncertain. |
| Player | `ab: int` | `abilityFlags` | Player.a(int,int,int,boolean,int) assigns mode-specific bitsets; Player.v(int) tests them to gate control/attack/motion behavior. Game.g(int,int) tests bit 0 when selecting a text ID; exact meaning of every bit unverified. |
| Player | `ac: int` | `excludedPathSegmentKey` | Player.V() packs the departing path index and segment index into this value; Player.L() excludes matching candidates; Actor.w() resets it on attachment or sets its low bits when unattached; -1 means no specific exclusion. |
| Player | `ad: int` | `disabledKeyMask` | Player.j(int,int) sets it and Player.O() clears it; Game.onFrame() masks these bits out of both key masks when Player.ae is active. |
| Player | `ae: int` | `disabledKeyFramesRemaining` | Game.onFrame() decrements positive values once per frame and blocks keys while nonzero; -1 gives indefinite blocking; Player.j(int,int) sets -1, Player.O() sets 0. |
| Player | `al: Actor` | `aimTarget` | Player.ab() assigns nearest directional target and aims an actor toward it; Player.q() and Player.j() clear the reference. |
| Player | `am: Actor` | `pendingInteractionActor` | Player.q() sets this on an acquisition animation and later consumes it for attachment or movement toward an actor; Player.a(Actor,int,int) also sets it for an approach interaction. |
| Player | `af: int` | `allocateCollisionResultsForNextActor` | Player.d(int,int,int) sets this integer latch immediately before Actor.createDynamicActor; Actor.initFromParams(short[]) allocates the H collision-result array when the latch is 1, then resets it. |
| Player | `ag: int` | `scatteredRingRecoveryCount` | Player.d(int,int,int) caches the current collectible counter before zeroing it; Actor.a(Actor,int) restores that count for a particular recovery actor ID. Game.G() renders the same counter in its HUD. |
| Player | `an: int` | `lastComboPressFrame` | Player.d(boolean) records Game.frameCounter when the action button is newly pressed, uses the difference for chaining, and clears on reset/end. |
| Player | `ao: boolean` | `comboPressWithinWindow` | Player.d(boolean) compares the current and previous action-press frame against a window and uses this flag to advance the next animation; reset/end clears it. |
| Player | `v(int): boolean` | `hasAbilityFlag` | Tests a bitmask against Player.ab; Player.q() and V() gate mode abilities with it. Actor.v(int) is a separate private method and not an override. |
| Player | `j(): void` | `resetPlayerStatics` | Resets excluded path key, blocked-key mask, aim target, and ability flags; Game.L() calls it when clearing level state after Actor.clearStaticActors(). |
| Player | `a(int, int, int, boolean, int): void` | `initPlayer` | Called by Game.a(int,short[]) for player records; initializes bounds, state, layer, position in fixed point, initial params, abilities, collision array; adds the player to the actor list. |
| Player | `D(): boolean` | `isFollowingPath` | True for states 1 and 2; Actor.w() branches to Player.G() when true; Player.L() selects these states when attaching to a path; note Actor.containsPlayer() is unrelated. |
| Player | `P(): boolean` | `isOnSegmentFlag512` | Requires a path, Player.D(), and bit 512 of Actor.f(path,segment); Player.i(int,int) and L() use it to select special animation and minimum speed. Detailed physical role of flag not confirmed. |
| Player | `E(): boolean` | `hasCurrentSegmentFlag256` | Tests bit 256 via Actor.f(current path,current segment); Actor.d(int,int) checks it while advancing along paths. Exact geometric name of flag not confirmed. |
| Player | `F(): boolean` | `hasNextSegmentFlag256` | Chooses adjacent segment according to path direction, validates index against Actor.s(path), tests bit 256; used alongside Player.E() by Actor.d(int,int). |
| Player | `Q(): boolean` | `isOnPathFlag2048` | Requires Player.D() and bit 2048 from Actor.r(path); selects special motion cap and animation in Player.q(), V(), L(). Avoid a specific path-type label until independently confirmed. |
| Player | `G(): void` | `advanceAlongPath` | Actor.w() invokes it for a path-following player; delegates to Actor.d(int,int) with path speed, then chooses an updated animation if path and segment remain unchanged. Actor.G() is a private unrelated boolean method. |
| Player | `q(): void` | `updateActor` | **Override coordination:** Actor.q(). Game.S() ticks active actors through virtual q(); Player version handles control/state, counters, speed changes, and update-area bounds. Shared name agreed with Actor research. |
| Player | `i(int, int): void` | `setPlayerState` | Saves previous state and inherited state argument, assigns new ones, adjusts collision flags/path detachment, and selects necessary animation; e.g. Player.L() calls it on path attachment. |
| Player | `B(int): boolean` | `updateSpeedAnimation` | Player.q() supplies absolute horizontal or path speed; this method changes movement animation at speed thresholds and returns whether control/acceleration should proceed. Recurses after some transitions. |
| Player | `R(): boolean` | `requiresSlopeMotion` | Evaluates path-segment flags and endpoint slope geometry. Player.q() uses it when path speed becomes zero to force motion rather than remain idle; exact threshold behavior retained as uncertain by segment type. |
| Player | `S(): boolean` | `usesInclinedIdlePose` | Returns true for a particular segment flag or approximately 45-degree endpoint angle; Player.V() and q() select the path-adjusted idle animation when true. |
| Player | `T(): void` | `beginBrakeOrTurnAnimation` | Player.q() invokes on changes of directional input; plays transition sound and selects speed-dependent animations or targeted variant. Player.V() tests their completion to exit the transition, including an explicit facing flip for variant 200. Exact visual meanings not asserted. |
| Player | `C(int): boolean` | `isActionChainAnimation` | Membership test for four animation IDs; Player.q() and U() use it to avoid reinitializing an ongoing action and Player.V() transitions between these animations on action input. |
| Player | `U(): void` | `beginActionChain` | Called on enabled action input during movement in Player.q(); if not already in selected action/transition animations, starts animation 199 and plays sound. |
| Player | `w(int): void` | `forceBackwardInputForFrames` | Stores duration in player param 30; Player.q() decrements it and isPressingBackward(boolean) returns true while positive. Game.X() sets it from a task. Actor.w(int) is private and unrelated. |
| Player | `H(): void` | `updatePathSlopeAcceleration` | Computes signed contribution from current segment endpoint geometry, direction and flags, assigns inherited Actor.V; Player.q() adds the contribution to path speed. |
| Player | `x(int): int` | `getBaseAnimationId` | Normalizes families of animation variants to base IDs, used by Player.B(), V(), y() and Actor.setAnim(int,int). Actor.getSprite(int) is unrelated. |
| Player | `V(): void` | `handleGroundControls` | Player.q() calls it for default ground state and supported player state; Player.W() also delegates normal path controls. Handles jumps, action input, directional/idle transition animations and timed-region check. |
| Player | `I(): void` | `reverseFacing` | Flips the sprite-facing bit and path direction, refreshes bounds, updates slope acceleration and pose when attached to a path; called by Player.V() and Actor.q(). |
| Player | `W(): void` | `handlePathControls` | Called by Player.q() in states 1/2; special path flag selects a movement animation/direction; other paths use Player.V(). |
| Player | `J(): boolean` | `resolveMovementStep` | Actor.w() and Actor.d(int,int) use its return to decide whether substep movement continues; adjusts path projection/segment, resolves ground/hazard contact, or transitions away from a missing path. |
| Player | `K(): boolean` | `resolveGroundContact` | Calls Actor.u() for tile collisions, checks bottom collision samples, snaps ground height or enters airborne state, and may select an edge pose. Called by Player.J() and Actor.d(int,int). |
| Player | `y(int): int` | `selectPathAnimation` | Maps the requested base animation to variants based on path segment endpoints, slope, flags, and facing; Actor.setAnim(int,int) calls it for path-bound player and also consumes its draw flags via Actor.G scratch array. |
| Player | `L(): boolean` | `tryAttachToPath` | Scans path and segment geometry, finds eligible contact, assigns path/segment index and projected position, selects movement state/speed; Actor.w() checks its success before ordinary movement substeps. |
| Player | `b(int, boolean): boolean` | `selectMoveAnimationBySpeed` | Selects movement animation by absolute speed thresholds; boolean argument permits switching to idle at low speed. Player.X() and V() call it. |
| Player | `X(): void` | `updateLandingAnimation` | Called when exiting airborne state onto tiles or paths, and when attaching to a supporting actor; chooses normalized ground animation using speed/input and previous animation. |
| Player | `D(int): void` | `applyMeteredSpeedBoost` | Enabled by ability bit 2; drains param 15 (HUD meter), raises speed or path-speed magnitude to requested target, raises cap if needed, emits effect/sound; Player.V() calls it on action input. |
| Player | `z(int): void` | `dropUntilGroundContact` | For grounded/path states, moves vertically, enters airborne state, advances until state changes or downward movement stops, restores animation; Actor.q() invokes it when handling an obstacle. Parameter currently unused; Actor.z(int) is a distinct private method. |
| Player | `M(): void` | `freezeControlUpdate` | Sets player param 10; Player.q() exits with original position on that flag. Game.X() dispatches this in a scripted player event. |
| Player | `N(): void` | `resumeControlUpdate` | Clears param 10 set by Player.M(); paired Game.X() event re-enables ordinary control update. |
| Player | `A(int): void` | `moveToTaskActorPosition` | Copies fixed coordinates from Game.X indexed task actor into Actor.player; called by Game.X() task-event branch. |
| Player | `a(Actor, int): void` | `onActorInteraction` | **Override coordination:** Actor.a(Actor,int). Player version handles interaction/damage from source actor, immunity/recovery and lethal case; Actor version dispatches mixed contact behavior. Shared neutral name agreed with Actor research. |
| Player | `z(): boolean` | unsure | **Override coordination:** Actor.z() checks a generic actor counter, while Player.z() checks param 18 and can enter death state (Player.a(Actor,int) and q() call it). A single hierarchy-wide name requires review; Player-only pending-death name would mislabel Actor. |
| Player | `Y(): boolean` | `checkLethalTileContact` | Tests bottom collision indicator bit 32; if set, calls Player.Z() and returns true. Used by Player.q() and J(). Bit is associated with collision code 2 in Actor.v(). |
| Player | `Z(): void` | `startDeathSequence` | Sets death animation/state 20, clears attached actor and plays sound. Player.q() waits for animation finish in state 20 before consuming a life/resetting or ending. |
| Player | `d(int, int, int): boolean` | `scatterRingsOrUseProtection` | For ordinary hit, consumes a protection flag if available, otherwise rejects zero collectible count or spawns collectible actors and clears count. Explicit positive amount supports separate collectible spawning from Actor.ah(). |
| Player | `r(): void` | `drawActor` | **Override coordination:** Actor.r(). Chooses palette, skips hidden/blinking frames, delegates to Actor.r(), renders an additional speed-action effect. Game.G() draws actors via virtual r(). Shared candidate agreed with Actor research. |
| Player | `a(Actor, int, int): void` | `handleActorContactMode` | Called by Actor.t() for support contact; Player.V() also invokes approach mode. One branch attaches on top of a supporting actor and resets velocity; another stores actor and initiates approach animation. |
| Player | `j(int, int): void` | `blockInputKeys` | Sets Player.ad and Player.ae=-1, makes Game.onFrame() mask out keys indefinitely; second argument is unused in this snapshot. Actor.ad() calls while the player is attached to an actor. |
| Player | `O(): void` | `clearInputBlock` | Clears both key mask and duration; called from Actor.ad(), Game.Q() and Game.t(int). |
| Player | `aa(): void` | `updateTimedRegionCountdown` | Decrements param 20 using GameLib.frameDeltaMs when not suppressed by Game.Y, enters death sequence below zero. Player.q()/V() call inside the region found by Game.d(Actor); Game.G() draws timer meter. Exact region type not assumed. |
| Player | `ab(): int` | `launchAimedActor` | Uses Player.a(boolean,boolean) to find aim target, refuses if too close, otherwise initializes Actor.z trajectory and active state from the aim angle/charge; Player.V() calls on action release and uses returned angle or -1 sentinel. |
| Player | `a(boolean, boolean): Actor` | `findNearestDirectionalTarget` | Scans active actors with a required flag, filters by relative horizontal direction and vertical position, limits range and returns nearest candidate; writes distance to scratch Actor.G. Called from Player.ab(), V(), q(), T() and d(boolean). |
| Player | `d(boolean): void` | `updateComboAnimation` | Resets action-press tracking when requested; otherwise advances a chained attack animation by input and frame timing, sets combat params, then restores previous state on completion. Actor.d(boolean) is a private, unrelated collision method. |

## Constants

2 declarations: 2 proposed, 0 unsure.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Constants | `a: int[]` | `soundOptionLabelYPositions` | `Game.H()` uses element 0 as the Y coordinate for the sound-setting label; the settings state in `Game.x(int)` toggles `Game.bs` when the first option is selected. Only one element is currently read; the array is not a sound ID table (`Game.java:856–952,2481–2491`). |
| Constants | `b: int[]` | `settingsOptionYPositions` | `Game.H()` loops over both menu choices and indexes this array to position each centered string vertically; `Game.bG` selects the highlighted row (`Game.java:2492–2526`). |

## Follow-up queue — 39766fa27dc59dd68a19efd661c3f4d9d898bde5

The preceding queue remains a historical snapshot of the initial research.
This section uses the newer, hand-maintained source and its corresponding
generated mapping at `39766fa27dc59dd68a19efd661c3f4d9d898bde5`. Most initial
proposals have already been applied; they are not repeated here. The following
rows identify declarations that **still exist** with short names, using their
current signatures and current callers. They supersede only the earlier
`unsure` rows for the same declarations. No source or mapping changes are
included in this research.

Several formerly uncertain dispatch methods can be described by their
observed function without assuming the object's visual identity. The
checkpoint and progress-record fields whose use is limited to storage
receive **storage-descriptor placeholders**, not inferred gameplay or
settings meanings; retain the distinction if these names are adopted.
The source lines below refer to this newer revision. The prior coverage
figures describe the prior snapshot and are not recalculated by this addendum.

### Remaining short names

32 declarations: 30 proposals (including storage-descriptor placeholders),
2 still unsure.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Actor | `ab: int` | `actorStatusTriggerValue` | Actor.java:15,121,5744–5750; initialized/reset to 1, compared against zero by Actor.z(), which Actor.updateActorStateTrigger() calls to evaluate a referenced actor. No other write found; the value's intended meaning remains unknown. A descriptor for its observed use, not an asserted health count. |
| Actor | `ae: int[]` | `bossEffectData` | Actor.updateBossTrackPlayer/updateBossBeams (1757–1868) allocate and use seven horizontal coordinates and one shared vertical coordinate. Actor.updateBossGrabStates (2180–2223) reuses the array as position/position/frame-counter triples; Actor.drawActor (2402–2518), Actor.N() and spawnType58Actors() consume those values. Mixed units/layouts: not simply a position array. |
| Actor | `X: int` | `cameraSmoothingCountdown` | Actor.prepareBossState() (4478–4491) sets 0 or 10 at a boss transition; Game.updateFollowCamera() (4822–4841) post-decrements it in the condition for smoothed camera movement. Not necessarily decremented on every frame because preceding OR terms can short-circuit. |
| Actor | `H(): void` | `updateTouchHazard` | Actor.updateActor() (1277–1280) dispatches type 54; H() (4324–4343) initializes its animation, invokes the player interaction callback on contact, and removes it after a stage-dependent timeout. Appearance unspecified. |
| Actor | `I(): void` | `updateBreakableActor` | Type 65538 dispatch (1301–1304); I() (4345–4377) handles contact with attacking player or boss and transitions after the affected animation completes; Actor.onActorInteraction(Actor,int) (6706–6717) advances the hit animation and changes interaction flags. Specific object art remains unknown. |
| Actor | `J(): void` | `updateBossInteractionTrigger` | Type 62 dispatch (1306–1309); J() (4379–4442) reads boss states, reacts to player contact, changes boss motion/animation and coordinates the auxiliary actor. The role is established; the specific object identity is not. |
| Actor | `L(): void` | `prepareScrollingBossState` | Actor.updateScrollingBoss() (2060–2075) enters the selected state and calls L(). L() (4588–4659) initializes motion, animation, and auxiliary-actor state for that transition, including cleanup on an encounter-phase change. Distinct from prepareBossState() for the other boss. |
| Actor | `M(): void` | `updateScrollingBossEncounterStates` | Actor.updateScrollingBoss() (2149–2161) dispatches selected encounter states to M(); M() (4662–4910) updates their transitions, movement, player contact, spawned hazards, and auxiliary actor. A broader name than an assumed single attack type. |
| Actor | `N(): void` | `updateEncounterFallingHazard` | Type 58 dispatch (1222–1225); N() (4913–5004) waits for activation, moves down, checks tile or stored-target arrival, plays impact animation, and removes or completes grouped hazards. |
| Actor | `P(): void` | `updateEncounterHorizontalHazard` | Type 59 dispatch (1225–1228); P() (5023–5069) waits for boss state, moves horizontally in a selected direction, checks player contact and removes on timeout or leaving the active region. |
| Actor | `Q(): void` | `updateBossAuxiliaryActor` | Type 60 dispatch (1228–1231); Q() (5072–5160) follows boss position/state and handles coordinated encounter interactions. Actor.createBossAuxiliaryActor() creates this type and stores the instance in bossAuxiliaryActor (5163–5174). |
| Actor | `S(): boolean` | `isComboOrEnemyHitReaction` | S() (5187–5200) tests selected player combo animations or combo state, and the receiving type-65542 actor's reaction state. Actor.I() uses it for breakable contact, Actor.T() to suppress ordinary contact handling. Player.updateComboAnimation() confirms the animation family. Not a general player-state-only predicate. |
| Actor | `T(): void` | `updatePatrollingEnemy` | Type 65542 dispatch (1231–1234); T() (5246 onward) handles patrol-limit turns, approach/contact, attack and reaction animations, hits and defeat cleanup. Actor.onActorInteraction(Actor,int) (6577 onward) changes its hit capacity and reaction state. No enemy species/appearance inferred. |
| Actor | `V(): void` | `updateLeapingEnemy` | Type 65545 dispatch (1280–1283); V() (5557–5604) initiates movement when the player enters a region, updates the leap and descent animations, handles hit/defeat state and removes after completion. Actor.onActorInteraction(Actor,int) (6698–6705) sets its hit-reaction flag. |
| Actor | `z(): boolean` | unsure | **Override coordination:** Actor.updateActorStateTrigger() (5687–5695) treats missing actor or true virtual z() as satisfying one condition mode; Actor.z() (5744–5750) compares its otherwise unexplained ab field. Player.z() has a state-changing death path. Do not assign one narrow semantic to both. |
| Actor | `ad(): void` | `updateLiftingActor` | Type 45 dispatch (1265–1268); ad() (6115–6172) attaches player on overlap, blocks keys and carries both vertically outside boss encounters, then releases the player and rearms. |
| Actor | `d(Actor): void` | `attachPlayerLinkToActor` | d(Actor) (6175–6190) changes the player-link actor to an attached state, records a swinging actor if applicable, anchors its position and triggers the corresponding player animation/state. updatePlayerLinkActor(Actor) calls it for eligible contacts while extending and returning (6199–6256). |
| Actor | `ag(): boolean` | `isPlayerSpecialContactAnimation` | ag() (6784–6797) checks a particular set of player action-animation IDs. I(), T(), onActorInteraction(Actor,int) and spawnContactEffect(int) use it to distinguish special contact behavior/effects (4355,5252,6581–6593,6773). Not a claim that it covers every attack. |
| Actor | `ak(): void` | `updateFallingHazardEmitter` | Type 63 dispatch (1292–1295); ak() (6947–6972) spawns type 64 from the active region's upper edge after animation completion, updates the remaining count and removes when exhausted. Type 64's handler is already named updateFallingActor(). |
| Actor | `am(): void` | `updateMovingHazard` | Type 65 dispatch (1298–1301); am() (6989–7033) applies player-contact response, horizontal or arcing movement, collision/impact animation and cleanup. The exact projectile/object identity is not established. |
| Game | `ae: int` | `checkpointCameraSlot3Value` | Storage descriptor only: Game.saveCheckpointState() (5195–5203) copies it into savedCameraState[3]; restartLevelState(int) (5304–5313) restores the same slot. No other consumer found. |
| Game | `af: int` | `checkpointCameraSlot4Value` | Storage descriptor only: saved as savedCameraState[4] and restored by the paired checkpoint routines (5195–5203,5304–5313). No other consumer found. |
| Game | `ai: boolean` | `progressRecordFlagByte6` | Storage descriptor only: saveProgressRecord() (2218–2226) writes this boolean at byte offset 6; loadProgressRecord() (2260–2268) reads the same offset and resetProgress() (2290–2297) clears it. Behavioral meaning unconfirmed. |
| Game | `am: int` | `progressRecordValueByte4` | Storage descriptor only: save/loadProgressRecord use byte 4 (2223,2264; load sign-extends byte into int). runSoundPromptPhase(int) (645–655) sets it alongside an; no consumer establishing a setting/volume meaning found. |
| Game | `an: int` | `progressRecordValueByte3` | Storage descriptor only: save/loadProgressRecord use byte 3 (2222,2263; load sign-extends byte into int). runSoundPromptPhase(int) sets it alongside am; no independent consumer found. |
| Game | `aC: boolean` | `showLoadingBackground` | Game.runLoadingPhase(int) (780–781) sets this flag; its render phase (806–808) uses it together with loadingScreenDirty to gate drawMenuBackground(), except the resume path can draw independently. No clear path found. |
| Game | `aG: boolean` | `softKeyLabelModeFlag` | Game.setSoftKeyLabels(int,int,boolean) (1797–1800) stores third argument; Game.runFrame() (3358–3373) preserves/restores it with label IDs around dialog rendering. No other behavior reads it; avoid asserting a visual mode. |
| Game | `bu: boolean` | `progressRecordFlagByte0` | Storage descriptor only: saved and loaded as first boolean byte in progress record (2218,2260). No gameplay consumer found. |
| Game | `bv: boolean` | `progressRecordFlagByte1` | Storage descriptor only: saved and loaded as second boolean byte (2219,2261). No gameplay consumer found. |
| Game | `m(int): void` | `unusedBreakableHitHook` | Empty body (2699–2700); only call sites are the type-65538 branch of Actor.onActorInteraction(Actor,int) (6706–6715), following a camera shake. Names the observed call site and no-op status, not a guessed delay or vibration capability. |
| Player | `ak: int` | `syntheticDirectionInputFlags` | Player.updateActor() (983–992) tests bit 0 and synthesizes a directional key bit when its facing/input condition is met; otherwise clears bit 0. No setter found in this snapshot, so the origin of the flag remains unknown. |
| Player | `z(): boolean` | unsure | **Override coordination:** Player.z() (2685–2696) tests a pending-death param and starts the transition if set; Player.onActorInteraction(Actor,int) and state update invoke it. The inherited Actor.z() is a different check used by a trigger dispatcher; keep both undecided pending a common contract name. |

### Refinements to names already mapped

These optional refinements address a concrete limitation of the existing
descriptors; unlike the short-name queue they represent already named members.
They are not needed to improve the named-declaration count.

| Class | Current name + descriptor | Proposed name | Evidence |
| --- | --- | --- | --- |
| Actor | `spawnedType58Actors: Actor[]` | `bossSpawnedHazards` | Existing name wrongly implies a single runtime type: Actor.spawnType58Actors() (5007–5019) creates type 58, while Actor.M() (4779–4790) fills the same field with type 59. Game.cullDistantActors() (3902–3913) recognizes either owned hazard set. |
| Actor | `spawnType58Actors(): void` | `spawnBossFallingHazards` | Actor.updateBossGrabStates() (2211–2213) invokes the method; it creates type-58 falling hazards using entries in ae (5007–5021), paired with the proposed bossSpawnedHazards group. |
| Actor | `isCollisionCodeOne(int): boolean` | `isSolidCollisionCode` | Returns true only for code 1 (272–278), the code marked solid in Actor.sampleTileCollisions() and resolved for wall/ceiling/ground contact; Player.resolveMovementStep() (2024–2029) snaps to ground based on it. Not inclusive of other nonzero hazard codes. See [collision layout](formats/collision.md). |
| Actor | `isCollisionCodeZero(int): boolean` | `isEmptyCollisionCode` | Tests code 0 (280–286), which adds no collision indicator in Actor.sampleTileCollisions(); Player uses it when testing an empty tile adjacent to solid support (2103). See [collision layout](formats/collision.md). |
| Game | `scoreCounter300: int` | `scoredRewardPickupCount` | Actor.onActorInteraction(Actor,int) (6572–6575) increments after collectible reward handling for all variants except ordinary ring kind 1; Game's result calculation (1449–1451) assigns 300 points per count. Includes bonus pickups, not necessarily only non-ring objects. |
| Game | `scoreCounter200: int` | `scoredEnemyDefeatCount` | Actor.T() increments on specified enemy defeat-animation transitions (5340,5421); Actor.onActorInteraction(Actor,int) increments for type 65545's hit/defeat path (6703). Game's result calculation (1449–1451) assigns 200 points per count. |

**Mapping hygiene (not a new rename):** In this snapshot, MAPPING.md:591
and :773 both list the same original Game field `do: int` as `do_` and
`taskDialogWaitFrames` respectively. Game.java:219, 5544–5588 declares
and uses only `taskDialogWaitFrames`; `do_` was the earlier escaped name
and appears to be a stale mapping alias. Verify the original descriptor
and remove the stale alias in the mapping source through the maintainer's
normal review process; do not edit generated MAPPING.md by hand.

## Prioritized current review — 67326b504913ddab88496af112432c36759b6885

The earlier tables are preserved as historical research. This review uses the
hand-maintained source at `67326b504913ddab88496af112432c36759b6885`, after
members received Javadoc and constants. Line references below refer to **that
revision**. The list concerns original members only, not new reconstruction
helpers or `MATCHING AID (not original code)` methods. No rename is applied
here. `Agree` means the code supports the proposed descriptor, not that it
establishes Gameloft's original terminology; `Disagree` identifies a narrower
alternative or a misleading assumption; `Unsure` is not a recommendation to
apply the name without further evidence. Only the three proposals explicitly
supplied by the user are attributed to Claude. No other Claude proposal list
was supplied for this review.

### Priority 1 — fix misleading input names (review as a coordinated group)

The first three rows review the **user-supplied Claude examples**. The other
rows are complementary ChatGPT proposals derived from the same input path.

| Class | Current declaration | Proposed name | Review and evidence |
| --- | --- | --- | --- |
| Game | `keysHeld: int` | `keysNewlyPressed` | **Agree.** `runFrame()` computes `~keysPressed & rawKeyMask` before replacing `keysPressed` (Game.java:4033–4036); `hasNewKeyInput(boolean)` tests this mask (5906–5913), and `isKeyMaskActive(mask, false)` reads it (5920–5933). This is an edge mask against the previous effective snapshot, not held keys. Both masks can be suppressed/cleared (4053–4055, 5937–5941). |
| Game | `keysPressed: int` | `keysDown` | **Agree.** Copied from `rawKeyMask` at frame entry (Game.java:4033–4036); the true branch of `isKeyMaskActive` reads it (5920–5926). It is the currently effective down mask, not necessarily raw hardware state: the game masks disabled inputs (4053–4055) and `Player.updateActor()` can synthesize bits (Player.java:1476–1486). |
| Actor | `isPressingForward(boolean): boolean` | `isPressingAgainstFacing` | **Agree, with override caveat.** The unflipped actor tests `KEYS_LEFT`, the flipped actor tests `KEYS_RIGHT` (Actor.java:762–782). `currentlyDown` selects the down or edge mask. Player's override tests against the path's travel direction when following a path and always uses currently-down input in that branch, regardless of the boolean (Player.java:1859–1874). Rename base and override together; preserve that special case. |
| Player | `isPressingForward(boolean): boolean` | `isPressingAgainstFacing` | **Agree as coordinated override.** Same contract as the base except path travel direction and held-only path test (Player.java:1859–1874); the movement caller applies braking/turning after this result (1120–1140). Document facing-or-path direction, not exclusively facing. |
| Actor | `isPressingBackward(boolean): boolean` | `isPressingTowardFacing` | **Agree.** The companion method reverses the checks: left when flipped, right when unflipped (Actor.java:784–804). Rename with Player's override. |
| Player | `isPressingBackward(boolean): boolean` | `isPressingTowardFacing` | **Agree as coordinated override.** Returns true during forced input, otherwise follows path travel direction on held keys or delegates to Actor (Player.java:1876–1894). Caller accelerates in this case (1125–1128). Name describes effective input; a real key need not be pressed. |
| Player | `forceBackwardInputForFrames(int): void` | `forceTowardFacingInputForFrames` | **Agree.** Writes `P_FORCED_INPUT_FRAMES` (Player.java:1851–1857), decremented by the player update (1438–1439) and makes the toward-facing test true (1881–1885). Rename together with the direction predicates, without changing the forcing behavior. |

The facing-based names describe the ordinary actor implementation and the
existing movement terminology. If the maintainer prefers a direction-neutral
pair, `isPressingAgainstTravelDirection` / `isPressingAlongTravelDirection`
are less tied to visual facing, but can imply actual movement when the actor
is stationary. Use one consistent pair; do not assign different names to the
Actor and Player methods. The path override's held-only test and forced-input
shortcut are original behavior, not bugs to fix during a rename. Update the
existing field/method Javadoc and affected callers/comments along with the
names. `Game.rawKeyMask`, `Game.releasedBeforeFrameMask`, and
`Game.isKeyMaskActive(int, boolean)` already describe distinct roles; no rename
is proposed for them.

### Priority 2 — remaining short names with established roles

These are ChatGPT's previous follow-up proposals, rechecked against the current
source. The new `TYPE_*` names and method documentation corroborate the
following dispatch responsibilities. Some proposed names are refined to match
those established constant names rather than guess a specific object identity.

| Class | Current declaration | Proposed name | Review and evidence |
| --- | --- | --- | --- |
| Actor | `H(): void` | `updateTouchHazard` | **Agree.** Dispatch for `TYPE_TOUCH_HAZARD` (Actor.java:1676–1678); initializes animation, checks contact and conditionally times out (4905–4928). |
| Actor | `I(): void` | `updateBreakableActor` | **Agree.** Dispatch for `TYPE_BREAKABLE` (Actor.java:1700–1702); contact and attack/animation handling (4930–4966); related hit handler at 7497–7508. |
| Actor | `J(): void` | `updateEncounterSwitch` | **Agree, refine earlier `updateBossInteractionTrigger`.** `TYPE_ENCOUNTER_SWITCH` dispatch (Actor.java:1705–1707) and two variants coordinate boss end states/contact (4968–4974, 4975–5040). Align with the current type constant. |
| Actor | `L(): void` | `prepareScrollingBossState` | **Agree.** Called when the pending scrolling-boss state is selected (Actor.java:2478); initializes state-specific animation/motion and companion state (5194–5271). |
| Actor | `M(): void` | `updateScrollingBossEncounterStates` | **Agree.** State-specific dispatcher call at Actor.java:2565; updates scrolling-boss states including movement, interaction, spawned hazards, and final states (5273–5529). |
| Actor | `N(): void` | `updateEncounterFallingHazard` | **Agree.** `TYPE_BOSS_FALLING_HAZARD` dispatch (Actor.java:1621–1623); grouped/ungrouped activation, fall, and completion (5532–5631). |
| Actor | `P(): void` | `updateEncounterHorizontalHazard` | **Agree.** `TYPE_BOSS_MOVING_HAZARD` dispatch (Actor.java:1624–1626); waits for boss landing, moves sideways and removes on bounds/timeout (5653–5705). |
| Actor | `Q(): void` | `updateBossAuxiliaryActor` | **Agree.** `TYPE_BOSS_COMPANION` dispatch (Actor.java:1627–1629); follows and coordinates boss states (5707–5810). Consistent with `bossAuxiliaryActor` field. |
| Actor | `S(): boolean` | `isSpecialAttackOrEnemyComboHit` | **Agree, refine earlier `isComboOrEnemyHitReaction`.** A specific subset of player animations (226–228, 230–233), a player state/argument pair, or the receiver's `TYPE_ENEMY`/`ENEMY_STATE_COMBO_HIT` combination (Actor.java:5836–5854). It is not a general check for every player attack, nor a player-only predicate. |
| Actor | `T(): void` | `updatePatrollingEnemy` | **Agree.** `TYPE_ENEMY` dispatch (Actor.java:1630–1632), contact/hit behavior and patrol/charge/reaction state machine (5900–6210). |
| Actor | `V(): void` | `updateLeapingEnemy` | **Agree.** `TYPE_LEAPING_ENEMY` dispatch (Actor.java:1679–1681); contact/region checks, jump/descent and defeat handling (6230–6286, 7489–7496). |
| Actor | `ad(): void` | `updateLiftingActor` | **Agree.** `TYPE_LIFT` dispatch (Actor.java:1664–1666); attaches player, blocks input, carries and rearms (6863–6926). |
| Actor | `d(Actor): void` | `attachPlayerLinkToActor` | **Agree.** Sets tether attachment/anchor, special swing-chain state and corresponding player state (Actor.java:6928–6950). |
| Actor | `ag(): boolean` | `isPlayerSpecialContactAnimation` | **Agree.** Explicit action-animation subset (Actor.java:7579–7596), used in breakable and patrolling-enemy contact logic (4944, 5913–5917). Not all attacks. |
| Actor | `ak(): void` | `updateFallingHazardEmitter` | **Agree.** `TYPE_HAZARD_EMITTER` dispatch (Actor.java:1691–1693); on animation completion spawns `TYPE_FALLING_HAZARD` and updates remaining count (7766–7798). |
| Actor | `am(): void` | `updateProjectile` | **Agree, refine earlier `updateMovingHazard`.** Already dispatched as `TYPE_PROJECTILE` (Actor.java:1697–1699), with straight/arcing movement, contact, impact and cleanup (7818–7867). No visual identity inferred. |
| Actor | `ae: int[]` | `bossEffectData` | **Agree.** Stores seven X coordinates plus shared Y for one effect (Actor.java:2181–2188, 2206–2213); stores position/position/frame-counter triples in another boss phase (2600–2611). Draw consumes both layouts (2818–2823, 2907–2924). Mixed units; do not call it simply a position array. |
| Actor | `X: int` | `cameraSmoothingCountdown` | **Agree.** Set to 0 or 10 at boss transitions (Actor.java:5080, 5091); post-decremented when evaluated in the smoothed-camera condition (Game.java:5725–5741). Can become negative; short-circuiting means it is not necessarily decremented every frame. |
| Game | `aC: boolean` | `showLoadingBackground` | **Agree with caveat.** Set on loading entry, then gates the loading background draw together with `loadingScreenDirty`; resume can draw independently (Game.java:1388–1390, 1413–1417). No clear path found in this revision. |
| Game | `m(int): void` | `unusedBreakableHitHook` | **Agree.** Empty body (Game.java:3442–3444), both call sites follow camera shake when `TYPE_BREAKABLE` is hit (Actor.java:7497–7508). Name only the observed no-op hook, not an unverified vibration/debug feature. |
| Player | `ak: int` | `syntheticDirectionInputFlags` | **Agree with caveat.** Bit 0 enables conditional synthesis of the effective directional input, otherwise clears itself (Player.java:1476–1487). No setter identified; origin and other bits are unverified. |

### Priority 3 — useful refinements to other already named original members

| Class | Current declaration | Proposed name | Review and evidence |
| --- | --- | --- | --- |
| Entity | `soundFormat: int[]` | `soundMediaTypeIndex` | **Agree.** `setSoundData` stores the pack tag per slot (Entity.java:314–328), and `prepareChannel` passes its string-table lookup to `Manager.createPlayer` (386–403). It is a table index, not a codec enumeration. Actual codecs are unverified without the retail data. |
| Actor | `spawnedType58Actors: Actor[]` | `bossSpawnedHazards` | **Agree.** Shared by `TYPE_BOSS_FALLING_HAZARD` creation (Actor.java:5637–5650) and `TYPE_BOSS_MOVING_HAZARD` creation (5396–5409). `Game.cullDistantActors()` tests membership (Game.java:4741–4745). The current type-58-only name is misleading. |
| Actor | `spawnType58Actors(): void` | `spawnBossFallingHazards` | **Agree.** Creates and tracks three `TYPE_BOSS_FALLING_HAZARD` instances (Actor.java:5634–5651), paired with the shared-array refinement. |
| Actor | `isCollisionCodeOne(int): boolean` | `isSolidCollisionCode` | **Agree.** Tests precisely code 1 (Actor.java:559–566); collision sampling maps this code to `TILE_HIT_SOLID`, separately from code 2 (3871–3877, 3910–3913, 3954–3958). Code 2 marks a lethal player ground contact rather than a one-way solid platform (Player.java:3349–3355). |
| Actor | `isCollisionCodeZero(int): boolean` | `isEmptyCollisionCode` | **Agree.** Tests code 0 (Actor.java:568–575); collision sampling treats it as empty (3871–3884); Player tests empty ahead and solid behind (Player.java:2694). |
| Game | `scoreCounter300: int` | `scoredRewardPickupCount` | **Agree.** Increments for collected non-ordinary-ring reward kinds (Actor.java:7359–7362); result calculation multiplies it by 300 (Game.java:2071). It counts score-crediting reward events, not every ring or pickup. |
| Game | `scoreCounter200: int` | `scoredEnemyDefeatCount` | **Agree with caveat.** Increments on selected patrolling-enemy defeat transitions and the leaping-enemy hit/defeat branch (Actor.java:5998–6005, 6080–6086, 7489–7496). Result calculation multiplies the count by 200 (Game.java:2071). Treat this as scoring events, not proof of a count of distinct or completed kills. |

### Priority 4 — placeholders and unresolved semantics (defer if desired)

The following short fields still exist, but evidence is limited to the
observed use or storage location. They can be given neutral placeholders for
readability, without claiming what unused bits or old options meant.

| Class | Current declaration | Proposed name | Review and evidence |
| --- | --- | --- | --- |
| Actor | `ab: int` | `actorStatusTriggerValue` | **Unsure (placeholder only).** Initialized and reset to 1 (Actor.java:15, 394), tested against zero by `z()` (6440–6446), and indirectly by trigger condition (6378–6385). No other writer found; not a proven health or destroyed count. |
| Actor | `z(): boolean` | — | **Unsure.** `updateActorStateTrigger()` treats a missing actor or true `z()` as a condition (Actor.java:6378–6385); base method tests `ab <= 0` (6440–6446), while Player's override has a side effect. Do not apply a narrow pure-query name to both. |
| Player | `z(): boolean` | — | **Unsure.** Checks `P_KILLED`; sets death animation/state and detaches the player when true (Player.java:3332–3346). Needs a common contract name with Actor, not a separate override rename. |
| Game | `ae: int` | `checkpointCameraSlot3Value` | **Agree as storage descriptor only.** Saved/restored at slot 3 (Game.java:6136–6145, 6260–6269); no other consumer identified. |
| Game | `af: int` | `checkpointCameraSlot4Value` | **Agree as storage descriptor only.** Saved/restored at slot 4 (Game.java:6136–6145, 6260–6269); no other consumer identified. |
| Game | `ai: boolean` | `progressRecordFlagByte6` | **Agree as storage descriptor only.** Written/read at byte 6 (Game.java:2917–2924, 2960–2967), cleared on reset (2991–2997). |
| Game | `am: int` | `progressRecordValueByte4` | **Agree as storage descriptor only.** Saved/read at byte 4 (Game.java:2921, 2964); set alongside `an` in the sound prompt (1250–1260), but no behavior establishes a volume/setting meaning. |
| Game | `an: int` | `progressRecordValueByte3` | **Agree as storage descriptor only.** Saved/read at byte 3 (Game.java:2920, 2963); set alongside `am` (1250–1260), with no independent consumer found. |
| Game | `aG: boolean` | `preservedSoftKeyLabelFlag` | **Disagree with earlier `softKeyLabelModeFlag`.** Stores the otherwise unused third argument (Game.java:2451–2455), saved/restored with soft-key labels around dialog drawing (4143–4159). No consumer establishes any actual rendering mode. Proposed name states the preservation role only. |
| Game | `bu: boolean` | `progressRecordFlagByte0` | **Agree as storage descriptor only.** Written/read at byte 0 (Game.java:2917, 2960), no gameplay consumer identified. |
| Game | `bv: boolean` | `progressRecordFlagByte1` | **Agree as storage descriptor only.** Written/read at byte 1 (Game.java:2918, 2961), no gameplay consumer identified. |

The prior mapping hygiene issue is resolved in this pinned snapshot:
`MAPPING.md:772` has the original `do: int` mapped to `taskDialogWaitFrames`
with no remaining `do_` alias. No mapping change is proposed for that item.

Apply selected names only after maintainer review. Follow the **current**
[contribution process](../CONTRIBUTING.md): refactor all declarations/callers
and inherited overrides, update `mappings/names.txt`, regenerate
`mappings/proguard-keep.pro` and generated documentation, then check that the
same methods still match bytecode. Do not change expressions, state values,
input timing, or optimizer/matching aids to make a name seem more accurate.
The recommendations above are source-read-only; this review does not claim
that the renamed builds have been compiled, compared, or run.
