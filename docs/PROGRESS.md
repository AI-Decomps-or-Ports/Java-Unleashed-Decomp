# Match report

**425 of 451 methods match (94.24%).**

A method matches when its instructions and exception handlers are identical to the original game's,
ignoring only which local-variable slots hold each value and stores into local variables that are
never read.

| Class | Matched | Total |
| --- | --- | --- |
| `Entity` | 41 | 43 |
| `Sprite` | 43 | 44 |
| `Constants` | 1 | 1 |
| `GameLib` | 68 | 68 |
| `Actor` | 122 | 127 |
| `Game` | 96 | 112 |
| `Player` | 49 | 51 |
| `GloftSOUN` | 5 | 5 |

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 11: original ACONST_NULL, rebuild ALOAD | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `initFromParams([S)V` | MISMATCH | instruction 40: original ALOAD, rebuild ALOAD (operands differ) | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `updateActor()V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `drawActor()V` | MISMATCH | instruction 2: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `writeSegmentNormalVelocity(III)V` | MISMATCH | instruction 30: original IFEQ, rebuild IFEQ (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `onActorInteraction(LActor;I)V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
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
| `Player` | `handleGroundControls()V` | MISMATCH | instruction 52: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
