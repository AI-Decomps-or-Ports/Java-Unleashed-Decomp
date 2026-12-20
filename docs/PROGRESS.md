# Match report

**447 of 451 methods match (99.11%).**

A method matches when its instructions and exception handlers are identical to the original game's,
ignoring only which local-variable slots hold each value and stores into local variables that are
never read.

| Class | Matched | Total |
| --- | --- | --- |
| `Entity` | 41 | 43 |
| `Sprite` | 43 | 44 |
| `Constants` | 1 | 1 |
| `GameLib` | 68 | 68 |
| `Actor` | 127 | 127 |
| `Game` | 111 | 112 |
| `Player` | 51 | 51 |
| `GloftSOUN` | 5 | 5 |

## Matched only after an optimizer replay

These differ when compiled by plain javac, but match after one of the ProGuard replays that
reproduce Gameloft's optimizer.

| Class | Method | Build |
| --- | --- | --- |
| `Entity` | `loadSound(Ljava/lang/String;I)V` | 1-pass ProGuard replay |
| `Entity` | `stopChannel(I)V` | 1-pass ProGuard replay |
| `Entity` | `updateSound()V` | 1-pass ProGuard replay |
| `Entity` | `setLayerScroll(III)V` | 1-pass ProGuard replay |
| `Sprite` | `load([BI)V` | 1-pass ProGuard replay |
| `Sprite` | `getFrameFirstModuleX(II)I` | 3-pass ProGuard replay |
| `Sprite` | `getFrame0ModuleY(II)I` | 3-pass ProGuard replay |
| `Sprite` | `getAFrameBounds([IIIIII)V` | 1-pass ProGuard replay |
| `Sprite` | `getFrameBounds([IIIII)V` | 3-pass ProGuard replay |
| `Sprite` | `getAFrameRect(III[II)V` | 3-pass ProGuard replay |
| `Sprite` | `paintAFrame(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | 1-pass ProGuard replay |
| `Sprite` | `paintFrameAt(Ljavax/microedition/lcdui/Graphics;IIIIII)V` | 3-pass ProGuard replay |
| `Sprite` | `paintModule(Ljavax/microedition/lcdui/Graphics;IIII)V` | 1-pass ProGuard replay |
| `Sprite` | `decodeModule(I)[I` | 3-pass ProGuard replay |
| `Sprite` | `wrapText(Ljava/lang/String;I)Ljava/lang/String;` | 1-pass ProGuard replay |
| `Sprite` | `measureText(Ljava/lang/String;[C)V` | 1-pass ProGuard replay |
| `Sprite` | `drawString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;IIIZ)V` | 1-pass ProGuard replay |
| `Sprite` | `drawMultilineString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;III)V` | 1-pass ProGuard replay |
| `Sprite` | `<clinit>()V` | 3-pass ProGuard replay |
| `GameLib` | `run()V` | 1-pass ProGuard replay |
| `GameLib` | `paint(Ljavax/microedition/lcdui/Graphics;)V` | 3-pass ProGuard replay |
| `GameLib` | `keyReleased(I)V` | 3-pass ProGuard replay |
| `GameLib` | `atan2(II)I` | 3-pass ProGuard replay |
| `GameLib` | `readArray(Ljava/io/InputStream;)Ljava/lang/Object;` | 3-pass ProGuard replay |
| `Actor` | `resetActor()V` | 3-pass ProGuard replay |
| `Actor` | `initFromParams([S)V` | 1-pass ProGuard replay |
| `Actor` | `updateActor()V` | 1-pass ProGuard replay |
| `Actor` | `drawActor()V` | 3-pass ProGuard replay |
| `Actor` | `handleActorCollisions()Z` | 3-pass ProGuard replay |
| `Actor` | `tryAttachToPath()Z` | 3-pass ProGuard replay |
| `Actor` | `moveWithCollisionChecks()V` | 3-pass ProGuard replay |
| `Actor` | `advanceAlongPath(II)I` | 3-pass ProGuard replay |
| `Actor` | `writeSegmentNormalVelocity(III)V` | 3-pass ProGuard replay |
| `Actor` | `getSegmentFlags(II)I` | 1-pass ProGuard replay |
| `Actor` | `getSegmentLengthFixed(II)I` | 1-pass ProGuard replay |
| `Actor` | `findMovementSegmentIntersection(IIIIII)Z` | 3-pass ProGuard replay |
| `Actor` | `getPathTraversalDirection(II)Z` | 1-pass ProGuard replay |
| `Actor` | `updateScrollingBossEncounterStates()V` | 1-pass ProGuard replay |
| `Actor` | `updatePatrollingEnemy()V` | 1-pass ProGuard replay |
| `Actor` | `updateParallaxPosition()V` | 1-pass ProGuard replay |
| `Actor` | `updateSwingingActor()V` | 3-pass ProGuard replay |
| `Actor` | `updateRegionHazard()V` | 3-pass ProGuard replay |
| `Actor` | `onActorInteraction(LActor;I)V` | 3-pass ProGuard replay |
| `Actor` | `<clinit>()V` | 3-pass ProGuard replay |
| `Game` | `ensureLevelMusic()V` | 1-pass ProGuard replay |
| `Game` | `initializeSoundEngine()V` | 3-pass ProGuard replay |
| `Game` | `playGameSound(IIZ)V` | 1-pass ProGuard replay |
| `Game` | `initializeMenuItems(I[II)V` | 1-pass ProGuard replay |
| `Game` | `drawStageGroupTab(III)V` | 3-pass ProGuard replay |
| `Game` | `saveProgressRecord()V` | 1-pass ProGuard replay |
| `Game` | `loadProgressRecord()V` | 3-pass ProGuard replay |
| `Game` | `drawLevelAndHud()V` | 1-pass ProGuard replay |
| `Game` | `drawSettingsMenu()V` | 3-pass ProGuard replay |
| `Game` | `runCreditsPhase(I)V` | 1-pass ProGuard replay |
| `Game` | `advanceStageRoute()V` | 3-pass ProGuard replay |
| `Game` | `runTimeTrialSelectionPhase(I)V` | 3-pass ProGuard replay |
| `Game` | `runRewardDisplayPhase(I)V` | 1-pass ProGuard replay |
| `Game` | `<init>(Ljava/lang/Object;Ljava/lang/Object;)V` | 3-pass ProGuard replay |
| `Game` | `onFrame()V` | 1-pass ProGuard replay |
| `Game` | `loadLevelStep()V` | 1-pass ProGuard replay |
| `Game` | `cullDistantActors()V` | 3-pass ProGuard replay |
| `Game` | `parseLevelActorData([B)V` | 3-pass ProGuard replay |
| `Game` | `instantiateLevelActor(I[S)LActor;` | 3-pass ProGuard replay |
| `Game` | `getCollisionTileCode(II)I` | 3-pass ProGuard replay |
| `Game` | `insertActorInDrawOrder(LActor;)V` | 3-pass ProGuard replay |
| `Game` | `updateActorListsAndActors()V` | 1-pass ProGuard replay |
| `Game` | `updateFollowCamera(Z)V` | 1-pass ProGuard replay |
| `Game` | `buildPathSegments()V` | 3-pass ProGuard replay |
| `Game` | `clearActorTables()V` | 3-pass ProGuard replay |
| `Game` | `restartLevelState(I)V` | 1-pass ProGuard replay |
| `Game` | `stepLevelTask()V` | 1-pass ProGuard replay |
| `Game` | `queueTimedId(II)V` | 3-pass ProGuard replay |
| `Game` | `<clinit>()V` | 3-pass ProGuard replay |
| `Player` | `updateActor()V` | 1-pass ProGuard replay |
| `Player` | `setPlayerState(II)V` | 3-pass ProGuard replay |
| `Player` | `updateSpeedAnimation(I)Z` | 3-pass ProGuard replay |
| `Player` | `updatePathSlopeAcceleration()V` | 3-pass ProGuard replay |
| `Player` | `handleGroundControls()V` | 3-pass ProGuard replay |
| `Player` | `resolveGroundContact()Z` | 1-pass ProGuard replay |
| `Player` | `tryAttachToPath()Z` | 1-pass ProGuard replay |
| `Player` | `launchAimedActor()I` | 1-pass ProGuard replay |
| `Player` | `findNearestDirectionalTarget(ZZ)LActor;` | 3-pass ProGuard replay |

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | Everything matches except one spot: blitLayerBuffer(..., y + 0), where the retail bytecode keeps 'ILOAD y; ICONST_0; IADD'. Our ProGuard 4.2 replay folds the '+ 0' away in every source form tried (literal, local, static field, getter). On inspection, behavior is identical (not proven by a tool). |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | The retail bytecode decrements a loop counter as 'ILOAD; DUP; ICONST_1; ISUB; ISTORE' (no IINC). javac always uses IINC for an int local, and our ProGuard turns 'x = x - 1' back into IINC; no setting tried (javac 8, ProGuard 4.0 to 4.4, 1 or 3 passes) produces it. The rest of the method is fixable. On inspection, behavior is identical (not proven by a tool). |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 11: original ACONST_NULL, rebuild ALOAD | The retail bytecode decrements counters as 'ILOAD; DUP; ICONST_1; ISUB; ISTORE' (no IINC), which no compiler or ProGuard setting tried produces (javac 8, ProGuard 4.0 to 4.4); a dead 'int color = 0' store also remains. On inspection, behavior is identical (not proven by a tool). |
| `Game` | `runStatePhase(I)V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | One spot differs, in state 24 (the stage intro's draw phase): the retail bytecode has 'GETSTATIC; INVOKESTATIC; BIPUSH 56; ISUB; POP2', left behind when Gameloft's optimizer inlined a helper and dropped its two unused int arguments with one POP2. Our ProGuard 4.2 replay either deletes that argument code or keeps it as separate POPs/ISTOREs; javac never compiles source to that shape. Every other instruction and jump target matches. On inspection, behavior is identical (not proven by a tool). |
