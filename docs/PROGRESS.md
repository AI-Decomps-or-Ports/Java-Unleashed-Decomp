# Match report

**384 of 451 methods match (85.14%).**

A method matches when its instructions and exception handlers are identical to the original game's,
ignoring only which local-variable slots hold each value and stores into local variables that are
never read.

| Class | Matched | Total |
| --- | --- | --- |
| `Entity` | 37 | 43 |
| `Sprite` | 35 | 44 |
| `Constants` | 1 | 1 |
| `GameLib` | 67 | 68 |
| `Actor` | 99 | 127 |
| `Game` | 96 | 112 |
| `Player` | 44 | 51 |
| `GloftSOUN` | 5 | 5 |

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `loadSound(Ljava/lang/String;I)V` | MISMATCH | instruction 0: original ALOAD, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (5 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `stopChannel(I)V` | MISMATCH | instruction 2: original POP, rebuild ICONST_M1 | The retail bytecode stores the constant 4 into a local that is never read, a leftover of ProGuard inlining a helper in its final pass (reproduced with a test helper and one optimization pass). Most likely Gameloft's source had a second call to that helper in never-run code that the optimizer deleted first; that code is not recreated. Behavior is identical. |
| `Entity` | `updateSound()V` | MISMATCH | instruction 1: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `setLayerScroll(III)V` | MISMATCH | instruction 9: original BIPUSH, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `load([BI)V` | MISMATCH | instruction 0: original ALOAD, rebuild ICONST_0 | The original's inliner stored a local while other values were still on the operand stack (20 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `getAFrameBounds([IIIIII)V` | MISMATCH | instruction 10: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (6 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `paintAFrame(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 27: original ICONST_0, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `paintModule(Ljavax/microedition/lcdui/Graphics;IIII)V` | MISMATCH | instruction 227: original IF_ICMPLE, rebuild IF_ICMPLE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (10 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 11: original ACONST_NULL, rebuild ALOAD | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `wrapText(Ljava/lang/String;I)Ljava/lang/String;` | MISMATCH | instruction 4: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (11 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `measureText(Ljava/lang/String;[C)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `drawString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;IIIZ)V` | MISMATCH | instruction 0: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (8 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `drawMultilineString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;III)V` | MISMATCH | instruction 0: original ALOAD, rebuild ALOAD (operands differ) | The original's inliner stored a local while other values were still on the operand stack (11 place(s)); javac never compiles Java source to that shape. |
| `GameLib` | `run()V` | MISMATCH | instruction 58: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `Actor` | `updateVisibility()V` | MISMATCH | instruction 11: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Actor` | `initFromParams([S)V` | MISMATCH | instruction 40: original ALOAD, rebuild ALOAD (operands differ) | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `updateActor()V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `drawActor()V` | MISMATCH | instruction 2: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `advanceAnimation(I)V` | MISMATCH | instruction 5: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Actor` | `moveWithCollisionChecks()V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `advanceAlongPath(II)I` | MISMATCH | instruction 15: original IFLE, rebuild IFLE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `writeSegmentNormalVelocity(III)V` | MISMATCH | instruction 30: original IFEQ, rebuild IFEQ (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `writePositionAlongSegment(IIIIIZ)V` | MISMATCH | instruction 80: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `getSegmentFlags(II)I` | MISMATCH | instruction 10: original ILOAD, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `getSegmentLengthFixed(II)I` | MISMATCH | instruction 3: original ILOAD, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `getPathTraversalDirection(II)Z` | MISMATCH | instruction 4: original ALOAD, rebuild GETFIELD | The original's inliner stored a local while other values were still on the operand stack (8 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `J()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `prepareBossState()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `L()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `M()V` | MISMATCH | instruction 22: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `Q()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `T()V` | MISMATCH | instruction 12: original ALOAD, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `updateCollectibleState()V` | MISMATCH | instruction 5: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Actor` | `V()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `updateRegionActorTrigger(Z)V` | MISMATCH | instruction 46: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `updateActorStateTrigger()V` | MISMATCH | instruction 58: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `updateParallaxPosition()V` | MISMATCH | instruction 12: original IF_ICMPLE, rebuild IF_ICMPLE (operands differ) | **unexplained** |
| `Actor` | `updateMovingPlatform()V` | MISMATCH | instruction 44: original IF_ICMPEQ, rebuild IF_ICMPEQ (operands differ) | **unexplained** |
| `Actor` | `updatePlayerLinkActor(LActor;)V` | MISMATCH | instruction 4: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `updateEncounterZone()V` | MISMATCH | instruction 42: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `onActorInteraction(LActor;I)V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `<clinit>()V` | MISMATCH | instruction 0: original BIPUSH, rebuild BIPUSH (operands differ) | **unexplained** |
| `Game` | `ensureLevelMusic()V` | MISMATCH | instruction 2: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Game` | `playGameSound(IIZ)V` | MISMATCH | instruction 2: original IF_ICMPNE, rebuild IF_ICMPEQ | **unexplained** |
| `Game` | `runStatePhase(I)V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | The original's inliner stored a local while other values were still on the operand stack (15 place(s)); javac never compiles Java source to that shape. |
| `Game` | `initializeMenuItems(I[II)V` | MISMATCH | instruction 18: original ILOAD, rebuild ICONST_5 | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `saveProgressRecord()V` | MISMATCH | instruction 9: original ALOAD, rebuild IINC | **unexplained** |
| `Game` | `drawLevelAndHud()V` | MISMATCH | instruction 10: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (17 place(s)); javac never compiles Java source to that shape. |
| `Game` | `runCreditsPhase(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFNE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Game` | `runRewardDisplayPhase(I)V` | MISMATCH | instruction 34: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Game` | `a()V` | MISMATCH | instruction 0: original ALOAD, rebuild GETSTATIC | **unexplained** |
| `Game` | `initializeSpriteSlots()V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `Game` | `loadLevelStep()V` | MISMATCH | instruction 29: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `parseLevelActorData([B)V` | MISMATCH | instruction 65: original PUTSTATIC, rebuild CHECKCAST | The original's inliner stored a local while other values were still on the operand stack (3 place(s)); javac never compiles Java source to that shape. |
| `Game` | `updateActorListsAndActors()V` | MISMATCH | instruction 38: original IFNE, rebuild IFNE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `updateFollowCamera(Z)V` | MISMATCH | instruction 2: original ICONST_0, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `restartLevelState(I)V` | MISMATCH | instruction 19: original GOTO, rebuild GOTO (operands differ) | **unexplained** |
| `Game` | `stepLevelTask()V` | MISMATCH | instruction 97: original IF_ICMPGE, rebuild IF_ICMPLT | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Player` | `updateActor()V` | MISMATCH | instruction 196: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Player` | `updateSpeedAnimation(I)Z` | MISMATCH | instruction 19: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Player` | `handleGroundControls()V` | MISMATCH | instruction 52: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Player` | `resolveGroundContact()Z` | MISMATCH | instruction 11: original IFNE, rebuild IFNE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Player` | `tryAttachToPath()Z` | MISMATCH | instruction 51: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Player` | `launchAimedActor()I` | MISMATCH | instruction 43: original ALOAD, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (3 place(s)); javac never compiles Java source to that shape. |
| `Player` | `findNearestDirectionalTarget(ZZ)LActor;` | MISMATCH | instruction 8: original ICONST_0, rebuild ALOAD | **unexplained** |
