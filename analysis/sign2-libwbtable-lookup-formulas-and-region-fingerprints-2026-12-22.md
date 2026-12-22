# sign2 table lookup formulas and asset-region fingerprints — 2026-12-22

## Binary identity and payload coordinates

Reference asset `assets/libwbtable`:
- total size: `0x55404` bytes;
- 4-byte header: `f6 38 82 06`;
- payload size: `0x55400` bytes;
- payload SHA-256: same as full file after offset handling; full-file SHA-256 `d6e5ce9f6d0a9d89b784e1ab6bf60c5371b4fe43b92bf76a8892259f0eea38ec`.

All offsets below are relative to the copied payload base (the pointer held at sign2 scratch object `r10+0x28)), not to the start of the APK asset. Thus payload offset `0x35400` corresponds to file offset `0x35404`.

## Exact lookup formulas visible in the state machine

### Multi-dimensional lookup ending at payload offset 0x1200

At `0x25b7e–0x25ba8`:
- base pointer = `[r10+0x28]`;
- dimension A = `[r10+0x6c]`;
- dimension B = stack local `[r7-0x34]`;
- dimension C = stack local `[r7-0x30]`;
- effective address = `base + (A << 14) + (B << 10) + (C << 8) + 0x1200`;
- byte read = `*(uint8_t*)effective_address`.

The loaded byte is stored in state scratch at `r6+0xbf`. The disassembly does not establish semantic labels for A/B/C, nor their complete runtime ranges.

### Two-stage byte lookup at payload offsets 0x35400 and 0x45400

At `0x25db2–0x25ddc`:
1. First index is `local_byte | [r10+0x9c]`.
2. Read `v1 = payload[0x35400 + first_index]`.
3. Second index is `v1 | [r10+0x94]`.
4. Read `v2 = payload[0x45400 + second_index]`.
5. Store `v2` into a 16-byte-strided work record:
   `work_base + (counter << 4) + lane`.

Both table bases are explicit constants in the instructions. The OR-combined indices are byte-sized, so each lookup indexes a 256-byte region.

### Four-dimensional lookup ending at payload offset 0x1100

At `0x26bb8–0x26bde`:
- base = `[r10+0x28]`;
- dimensions = `[r10+0x6c]`, stack local `[r7-0x34]`, stack local `[r7-0x30]`;
- fourth index contribution = `[r10+0x78]`;
- effective address = `base + (A << 14) + (B << 10) + (C << 8) + D + 0x1100`;
- one byte is read and stored into a stack temporary.

Again, the exact semantic names and runtime ranges of the four dimensions remain unresolved.

## Region fingerprints from the extracted payload

A byte-frequency audit of selected 256-byte windows found:

| Payload offset | Unique byte values | Is a 256-byte permutation? |
|---|---:|---|
| `0x1100` | 256 | yes |
| `0x1200` | 162 | no |
| `0x5400` | 165 | no |
| `0x25400` | 256 | yes |
| `0x26400` | 256 | yes |
| `0x27400` | 256 | yes |
| `0x35400` | 256 | yes |
| `0x45400` | 256 | yes |

A 256-byte permutation means every possible byte value occurs exactly once in that window. This is compatible with substitution/permutation tables, but does not identify a standard cipher or prove a specific cryptographic role.

The 0x1200 and 0x5400 windows are not permutations: they contain 162 and 165 distinct values respectively, with repeated bytes.

## What this narrows down

- The state machine performs real data-dependent table lookups; it is not merely copying a static 32-byte key from the asset.
- Two 256-byte permutation regions at `0x35400` and `0x45400` are used in a sequential, byte-indexed lookup chain.
- Other table accesses use computed multidimensional offsets and include regions around `0x1100` and `0x1200`.
- The payload is indexed by state variables and scratch values, then its results are written into an intermediate work structure. The final 32-byte tagged output is assembled later.

## Not yet established

- Runtime values/ranges of the dimensions and OR masks.
- Exact sequence of indices for a real sign2 invocation.
- Whether the permutation windows are S-boxes in a standard cipher or custom substitution tables.
- Exact 32-byte output from the second generator invocation.
- Whether the same table operations are applied identically to both generator calls.
- Final sign2 signature output for a known request vector.

No standard algorithm name should be assigned based only on the permutation-window property.
