# Target build

The decompilation targets exactly this build of Sonic Unleashed (J2ME):

SHA-1: 0e42b102ca01b7796f9c4185e11b29e49d17d0cd
MD5: efa8e612149335b77bf575f1c388e28d

| Property | Value |
| --- | --- |
| MIDlet name / version | SonicUnleashed 1.2.9 |
| Language | English (`EN`) |
| Vendor | Gameloft SA |
| Configuration / profile | CLDC-1.0 / MIDP-2.0 |
| Built with | Sun JDK 1.4.2 (`Created-By` in the manifest) |
| JAR size | 246,956 bytes |
| Class files | 8 (`GloftSOUN` main MIDlet, plus `a` to `g`), about 450 methods |
| Class-file version | 45.3 (Java 1.1 target) |
| Debug info | none (no line numbers, local names, or source file names) |
| Preverified | yes (CLDC `StackMap` attributes present) |

## Post-processing found in the original

The classes were not left as javac produced them:

- **Obfuscated names**: classes `a`-`g`, and members whose names collide
  with class names and with Java keywords (for example a field named `do`).
  Decompiler output does not compile until these are renamed, which the name
  mapping does.
- **Optimized bytecode**: 46 of 450 methods overwrite local slot 0 (`this`)
  and other methods reuse local variable slots across types. javac never
  does this, so it comes from a bytecode optimizer (ProGuard-style variable
  reallocation).
- **Duplicate constant-pool entries**, which javac does not emit.

## Rebuild setup (from the Task 0 spike)

- Compiler: OpenJDK 8 javac, `-source 1.3 -target 1.1 -encoding UTF-8`
- Boot classpath: MicroEmulator `cldcapi10-2.0.4.jar` + `midpapi20-2.0.4.jar`
- Decompiler: Vineflower 1.11.1 (`-dgs=1`). After renaming classes, it left
  108 compile errors to clean up (mostly type and local-variable reuse). CFR
  0.152 left 246, so Vineflower is primary and CFR is the cross-check.

## Matching

Because of the optimizer, many methods compiled straight from source can't
match. `scripts/rebuild.sh` therefore replays the optimizer with ProGuard 4.2,
and a method counts as matched if it matches in any of the builds. The README's
"How correctness is checked" section defines exactly what is compared.
