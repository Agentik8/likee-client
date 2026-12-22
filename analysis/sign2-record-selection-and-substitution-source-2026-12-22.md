# sign2 16-byte source-record selection and copy into substitution stage — 2026-12-22

## Exact source-record selection

The 16-byte substitution/transpose stage at `0x2600e–0x26048` does not read an arbitrary pointer supplied directly to that loop. A preceding state selects one 16-byte record and copies it into a dedicated 16-byte stack buffer.

At `0x25686–0x256b0`:
1. Load record index `i = [r6+0x30]`.
2. Compute byte offset `16*i`.
3. Load record-array base from `[r10+0x48]`.
4. Copy exactly 16 bytes from `base + 16*i` to the stack buffer at `[r10+0x0c]` using paired NEON loads/stores (`vld1.8 {d16,d17}` / `vst1.8 {d16,d17}`).

The stack buffer pointer itself is initialized at `0x25506–0x2550e` to `sp-0x10`. The later 16-iteration substitution loop reads the 16 bytes from this copy, maps each byte through the 256-byte table at payload+`0x25200`, and writes to the 4×4-transposed destination positions.

This establishes the immediate dataflow:
`record_array[i*16 : i*16+16] -> 16-byte stack copy -> byte substitution -> 4x4 transpose`.

## Important distinction between buffers

The 16-byte record array base at `[r10+0x48]` is not the same pointer as the 16-byte output work buffer at `[r10+0x08]` used by the three-stage table cascade. The cascade's destination is addressed as `work_base + (record_index << 4) + lane_index`; the later substitution stage selects a record from the separate base held at `r10+0x48`.

The record index is held in local `[r6+0x30]`. The disassembly in this function shows it is multiplied by 16 for record addressing. The producer of the record-array base and the complete producer/meaning of this record index are not yet established.

## Earlier setup and related call

A separate state at `0x25640–0x2564a` passes:
- `r2 = [r10+0x1c]`;
- `r1 = [r10+0x48]`;
- `r0 = [r6+0x34]`;

to helper `0x26fa4`. That helper performs the custom-IV SHA-384-width transform previously documented. This is further evidence that the record-array pointer participates in a broader stateful transform, but it does not by itself establish the exact semantic type of the array.

## Confirmed dataflow vs unresolved provenance

Confirmed:
- the substitution stage receives a 16-byte copy of one indexed record;
- the source offset is exactly `16 * [r6+0x30]`;
- the source base is the pointer loaded from `[r10+0x48]`;
- the copy target is the 16-byte stack buffer at `[r10+0x0c]`;
- the following pass substitutes all 16 bytes and transposes their 4×4 positions.

Unresolved:
- where/how `[r10+0x48]` is populated (no direct store to that field was found in the current function's linear disassembly);
- the total number and semantic meaning of records;
- how these records relate to the earlier three-table cascade output buffer at `[r10+0x08]`;
- how the record sequence becomes the two provider input spans and final 32-byte result.

No runtime execution or known-vector validation was performed.
