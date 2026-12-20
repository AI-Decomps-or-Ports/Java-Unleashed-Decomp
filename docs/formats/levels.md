# Level actor records

Scope: English 176x220 target build. Code-inferred layout; retail-file
behavior remains **unverified**. A level's entry 8 is an ordered stream
of variable-length actor records. The outer archive and grid entries are described in
[packs.md](packs.md) and [tilemaps.md](tilemaps.md).

The byte offsets in this document start at each record, within the
already-unwrapped entry payload. `u8` is an unsigned byte; `s16le` is a
signed, little-endian 16-bit integer.

| Offset | Field | Encoding | Meaning | Reader |
| --- | --- | --- | --- | --- |
| 0 | wordCount (N) | u8 | Number of following 16-bit words | `Game.parseLevelActorData(byte[])` |
| 1 | actorKind | s16le | Dispatches actor creation and selects sprite by index for many kinds | `Game.instantiateLevelActor(int,short[])` |
| 3 | actorId | s16le | Authored ID used by actor lookup for instantiated actors; stored in `Actor.actorId`. Some metadata kinds reuse this word. | `Game.instantiateLevelActor(int,short[])`, `Game.findLevelActorById(int)` |
| 5 | x | s16le | Horizontal position in pixels | `Game.instantiateLevelActor(int,short[])`, `Actor.initActor` |
| 7 | y | s16le | Vertical position in pixels | `Game.instantiateLevelActor(int,short[])`, `Actor.initActor` |
| 9 | render/control word | s16le | Passed to `Actor.setActivationFlags(int)`: values >=10 enable draw flag 4194304 and bit 0 sets draw flag 2097152; special kinds can use it differently | `Game.instantiateLevelActor(int,short[])`, `Actor.setActivationFlags(int)` |
| 11 onward | params | (N−5) × s16le | Kind-specific parameters (not a universally fixed schema) | `Game.instantiateLevelActor(int,short[])`, `Actor.initFromParams` |

The loader consumes `1 + 2*N` bytes per record and iterates until payload
end; it does not read a global record count or an end marker. At least
five words are necessary for the shared prefix; individual kinds require
additional words. The runtime parser uses a signed short byte cursor; it is
not a general-purpose validator for arbitrarily large or malformed entries.
For ordinary instantiated actors, the coordinates are converted to
eight-fractional-bit fixed-point values at actor initialization (`pixel << 8`).

## Interpretation versus stored data

`Game.parseLevelActorData(byte[])` prepends two words to each record in
memory: an actor status word initialized to zero and a unique ID generated
at load time. These are **not** stored in the payload. Some records store
path-segment metadata or internal regions instead of ordinary actors;
other records can expand into multiple actors or have their positions
adjusted during load. Such runtime changes are not a new on-disk record type.

`Game.instantiateLevelActor(int,short[])` dispatches on the actor kind.
`Actor.initFromParams` then interprets the remainder for the resulting
runtime type; the same parameter position need not mean the same thing
across kinds. Detailed per-kind payload schemas are unverified here.
A structural reader should preserve
the complete original word sequence, distinguish authored IDs from generated
runtime IDs, and not attempt to reproduce the game behavior.

The tile extractor outputs grid data only; actor data is documented here
but not exported as regenerated placements.
