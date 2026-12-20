# Match report

**319 of 451 methods match (70.73%).**

A method matches when its instructions and exception handlers are identical to the original game's,
ignoring only which local-variable slots hold each value and stores into local variables that are
never read.

| Class | Matched | Total |
| --- | --- | --- |
| `Entity` | 36 | 43 |
| `Sprite` | 28 | 44 |
| `Constants` | 1 | 1 |
| `GameLib` | 60 | 68 |
| `Actor` | 82 | 127 |
| `Game` | 69 | 112 |
| `Player` | 38 | 51 |
| `GloftSOUN` | 5 | 5 |

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `initSound(I)V` | MISMATCH | instruction 51: original DUP, rebuild PUTSTATIC | **unexplained** |
| `Entity` | `loadSound(Ljava/lang/String;I)V` | MISMATCH | instruction 0: original ALOAD, rebuild ICONST_1 | The original's inliner stored a local while other values were still on the operand stack (5 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `stopChannel(I)V` | MISMATCH | instruction 0: original ILOAD, rebuild ICONST_4 | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `updateSound()V` | MISMATCH | instruction 1: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Entity` | `setLayerScroll(III)V` | MISMATCH | instruction 9: original BIPUSH, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `load([BI)V` | MISMATCH | instruction 0: original ALOAD, rebuild ACONST_NULL | The original's inliner stored a local while other values were still on the operand stack (20 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `getFrameFirstModuleX(II)I` | MISMATCH | instruction 1: original ALOAD, rebuild GETFIELD | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `getFrame0ModuleY(II)I` | MISMATCH | instruction 1: original ALOAD, rebuild GETFIELD | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `getAFrameBounds([IIIIII)V` | MISMATCH | instruction 10: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (6 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `getFrameBounds([IIIII)V` | MISMATCH | instruction 12: original ILOAD, rebuild CHECKCAST | **unexplained** |
| `Sprite` | `getAFrameRect(III[II)V` | MISMATCH | instruction 23: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `paintAFrame(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 27: original ICONST_0, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `paintFrameAt(Ljavax/microedition/lcdui/Graphics;IIIIII)V` | MISMATCH | instruction 11: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (16 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `paintModule(Ljavax/microedition/lcdui/Graphics;IIII)V` | MISMATCH | instruction 227: original IF_ICMPLE, rebuild IF_ICMPLE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (10 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `decodeModule(I)[I` | MISMATCH | instruction 11: original ALOAD, rebuild GETFIELD | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 15: original IFNONNULL, rebuild IFNULL | The original's inliner stored a local while other values were still on the operand stack (4 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `wrapText(Ljava/lang/String;I)Ljava/lang/String;` | MISMATCH | instruction 4: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (11 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `measureText(Ljava/lang/String;[C)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `drawString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;IIIZ)V` | MISMATCH | instruction 0: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (8 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `drawMultilineString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;III)V` | MISMATCH | instruction 1: original ALOAD, rebuild INVOKEVIRTUAL | The original's inliner stored a local while other values were still on the operand stack (11 place(s)); javac never compiles Java source to that shape. |
| `Sprite` | `<clinit>()V` | MISMATCH | instruction 111: original ICONST_4, rebuild ICONST_5 | **unexplained** |
| `GameLib` | `run()V` | MISMATCH | instruction 58: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `GameLib` | `paint(Ljavax/microedition/lcdui/Graphics;)V` | MISMATCH | instruction 1: original ALOAD, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `GameLib` | `keyReleased(I)V` | MISMATCH | instruction 6: original IFLE, rebuild IFLE (operands differ) | **unexplained** |
| `GameLib` | `setKeyMapping(ZII)V` | MISMATCH | instruction 8: original DUP, rebuild ASTORE | **unexplained** |
| `GameLib` | `atan2(II)I` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `GameLib` | `readPackOffsets()V` | MISMATCH | instruction 50: original INVOKESTATIC, rebuild IOR | **unexplained** |
| `GameLib` | `readArray(Ljava/io/InputStream;)Ljava/lang/Object;` | MISMATCH | instruction 25: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `GameLib` | `readIntCounted(Ljava/io/InputStream;)I` | MISMATCH | instruction 17: original ALOAD, rebuild IOR | **unexplained** |
| `Actor` | `resetActor()V` | MISMATCH | instruction 70: original PUTFIELD, rebuild CHECKCAST | **unexplained** |
| `Actor` | `updateVisibility()V` | MISMATCH | instruction 11: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Actor` | `initFromParams([S)V` | MISMATCH | instruction 40: original ALOAD, rebuild ALOAD (operands differ) | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `q()V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `r()V` | MISMATCH | instruction 2: original IFNONNULL, rebuild IFNONNULL (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `q(I)V` | MISMATCH | instruction 5: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Actor` | `b(II)V` | MISMATCH | instruction 50: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `t()Z` | MISMATCH | instruction 26: original IFEQ, rebuild IFEQ (operands differ) | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `G()Z` | MISMATCH | instruction 22: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `v()V` | MISMATCH | instruction 6: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Actor` | `w()V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `d(II)I` | MISMATCH | instruction 15: original IFLE, rebuild IFLE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `c(III)V` | MISMATCH | instruction 30: original IFEQ, rebuild IFEQ (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `a(IIIIIZ)V` | MISMATCH | instruction 80: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `f(II)I` | MISMATCH | instruction 10: original ILOAD, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `i(II)I` | MISMATCH | instruction 3: original ILOAD, rebuild ASTORE | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `g(II)V` | MISMATCH | instruction 1: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `b(IIIIII)Z` | MISMATCH | instruction 8: original IFEQ, rebuild IFEQ (operands differ) | The original's inliner stored a local while other values were still on the operand stack (7 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `b(IIII)Z` | MISMATCH | instruction 2: original BIPUSH, rebuild IADD | **unexplained** |
| `Actor` | `a(IIIZ)I` | MISMATCH | instruction 50: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `h(II)Z` | MISMATCH | instruction 3: original ALOAD, rebuild ICONST_0 | The original's inliner stored a local while other values were still on the operand stack (8 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `J()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `K()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `L()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `M()V` | MISMATCH | instruction 22: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Actor` | `N()V` | MISMATCH | instruction 61: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `P()V` | MISMATCH | instruction 48: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `Q()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `T()V` | MISMATCH | instruction 12: original ALOAD, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `U()V` | MISMATCH | instruction 5: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Actor` | `V()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `e(Z)V` | MISMATCH | instruction 46: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `W()V` | MISMATCH | instruction 58: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `X()V` | MISMATCH | instruction 5: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Actor` | `Z()V` | MISMATCH | instruction 12: original IF_ICMPLE, rebuild IF_ICMPLE (operands differ) | **unexplained** |
| `Actor` | `ab()V` | MISMATCH | instruction 24: original DUP2, rebuild ALOAD | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `ac()V` | MISMATCH | instruction 44: original IF_ICMPEQ, rebuild IF_ICMPEQ (operands differ) | **unexplained** |
| `Actor` | `d(LActor;)V` | MISMATCH | instruction 36: original GETSTATIC, rebuild DUP | **unexplained** |
| `Actor` | `e(LActor;)V` | MISMATCH | instruction 4: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `ae()V` | MISMATCH | instruction 42: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `af()V` | MISMATCH | instruction 29: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | The original's inliner stored a local while other values were still on the operand stack (5 place(s)); javac never compiles Java source to that shape. |
| `Actor` | `a(LActor;I)V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `aj()V` | MISMATCH | instruction 49: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `am()V` | MISMATCH | instruction 14: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `<clinit>()V` | MISMATCH | instruction 0: original BIPUSH, rebuild BIPUSH (operands differ) | **unexplained** |
| `Game` | `o()V` | MISMATCH | instruction 2: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Game` | `v()V` | MISMATCH | instruction 61: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `a(IIZ)V` | MISMATCH | instruction 2: original IF_ICMPNE, rebuild IF_ICMPEQ | **unexplained** |
| `Game` | `x(I)V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | The original's inliner stored a local while other values were still on the operand stack (15 place(s)); javac never compiles Java source to that shape. |
| `Game` | `a(Ljavax/microedition/lcdui/Graphics;)V` | MISMATCH | instruction 1: original IFLE, rebuild IFGT | **unexplained** |
| `Game` | `a(I[II)V` | MISMATCH | instruction 18: original ILOAD, rebuild ICONST_5 | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `a(Ljavax/microedition/lcdui/Graphics;I)V` | MISMATCH | instruction 82: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `A()V` | MISMATCH | instruction 2: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Game` | `B()V` | MISMATCH | instruction 2: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Game` | `b(III)V` | MISMATCH | instruction 28: original SIPUSH, rebuild ASTORE | **unexplained** |
| `Game` | `C()V` | MISMATCH | instruction 9: original ALOAD, rebuild IINC | **unexplained** |
| `Game` | `D()V` | MISMATCH | instruction 20: original ALOAD, rebuild IINC | **unexplained** |
| `Game` | `G()V` | MISMATCH | instruction 10: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (17 place(s)); javac never compiles Java source to that shape. |
| `Game` | `H()V` | MISMATCH | instruction 20: original GETSTATIC, rebuild ASTORE | **unexplained** |
| `Game` | `d(Ljava/lang/String;)[Ljava/lang/String;` | MISMATCH | instruction 16: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `A(I)V` | MISMATCH | instruction 3: original INVOKESTATIC, rebuild POP | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Game` | `I()V` | MISMATCH | instruction 102: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `J()V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Game` | `B(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFNE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Game` | `C(I)V` | MISMATCH | instruction 36: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `F(I)V` | MISMATCH | instruction 34: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Game` | `<init>(Ljava/lang/Object;Ljava/lang/Object;)V` | MISMATCH | instruction 76: original BIPUSH, rebuild DUP | **unexplained** |
| `Game` | `a()V` | MISMATCH | instruction 0: original ALOAD, rebuild GETSTATIC | **unexplained** |
| `Game` | `K()V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `Game` | `Q()V` | MISMATCH | instruction 29: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `b(LActor;)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Game` | `f(LActor;)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Game` | `R()V` | MISMATCH | instruction 6: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Game` | `a([B)V` | MISMATCH | instruction 65: original PUTSTATIC, rebuild CHECKCAST | The original's inliner stored a local while other values were still on the operand stack (3 place(s)); javac never compiles Java source to that shape. |
| `Game` | `a(I[S)LActor;` | MISMATCH | instruction 2: original DUP2, rebuild ALOAD | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `e(II)I` | MISMATCH | instruction 1: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Game` | `g(LActor;)V` | MISMATCH | instruction 11: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `S()V` | MISMATCH | instruction 40: original IFLE, rebuild IFLE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `c(Z)V` | MISMATCH | instruction 109: original SIPUSH, rebuild ICONST_1 | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `T()V` | MISMATCH | instruction 47: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `U()V` | MISMATCH | instruction 55: original DUP, rebuild ASTORE | **unexplained** |
| `Game` | `V()V` | MISMATCH | instruction 15: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `Game` | `t(I)V` | MISMATCH | instruction 19: original GOTO, rebuild GOTO (operands differ) | **unexplained** |
| `Game` | `u(I)Z` | MISMATCH | instruction 49: original GETSTATIC, rebuild IADD | **unexplained** |
| `Game` | `X()V` | MISMATCH | instruction 97: original IF_ICMPGE, rebuild IF_ICMPLT | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Game` | `g(II)V` | MISMATCH | instruction 142: original SIPUSH, rebuild ASTORE | **unexplained** |
| `Game` | `f(II)V` | MISMATCH | instruction 71: original IF_ICMPNE, rebuild IF_ICMPEQ | **unexplained** |
| `Game` | `<clinit>()V` | MISMATCH | instruction 152: original BIPUSH, rebuild BIPUSH (operands differ) | **unexplained** |
| `Player` | `q()V` | MISMATCH | instruction 196: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Player` | `i(II)V` | MISMATCH | instruction 21: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Player` | `B(I)Z` | MISMATCH | instruction 19: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Player` | `H()V` | MISMATCH | instruction 24: original ALOAD, rebuild GETFIELD | The original's inliner stored a local while other values were still on the operand stack (10 place(s)); javac never compiles Java source to that shape. |
| `Player` | `V()V` | MISMATCH | instruction 52: original ALOAD, rebuild ILOAD | The original's inliner stored a local while other values were still on the operand stack (2 place(s)); javac never compiles Java source to that shape. |
| `Player` | `K()Z` | MISMATCH | instruction 11: original IFNE, rebuild IFNE (operands differ) | The original's inliner stored a local while other values were still on the operand stack (1 place(s)); javac never compiles Java source to that shape. |
| `Player` | `y(I)I` | MISMATCH | instruction 7: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Player` | `L()Z` | MISMATCH | instruction 51: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | The original's optimizer turned 'if (...) break;' / 'continue;' (a conditional jump over a goto) into one inverted jump; javac always emits both, and no source form avoids it here. |
| `Player` | `X()V` | MISMATCH | instruction 48: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Player` | `D(I)V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | **unexplained** |
| `Player` | `a(LActor;I)V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `ab()I` | MISMATCH | instruction 43: original ALOAD, rebuild GETSTATIC | The original's inliner stored a local while other values were still on the operand stack (3 place(s)); javac never compiles Java source to that shape. |
| `Player` | `a(ZZ)LActor;` | MISMATCH | instruction 49: original IF_ICMPGE, rebuild IF_ICMPLT | **unexplained** |
