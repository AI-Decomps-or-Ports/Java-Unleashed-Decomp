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

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | Everything matches except one spot: blitLayerBuffer(..., y + 0), where the retail bytecode keeps 'ILOAD y; ICONST_0; IADD'. Our ProGuard 4.2 replay folds the '+ 0' away in every source form tried (literal, local, static field, getter). Behavior is identical. |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | The retail bytecode decrements a loop counter as 'ILOAD; DUP; ICONST_1; ISUB; ISTORE' (no IINC). javac always uses IINC for an int local, and our ProGuard turns 'x = x - 1' back into IINC; no setting tried (javac 8, ProGuard 4.0 to 4.4, 1 or 3 passes) produces it. The rest of the method is fixable. Behavior is identical. |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 11: original ACONST_NULL, rebuild ALOAD | The retail bytecode decrements counters as 'ILOAD; DUP; ICONST_1; ISUB; ISTORE' (no IINC), which no compiler or ProGuard setting tried produces (javac 8, ProGuard 4.0 to 4.4); a dead 'int color = 0' store also remains. Behavior is identical. |
| `Game` | `runStatePhase(I)V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | One spot differs, in state 24 (the stage intro's draw phase): the retail bytecode has 'GETSTATIC; INVOKESTATIC; BIPUSH 56; ISUB; POP2', left behind when Gameloft's optimizer inlined a helper and dropped its two unused int arguments with one POP2. Our ProGuard 4.2 replay either deletes that argument code or keeps it as separate POPs/ISTOREs; javac never compiles source to that shape. Every other instruction and jump target matches. Behavior is identical. |
