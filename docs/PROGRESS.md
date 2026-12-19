# Match report

**177 of 451 methods match (39.25%).**

A method matches when its instructions and exception handlers are identical to the original game's,
ignoring only which local-variable slots hold each value.

| Class | Matched | Total |
| --- | --- | --- |
| `Entity` | 19 | 43 |
| `Sprite` | 21 | 44 |
| `Constants` | 1 | 1 |
| `GameLib` | 40 | 68 |
| `Actor` | 37 | 127 |
| `Game` | 36 | 112 |
| `Player` | 18 | 51 |
| `GloftSOUN` | 5 | 5 |

## Not matched

| Class | Method | Status | Detail | Reason |
| --- | --- | --- | --- | --- |
| `Entity` | `getAFrameCount()I` | MISMATCH | instruction 8: original IRETURN, rebuild GOTO | **unexplained** |
| `Entity` | `getAFrameDurationMs()I` | MISMATCH | instruction 12: original IRETURN, rebuild GOTO | **unexplained** |
| `Entity` | `paint()V` | MISMATCH | instruction 2: original IFGE, rebuild IFLT | **unexplained** |
| `Entity` | `queueSoundCommand(IIIIII)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `initSound(I)V` | MISMATCH | instruction 0: original GETSTATIC, rebuild ICONST_2 | **unexplained** |
| `Entity` | `loadSound(Ljava/lang/String;I)V` | MISMATCH | instruction 0: original ALOAD, rebuild ICONST_1 | **unexplained** |
| `Entity` | `unloadSound(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `playSound(IIIII)V` | MISMATCH | instruction 1: original IFGE, rebuild IFLT | **unexplained** |
| `Entity` | `stopChannel(I)V` | MISMATCH | instruction 0: original ILOAD, rebuild ICONST_4 | **unexplained** |
| `Entity` | `prepareChannel(I)V` | MISMATCH | instruction 12: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Entity` | `setSoundVolume(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `updateSound()V` | MISMATCH | instruction 1: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Entity` | `isChannelPlaying(I)Z` | MISMATCH | instruction 9: original IRETURN, rebuild GOTO | **unexplained** |
| `Entity` | `releasePlayer(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `stopAllSounds()V` | MISMATCH | instruction 3: original GETSTATIC, rebuild ICONST_2 | **unexplained** |
| `Entity` | `hasLayerFlag(II)Z` | MISMATCH | instruction 9: original IRETURN, rebuild GOTO | **unexplained** |
| `Entity` | `setLayerFlag(IIZ)V` | MISMATCH | instruction 1: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Entity` | `loadLayer(I[B[B[BLSprite;IIII)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `resetLayer(IZ)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `drawLayer(Ljavax/microedition/lcdui/Graphics;III)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Entity` | `drawLayerTiles(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 100: original IFEQ, rebuild IFNE | **unexplained** |
| `Entity` | `setLayerScroll(III)V` | MISMATCH | instruction 11: original ILOAD, rebuild BIPUSH | **unexplained** |
| `Entity` | `getScrollY(I)I` | MISMATCH | instruction 19: original IRETURN, rebuild GOTO | **unexplained** |
| `Entity` | `<clinit>()V` | MISMATCH | instruction 2: original ICONST_2, rebuild ICONST_0 | **unexplained** |
| `Sprite` | `load([BI)V` | MISMATCH | instruction 0: original ALOAD, rebuild ACONST_NULL | **unexplained** |
| `Sprite` | `getFrameFirstModuleX(II)I` | MISMATCH | instruction 1: original ALOAD, rebuild GETFIELD | **unexplained** |
| `Sprite` | `getFrame0ModuleY(II)I` | MISMATCH | instruction 1: original ALOAD, rebuild GETFIELD | **unexplained** |
| `Sprite` | `getAFrameFrame(II)I` | MISMATCH | instruction 13: original DUP, rebuild ALOAD | **unexplained** |
| `Sprite` | `getAFrameBounds([IIIIII)V` | MISMATCH | instruction 10: original ALOAD, rebuild ICONST_0 | **unexplained** |
| `Sprite` | `getFrameBounds([IIIII)V` | MISMATCH | instruction 12: original ILOAD, rebuild CHECKCAST | **unexplained** |
| `Sprite` | `getFrameCount()I` | MISMATCH | instruction 4: original IRETURN, rebuild GOTO | **unexplained** |
| `Sprite` | `getFrameRectCount(I)I` | MISMATCH | instruction 14: original IRETURN, rebuild GOTO | **unexplained** |
| `Sprite` | `getAFrameRect(III[II)V` | MISMATCH | instruction 13: original DUP, rebuild ALOAD | **unexplained** |
| `Sprite` | `paintAFrame(Ljavax/microedition/lcdui/Graphics;IIIIIII)V` | MISMATCH | instruction 13: original DUP, rebuild ALOAD | **unexplained** |
| `Sprite` | `paintFrameAt(Ljavax/microedition/lcdui/Graphics;IIIIII)V` | MISMATCH | instruction 11: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Sprite` | `buildImageCache(IIII)V` | MISMATCH | instruction 10: original IFNE, rebuild IFEQ | **unexplained** |
| `Sprite` | `findModuleShape(I)I` | MISMATCH | instruction 2: original IFNULL, rebuild IFNULL (operands differ) | **unexplained** |
| `Sprite` | `paintModule(Ljavax/microedition/lcdui/Graphics;IIII)V` | MISMATCH | instruction 15: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Sprite` | `decodeModule(I)[I` | MISMATCH | instruction 14: original ILOAD, rebuild GETFIELD | **unexplained** |
| `Sprite` | `decodePixels([BIII)V` | MISMATCH | instruction 15: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Sprite` | `setCharMap([S)V` | MISMATCH | instruction 123: original DUP, rebuild ALOAD | **unexplained** |
| `Sprite` | `getCharFrame(I)I` | MISMATCH | instruction 30: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Sprite` | `wrapText(Ljava/lang/String;I)Ljava/lang/String;` | MISMATCH | instruction 4: original ALOAD, rebuild ILOAD | **unexplained** |
| `Sprite` | `measureText(Ljava/lang/String;[C)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `Sprite` | `drawString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;IIIZ)V` | MISMATCH | instruction 0: original ALOAD, rebuild ILOAD | **unexplained** |
| `Sprite` | `drawMultilineString(Ljavax/microedition/lcdui/Graphics;Ljava/lang/String;III)V` | MISMATCH | instruction 0: original ALOAD, rebuild ALOAD (operands differ) | **unexplained** |
| `Sprite` | `<clinit>()V` | MISMATCH | instruction 111: original ICONST_4, rebuild ICONST_5 | **unexplained** |
| `GameLib` | `startGameLoop()V` | MISMATCH | instruction 1: original IFLT, rebuild IFGE | **unexplained** |
| `GameLib` | `run()V` | MISMATCH | instruction 31: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `paint(Ljavax/microedition/lcdui/Graphics;)V` | MISMATCH | instruction 0: original ALOAD, rebuild ALOAD (operands differ) | **unexplained** |
| `GameLib` | `keyPressed(I)V` | MISMATCH | instruction 6: original IFLE, rebuild IFGT | **unexplained** |
| `GameLib` | `keyReleased(I)V` | MISMATCH | instruction 6: original IFLE, rebuild IFLE (operands differ) | **unexplained** |
| `GameLib` | `setKeyMapping(ZII)V` | MISMATCH | instruction 8: original DUP, rebuild ASTORE | **unexplained** |
| `GameLib` | `keyCodeToGameKey(I)B` | MISMATCH | instruction 29: original IRETURN, rebuild GOTO | **unexplained** |
| `GameLib` | `loadMathTables(Ljava/lang/String;II)V` | MISMATCH | instruction 5: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `GameLib` | `cot(I)I` | MISMATCH | instruction 6: original IRETURN, rebuild GOTO | **unexplained** |
| `GameLib` | `searchAngleByCot(III)I` | MISMATCH | instruction 29: original IF_ICMPEQ, rebuild IF_ICMPEQ (operands differ) | **unexplained** |
| `GameLib` | `atan2(II)I` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `GameLib` | `fixedMul(II)I` | MISMATCH | instruction 12: original DUP2, rebuild L2I | **unexplained** |
| `GameLib` | `openPack(Ljava/lang/String;)V` | MISMATCH | instruction 1: original IFNULL, rebuild IFNULL (operands differ) | **unexplained** |
| `GameLib` | `openResource(Ljava/lang/String;)Ljava/io/InputStream;` | MISMATCH | instruction 0: original ALOAD, rebuild LDC | **unexplained** |
| `GameLib` | `readPackOffsets()V` | MISMATCH | instruction 50: original INVOKESTATIC, rebuild IOR | **unexplained** |
| `GameLib` | `closePack()V` | MISMATCH | instruction 5: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `seekPackEntry(I)I` | MISMATCH | instruction 88: original ILOAD, rebuild ILOAD (operands differ) | **unexplained** |
| `GameLib` | `skipBytes(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `GameLib` | `readByte()I` | MISMATCH | instruction 6: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `readBytes([BII)I` | MISMATCH | instruction 24: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `loadStringTable(Ljava/lang/String;)V` | MISMATCH | instruction 36: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `getString(I)Ljava/lang/String;` | MISMATCH | instruction 14: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `readArray(Ljava/io/InputStream;)Ljava/lang/Object;` | MISMATCH | instruction 25: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `GameLib` | `readIntCounted(Ljava/io/InputStream;)I` | MISMATCH | instruction 17: original ALOAD, rebuild IOR | **unexplained** |
| `GameLib` | `readBytesCounted(Ljava/io/InputStream;[BII)I` | MISMATCH | instruction 24: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `getLanguageCode(I)Ljava/lang/String;` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `GameLib` | `readTextPack(Ljava/io/InputStream;)I` | MISMATCH | instruction 35: original POP, rebuild ASTORE | **unexplained** |
| `GameLib` | `getText(I)Ljava/lang/String;` | MISMATCH | instruction 13: original ARETURN, rebuild GOTO | **unexplained** |
| `Actor` | `resetActor()V` | MISMATCH | instruction 70: original PUTFIELD, rebuild CHECKCAST | **unexplained** |
| `Actor` | `updateVisibility()V` | MISMATCH | instruction 11: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Actor` | `n(I)Z` | MISMATCH | instruction 4: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `o(I)Z` | MISMATCH | instruction 3: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `pointInRect(IIIIII)Z` | MISMATCH | instruction 11: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `pointInRect(II[I)Z` | MISMATCH | instruction 19: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `rectsOverlap([I[I)Z` | MISMATCH | instruction 6: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Actor` | `rectsOverlap(IIIIIIII)Z` | MISMATCH | instruction 2: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Actor` | `a([II[II)Z` | MISMATCH | instruction 29: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `between(III)Z` | MISMATCH | instruction 10: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `betweenWithMargin(IIII)Z` | MISMATCH | instruction 14: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `isPressingForward(Z)Z` | MISMATCH | instruction 16: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `isPressingBackward(Z)Z` | MISMATCH | instruction 16: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `createDynamicActor(IIII[S)LActor;` | MISMATCH | instruction 159: original POP, rebuild ASTORE | **unexplained** |
| `Actor` | `initFromParams([S)V` | MISMATCH | instruction 40: original ALOAD, rebuild ALOAD (operands differ) | **unexplained** |
| `Actor` | `p(I)V` | MISMATCH | instruction 26: original RETURN, rebuild GOTO | **unexplained** |
| `Actor` | `E()Z` | MISMATCH | instruction 6: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `v(I)V` | MISMATCH | instruction 9: original RETURN, rebuild GOTO | **unexplained** |
| `Actor` | `o()I` | MISMATCH | instruction 11: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `F()V` | MISMATCH | instruction 2: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `p()[I` | MISMATCH | instruction 46: original GOTO, rebuild GOTO (operands differ) | **unexplained** |
| `Actor` | `w(I)V` | MISMATCH | instruction 2: original IFNULL, rebuild IFNULL (operands differ) | **unexplained** |
| `Actor` | `getSprite(I)LSprite;` | MISMATCH | instruction 1: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `a(IZI)V` | MISMATCH | instruction 4: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `a(IZZI)V` | MISMATCH | instruction 2: original IF_ICMPEQ, rebuild IF_ICMPEQ (operands differ) | **unexplained** |
| `Actor` | `q()V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | **unexplained** |
| `Actor` | `r()V` | MISMATCH | instruction 2: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `Actor` | `q(I)V` | MISMATCH | instruction 5: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Actor` | `b(II)V` | MISMATCH | instruction 50: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `t()Z` | MISMATCH | instruction 4: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Actor` | `u()Z` | MISMATCH | instruction 15: original DUP, rebuild BIPUSH | **unexplained** |
| `Actor` | `G()Z` | MISMATCH | instruction 22: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `b(LActor;I)I` | MISMATCH | instruction 30: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Actor` | `b(III)Z` | MISMATCH | instruction 35: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `a(LActor;Z)Z` | MISMATCH | instruction 7: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Actor` | `y(I)V` | MISMATCH | instruction 38: original RETURN, rebuild GOTO | **unexplained** |
| `Actor` | `v()V` | MISMATCH | instruction 6: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Actor` | `w()V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | **unexplained** |
| `Actor` | `d(II)I` | MISMATCH | instruction 15: original IFLE, rebuild IFLE (operands differ) | **unexplained** |
| `Actor` | `x()I` | MISMATCH | instruction 11: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `a(IIIIZ)Z` | MISMATCH | instruction 106: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `c(III)V` | MISMATCH | instruction 30: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Actor` | `a(IIIIIZ)V` | MISMATCH | instruction 15: original ILOAD, rebuild ILOAD (operands differ) | **unexplained** |
| `Actor` | `e(II)I` | MISMATCH | instruction 45: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `r(I)I` | MISMATCH | instruction 3: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `f(II)I` | MISMATCH | instruction 6: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `i(II)I` | MISMATCH | instruction 3: original ILOAD, rebuild ILOAD (operands differ) | **unexplained** |
| `Actor` | `g(II)V` | MISMATCH | instruction 1: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `b(IIIIII)Z` | MISMATCH | instruction 8: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Actor` | `b(IIII)Z` | MISMATCH | instruction 2: original BIPUSH, rebuild IADD | **unexplained** |
| `Actor` | `a(IIIZ)I` | MISMATCH | instruction 50: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Actor` | `h(II)Z` | MISMATCH | instruction 3: original ALOAD, rebuild ICONST_0 | **unexplained** |
| `Actor` | `I()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `J()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `K()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `b(IIIIIIII)I` | MISMATCH | instruction 1: original ISTORE, rebuild ILOAD | **unexplained** |
| `Actor` | `L()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `M()V` | MISMATCH | instruction 22: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `N()V` | MISMATCH | instruction 10: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `P()V` | MISMATCH | instruction 48: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `Q()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `y()V` | MISMATCH | instruction 1: original IFNULL, rebuild IFNONNULL | **unexplained** |
| `Actor` | `S()Z` | MISMATCH | instruction 45: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `T()V` | MISMATCH | instruction 12: original ALOAD, rebuild GETSTATIC | **unexplained** |
| `Actor` | `U()V` | MISMATCH | instruction 5: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Actor` | `V()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `e(Z)V` | MISMATCH | instruction 46: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `W()V` | MISMATCH | instruction 58: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Actor` | `z()Z` | MISMATCH | instruction 4: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `X()V` | MISMATCH | instruction 2: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Actor` | `Z()V` | MISMATCH | instruction 12: original IF_ICMPLE, rebuild IF_ICMPLE (operands differ) | **unexplained** |
| `Actor` | `B()V` | MISMATCH | instruction 14: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `aa()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `ab()V` | MISMATCH | instruction 24: original DUP2, rebuild ALOAD | **unexplained** |
| `Actor` | `C()V` | MISMATCH | instruction 11: original DUP, rebuild ILOAD | **unexplained** |
| `Actor` | `b(LActor;)V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | **unexplained** |
| `Actor` | `ac()V` | MISMATCH | instruction 1: original DUP, rebuild GETFIELD | **unexplained** |
| `Actor` | `d(LActor;)V` | MISMATCH | instruction 36: original GETSTATIC, rebuild DUP | **unexplained** |
| `Actor` | `e(LActor;)V` | MISMATCH | instruction 4: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `ae()V` | MISMATCH | instruction 42: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `af()V` | MISMATCH | instruction 29: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `a(LActor;I)V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `B(I)V` | MISMATCH | instruction 30: original RETURN, rebuild GOTO | **unexplained** |
| `Actor` | `ag()Z` | MISMATCH | instruction 33: original IRETURN, rebuild GOTO | **unexplained** |
| `Actor` | `ah()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `ai()V` | MISMATCH | instruction 2: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `aj()V` | MISMATCH | instruction 49: original DUP, rebuild ALOAD | **unexplained** |
| `Actor` | `ak()V` | MISMATCH | instruction 2: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Actor` | `am()V` | MISMATCH | instruction 12: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Actor` | `<clinit>()V` | MISMATCH | instruction 0: original BIPUSH, rebuild BIPUSH (operands differ) | **unexplained** |
| `Game` | `hideNotify()V` | MISMATCH | instruction 0: original ALOAD, rebuild ICONST_M1 | **unexplained** |
| `Game` | `showNotify()V` | MISMATCH | instruction 1: original DUP, rebuild INVOKEVIRTUAL | **unexplained** |
| `Game` | `o()V` | MISMATCH | instruction 2: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Game` | `v()V` | MISMATCH | instruction 61: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `a(IIZ)V` | MISMATCH | instruction 2: original IF_ICMPNE, rebuild IF_ICMPEQ | **unexplained** |
| `Game` | `v(I)Z` | MISMATCH | instruction 5: original POP, rebuild ASTORE | **unexplained** |
| `Game` | `x(I)V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Game` | `a(Ljavax/microedition/lcdui/Graphics;)V` | MISMATCH | instruction 1: original IFLE, rebuild IFGT | **unexplained** |
| `Game` | `a(I[II)V` | MISMATCH | instruction 18: original ILOAD, rebuild ICONST_5 | **unexplained** |
| `Game` | `b(IZ)V` | MISMATCH | instruction 6: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `y()V` | MISMATCH | instruction 20: original IFNE, rebuild IFEQ | **unexplained** |
| `Game` | `a(Ljavax/microedition/lcdui/Graphics;I)V` | MISMATCH | instruction 82: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `A()V` | MISMATCH | instruction 2: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Game` | `B()V` | MISMATCH | instruction 2: original IF_ICMPGT, rebuild IF_ICMPGT (operands differ) | **unexplained** |
| `Game` | `b(III)V` | MISMATCH | instruction 28: original SIPUSH, rebuild ASTORE | **unexplained** |
| `Game` | `c(IIZ)V` | MISMATCH | instruction 7: original DUP, rebuild INVOKESTATIC | **unexplained** |
| `Game` | `C()V` | MISMATCH | instruction 9: original ALOAD, rebuild IINC | **unexplained** |
| `Game` | `D()V` | MISMATCH | instruction 20: original ALOAD, rebuild IINC | **unexplained** |
| `Game` | `F()Z` | MISMATCH | instruction 3: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `G()V` | MISMATCH | instruction 10: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `H()V` | MISMATCH | instruction 20: original GETSTATIC, rebuild ASTORE | **unexplained** |
| `Game` | `d(Ljava/lang/String;)[Ljava/lang/String;` | MISMATCH | instruction 16: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `A(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Game` | `I()V` | MISMATCH | instruction 26: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `J()V` | MISMATCH | instruction 1: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Game` | `B(I)V` | MISMATCH | instruction 1: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Game` | `C(I)V` | MISMATCH | instruction 36: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `D(I)I` | MISMATCH | instruction 8: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `F(I)V` | MISMATCH | instruction 34: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `<init>(Ljava/lang/Object;Ljava/lang/Object;)V` | MISMATCH | instruction 76: original BIPUSH, rebuild DUP | **unexplained** |
| `Game` | `a()V` | MISMATCH | instruction 0: original ALOAD, rebuild GETSTATIC | **unexplained** |
| `Game` | `K()V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNONNULL (operands differ) | **unexplained** |
| `Game` | `N()V` | MISMATCH | instruction 14: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `O()V` | MISMATCH | instruction 14: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `G(I)Z` | MISMATCH | instruction 10: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `H(I)Z` | MISMATCH | instruction 10: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `n(I)Z` | MISMATCH | instruction 7: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `I(I)Z` | MISMATCH | instruction 8: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `J(I)Z` | MISMATCH | instruction 8: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `o(I)Z` | MISMATCH | instruction 7: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `p(I)Z` | MISMATCH | instruction 13: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `Q()V` | MISMATCH | instruction 22: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `addLevelActor(LActor;)V` | MISMATCH | instruction 17: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `e(LActor;)V` | MISMATCH | instruction 11: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `b(LActor;)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Game` | `f(LActor;)V` | MISMATCH | instruction 1: original IFNONNULL, rebuild IFNULL | **unexplained** |
| `Game` | `R()V` | MISMATCH | instruction 6: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `a([B)V` | MISMATCH | instruction 65: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `Game` | `a(I[S)LActor;` | MISMATCH | instruction 2: original DUP2, rebuild ALOAD | **unexplained** |
| `Game` | `e(II)I` | MISMATCH | instruction 1: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Game` | `g(LActor;)V` | MISMATCH | instruction 6: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `c(LActor;)Z` | MISMATCH | instruction 18: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `h(LActor;)Z` | MISMATCH | instruction 27: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Game` | `S()V` | MISMATCH | instruction 42: original IFLE, rebuild IFLE (operands differ) | **unexplained** |
| `Game` | `c(III)I` | MISMATCH | instruction 3: original DUP, rebuild ILOAD | **unexplained** |
| `Game` | `c(Z)V` | MISMATCH | instruction 109: original SIPUSH, rebuild ICONST_1 | **unexplained** |
| `Game` | `keyReleased(I)V` | MISMATCH | instruction 3: original DUP, rebuild BIPUSH | **unexplained** |
| `Game` | `M(I)I` | MISMATCH | instruction 6: original TABLESWITCH, rebuild TABLESWITCH (operands differ) | **unexplained** |
| `Game` | `a(Z)Z` | MISMATCH | instruction 3: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `a(IZ)Z` | MISMATCH | instruction 7: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `a([I)V` | MISMATCH | instruction 19: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `T()V` | MISMATCH | instruction 47: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Game` | `U()V` | MISMATCH | instruction 55: original DUP, rebuild ASTORE | **unexplained** |
| `Game` | `s(I)Z` | MISMATCH | instruction 7: original IRETURN, rebuild GOTO | **unexplained** |
| `Game` | `V()V` | MISMATCH | instruction 15: original PUTSTATIC, rebuild CHECKCAST | **unexplained** |
| `Game` | `t(I)V` | MISMATCH | instruction 19: original GOTO, rebuild GOTO (operands differ) | **unexplained** |
| `Game` | `u(I)Z` | MISMATCH | instruction 49: original GETSTATIC, rebuild IADD | **unexplained** |
| `Game` | `s()V` | MISMATCH | instruction 1: original IFNE, rebuild IFEQ | **unexplained** |
| `Game` | `X()V` | MISMATCH | instruction 6: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `g(II)V` | MISMATCH | instruction 142: original SIPUSH, rebuild ASTORE | **unexplained** |
| `Game` | `f(II)V` | MISMATCH | instruction 71: original IF_ICMPNE, rebuild IF_ICMPEQ | **unexplained** |
| `Game` | `b(J)Ljava/lang/String;` | MISMATCH | instruction 65: original DUP, rebuild ARETURN | **unexplained** |
| `Game` | `c(J)Ljava/lang/String;` | MISMATCH | instruction 7: original ARETURN, rebuild GOTO | **unexplained** |
| `Game` | `t()V` | MISMATCH | instruction 12: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `u()V` | MISMATCH | instruction 12: original RETURN, rebuild GOTO | **unexplained** |
| `Game` | `<clinit>()V` | MISMATCH | instruction 152: original BIPUSH, rebuild BIPUSH (operands differ) | **unexplained** |
| `Player` | `v(I)Z` | MISMATCH | instruction 5: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `D()Z` | MISMATCH | instruction 9: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `P()Z` | MISMATCH | instruction 4: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `E()Z` | MISMATCH | instruction 9: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `F()Z` | MISMATCH | instruction 10: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Player` | `Q()Z` | MISMATCH | instruction 10: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `q()V` | MISMATCH | instruction 125: original RETURN, rebuild GOTO | **unexplained** |
| `Player` | `i(II)V` | MISMATCH | instruction 21: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Player` | `B(I)Z` | MISMATCH | instruction 19: original LOOKUPSWITCH, rebuild LOOKUPSWITCH (operands differ) | **unexplained** |
| `Player` | `R()Z` | MISMATCH | instruction 42: original IF_ICMPNE, rebuild IF_ICMPNE (operands differ) | **unexplained** |
| `Player` | `S()Z` | MISMATCH | instruction 5: original DUP, rebuild LDC | **unexplained** |
| `Player` | `T()V` | MISMATCH | instruction 15: original IF_ICMPEQ, rebuild IF_ICMPEQ (operands differ) | **unexplained** |
| `Player` | `C(I)Z` | MISMATCH | instruction 13: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `a(Z)Z` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `b(Z)Z` | MISMATCH | instruction 9: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `H()V` | MISMATCH | instruction 24: original ALOAD, rebuild GETFIELD | **unexplained** |
| `Player` | `x(I)I` | MISMATCH | instruction 87: original IRETURN, rebuild GOTO | **unexplained** |
| `Player` | `V()V` | MISMATCH | instruction 52: original ALOAD, rebuild ILOAD | **unexplained** |
| `Player` | `W()V` | MISMATCH | instruction 3: original DUP, rebuild SIPUSH | **unexplained** |
| `Player` | `K()Z` | MISMATCH | instruction 11: original IFNE, rebuild IFNE (operands differ) | **unexplained** |
| `Player` | `y(I)I` | MISMATCH | instruction 7: original IFLT, rebuild IFLT (operands differ) | **unexplained** |
| `Player` | `L()Z` | MISMATCH | instruction 51: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Player` | `b(IZ)Z` | MISMATCH | instruction 19: original GOTO, rebuild GOTO (operands differ) | **unexplained** |
| `Player` | `X()V` | MISMATCH | instruction 45: original RETURN, rebuild GOTO | **unexplained** |
| `Player` | `D(I)V` | MISMATCH | instruction 2: original IFNE, rebuild IFEQ | **unexplained** |
| `Player` | `z(I)V` | MISMATCH | instruction 2: original IFEQ, rebuild IFEQ (operands differ) | **unexplained** |
| `Player` | `a(LActor;I)V` | MISMATCH | instruction 2: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `d(III)Z` | MISMATCH | instruction 77: original IF_ICMPGE, rebuild IF_ICMPGE (operands differ) | **unexplained** |
| `Player` | `r()V` | MISMATCH | instruction 4: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `aa()V` | MISMATCH | instruction 1: original IFEQ, rebuild IFNE | **unexplained** |
| `Player` | `ab()I` | MISMATCH | instruction 15: original IFNULL, rebuild IFNULL (operands differ) | **unexplained** |
| `Player` | `a(ZZ)LActor;` | MISMATCH | instruction 49: original IF_ICMPGE, rebuild IF_ICMPLT | **unexplained** |
| `Player` | `d(Z)V` | MISMATCH | instruction 16: original RETURN, rebuild GOTO | **unexplained** |
