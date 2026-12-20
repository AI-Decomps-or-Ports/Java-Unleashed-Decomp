# Level task stream

Scope: English 176x220 target build. Code-inferred layout; retail-file
behavior remains **unverified**. Entry 9 of each level supplies task
data, interpreted by `Game.startLevelTask(int)` and `Game.stepLevelTask()`. See
[tilemaps.md](tilemaps.md) for pack selection. These bytes are not tile IDs.

## Outer structure

Offsets below are relative to the entry payload. `u8` is an unsigned
byte; `s16le` and `s32le` are signed little-endian integers.

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | Leading byte | u8 | Skipped when seeking a task; purpose unverified (do not assume count) | `Game.startLevelTask(int)` |
| 1, then successive blocks | taskLength | s16le | Number of payload bytes after this length | `Game.startLevelTask(int)` |
| block base + 2 | instructions | taskLength bytes | Variable-length instruction stream | `Game.stepLevelTask()` |

Task index is zero-based. Starting at offset 1, seeking task index n
skips the length field and payload of each of the preceding n blocks.
The reader uses a signed short and does not validate the task count here;
nonnegative lengths and in-bounds block extents are required for parsing.

## Instructions

Each instruction begins with a single byte read as a signed Java byte (all
recognized opcodes below are positive); remaining operand types depend
on the opcode. There is no operand-count field. The table documents the
observed operand widths and their uses, not any actual task data.
All instruction rows below are read by `Game.stepLevelTask()`.

| Opcode (decimal) | Operand encoding in order | Meaning | Reader |
| --- | --- | --- | --- |
| 11 | s16le, s16le, u8 | Camera target x/y in pixels, move duration in interpreter updates (0 = immediate) | `Game.stepLevelTask()` |
| 21 | u8, u8, u8, s16le, s16le, u8 | Task actor slot, logging-only value (original purpose unverified), sprite index, position x/y in pixels, layer | `Game.stepLevelTask()` |
| 22 | u8 | Delete task actor in slot | `Game.stepLevelTask()` |
| 23 | u8, s32le | OR mask into slot's draw flags | `Game.stepLevelTask()` |
| 24 | u8, s32le | Clear mask from slot's draw flags | `Game.stepLevelTask()` |
| 25 | u8, u8, u8 | Slot, animation index, animation-frame index; 255 maps to -1 for either index | `Game.stepLevelTask()` |
| 26 | u8, u8 | Slot, animation index | `Game.stepLevelTask()` |
| 27 | u8, u8, u8 | Slot, animation index offset, animation-base slot | `Game.stepLevelTask()` |
| 29 | u8 | Run `Actor.moveWithCollisionChecks` for slot (log label: ApplyAnimOff) | `Game.stepLevelTask()` |
| 30 | u8, s16le, s16le | Slot, position x/y in pixels | `Game.stepLevelTask()` |
| 31 | u8, s16le, s16le | Slot, x/y displacements in pixels per task update (stored with 8 fractional bits; `Actor.applyParamDisplacement`) | `Game.stepLevelTask()` |
| 33 | u8, u8 | Slot, palette | `Game.stepLevelTask()` |
| 41 | u8 | Wait for slot's animation to end | `Game.stepLevelTask()` |
| 42 | u8 | Wait counter in interpreter updates | `Game.stepLevelTask()` |
| 43 | u8, u8 | Event group and argument; interpretation depends on group | `Game.stepLevelTask()`, `Game.triggerTaskEvent(int,int)` |
| 46 | u8, u8 | Animation-base slot and base value | `Game.stepLevelTask()` |

The interpreter logs an error for unhandled opcodes. Operand layouts for
those opcodes cannot be inferred from this reader. Block lengths provide
the trustworthy structural boundary rather than a guessed end opcode.
The original purpose of the leading byte and logging-only operand, the
complete event argument semantics, and the set of opcodes present in actual
retail entries remain unverified. The extractor does not execute or export
tasks.
