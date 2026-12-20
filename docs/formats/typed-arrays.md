# Typed arrays

Scope: English 1.2.9, 176×220 target build. Inferred from the
decompiled reader; retail-file validation is unverified in this audit. This
is a payload format inside a [resource pack](packs.md); the pack entry flag has
already been removed. Offsets are zero-based from the payload, and counts
refer to elements rather than bytes. `u8` / `s8` are unsigned / signed bytes;
`u16le` / `s16le` and `s32le` are little-endian integers.

## Typed-array payload

`GameLib.readPackArray` seeks past the entry flag, then delegates to
`GameLib.readArray`. This reader is recursive and selects a representation
from a one-byte descriptor and a count.

| Field (byte offset) | Encoding | Meaning | Reader |
| --- | --- | --- | --- |
| Descriptor (0) | u8 | Bits 0–2: result type code; bit 3: long count flag; bits 4–7: storage-width/dimension selector | `GameLib.readArray` |
| Count (1) | u8 if bit 3 clear; u16le otherwise | Number of scalar elements or child arrays (not byte length) | `GameLib.readArray`, `GameLib.readShortCounted` |
| Elements (2 or 3) | variable | Scalars or recursively encoded children, as below | `GameLib.readArray` |

Let `type = descriptor & 7` and `selector = descriptor >>> 4`.
Scalar result and storage width:

| Type | Java result | Encoding of each element |
| --- | --- | --- |
| 0 | byte[] | s8 regardless of selector |
| 1 | short[] | s8, sign-extended, when selector = 0; otherwise s16le |
| 2 | int[] | s8 when selector = 0; s16le when selector = 1; otherwise s32le |

Types 3–7 enter the nested-array branch. The base scalar type is selected
by `type & 3`: 0 → byte, 1 → short, 2 or 3 → int. Selector 2
creates a two-dimensional ragged array; other selectors create a
three-dimensional ragged array. Each child begins with its own descriptor
and count and is parsed recursively, not as a fixed-size block. The
outer array is typed, so child descriptors have to produce an assignable
array type. No separate null marker is read.

For example, the synthetic payload `11 02 FD FF 2C 01` declares a
short[] with two 16-bit values, −3 and 300.

The integer readers use explicit little-endian shifts. For types 1 and 2,
a narrow stored signed value is widened to the declared result type; it
must not be interpreted as unsigned. The game catches many read exceptions
without surfacing the error. A failed recursive child can return null,
which can be assigned to an outer array; that is error handling, not an
encoded null marker. `GameLib.readPackArray` ignores the payload length
returned by `GameLib.seekPackEntry` and updates the stream position using
its counted reads. An offline parser should instead bound each array to
its entry and reject truncated or invalid input. These layouts describe
the visible reader logic; which nested-array descriptor combinations
actually occur in the retail files remains unverified.
