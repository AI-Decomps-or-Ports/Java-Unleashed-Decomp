# Level task stream

Scope: English 176x220 target build. Code-inferred layout; not
retail-tested. Entry 9 of each level supplies task data, interpreted
by `Game.u(int)` and `Game.X()`. See [tilemaps.md](tilemaps.md) for pack
selection. These bytes are not tile IDs.

## Outer structure

Offsets below are relative to the entry payload. `u8` is an unsigned
byte; `s16le` and `s32le` are signed little-endian integers.

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | Leading byte | u8 | Skipped when seeking a task; purpose unconfirmed (do not assume count) | `Game.u(int)` |
| 1, then successive blocks | taskLength | s16le | Number of payload bytes after this length | `Game.u(int)` |
| block base + 2 | instructions | taskLength bytes | Variable-length instruction stream | `Game.X()` |

Task index is zero-based. Starting at offset 1, seeking task index n
skips the length field and payload of each of the preceding n blocks.
The reader uses a signed short and does not validate the task count here;
nonnegative lengths and in-bounds block extents are required for parsing.

## Instructions

Each instruction begins with an opcode byte; remaining operand types depend
on the opcode. There is no operand-count field. The table documents the
observed operand widths and their uses, not any actual task data.
All instruction rows below are read by `Game.X()`.

| Opcode (decimal) | Operand encoding in order | Meaning | Reader |
| --- | --- | --- | --- |
| 11 | s16le, s16le, u8 | Camera position x/y in pixels, move duration | `Game.X()` |
| 21 | u8, u8, u8, s16le, s16le, u8 | Task actor slot, currently logging-only value, sprite index, position x/y, layer | `Game.X()` |
| 22 | u8 | Delete task actor in slot | `Game.X()` |
| 23 | u8, s32le | OR mask into slot's draw flags | `Game.X()` |
| 24 | u8, s32le | Clear mask from slot's draw flags | `Game.X()` |
| 25 | u8, u8, u8 | Slot, animation index, animation-frame index; 255 maps to -1 for either index | `Game.X()` |
| 26 | u8, u8 | Slot, animation index | `Game.X()` |
| 27 | u8, u8, u8 | Slot, animation index offset, animation-base slot | `Game.X()` |
| 29 | u8 | Apply animation offset to slot | `Game.X()` |
| 30 | u8, s16le, s16le | Slot, position x/y | `Game.X()` |
| 31 | u8, s16le, s16le | Slot, two parameters converted to fixed point | `Game.X()` |
| 33 | u8, u8 | Slot, palette | `Game.X()` |
| 41 | u8 | Wait for slot's animation to end | `Game.X()` |
| 42 | u8 | Wait counter | `Game.X()` |
| 43 | u8, u8 | Event kind and argument; interpretation depends on kind | `Game.X()` |
| 46 | u8, u8 | Animation-base slot and base value | `Game.X()` |

The interpreter logs an error for unhandled opcodes. Operand layouts for
those opcodes cannot be inferred from this reader. Block lengths provide
the trustworthy structural boundary rather than a guessed end opcode.
The meanings of the leading byte and all event variants are not yet
confirmed by file inspection. The extractor does not execute or export
tasks.
