# sign2 four-byte table input, 16-lane output loop, and Latin-square table structure — 2026-12-22

## Exact four-byte input tuple

The state machine initializes four pointers from the same base pointer held in its local state object:
- `r10+0x10` = input base pointer;
- `r10+0x58` = input base + 1;
- `r10+0x5c` = input base + 2;
- `r10+0x60` = input base + 3.

The pointer arithmetic is explicit at `0x269b6–0x269d4`. The table lookup states then read one byte from each pointer:
- `b0 = *(uint8_t*)[r10+0x10]` at `0x2685e–0x26862`;
- `b1 = *(uint8_t*)[r10+0x58]` at `0x26864–0x26868`;
- `b2 = *(uint8_t*)[r10+0x5c]` at `0x26874–0x26880`;
- `b3 = *(uint8_t*)[r10+0x60]` at `0x26894–0x268a0`.

The input base pointer is sourced from the state machine's local object; this audit has not yet mapped the exact descriptor-relative field that supplies it. Do not equate it with a named key/nonce/string until that producer is traced.

## Exact table cascade

The table bases are relative to the copied asset payload:
- `T0 = payload + 0x25400`;
- `T1 = payload + 0x35400`;
- `T2 = payload + 0x45400`.

The instructions implement:
`a = T0[(b0 << 8) | b1]`
`c = T1[(b2 << 8) | b3]`
`d = T2[(a << 8) | c]`.

Evidence:
- `0x2686e–0x26872`: combines b0/b1 and reads T0 through pointer `r10+0x54`, initialized to payload+0x25400 at `0x26e14–0x26e18`.
- `0x25db2–0x25dc6`: combines b2/b3 and reads T1 at payload+0x35400.
- `0x25dc8–0x25ddc`: combines a/c and reads T2 at payload+0x45400.

The second and third lookup indices are formed by OR of a high-byte value and a low-byte value. The fields do not overlap, so this is equivalent to concatenating the two bytes in big-endian order.

## Output lane loop

At `0x25de2–0x25dee`, the result byte `d` is written to:
`work_base + (record_index << 4) + lane_index`.

At `0x25df4–0x25e10`, the lane index is incremented and compared with 16. Reaching 16 transitions to another flattened state.

This proves the state machine has a 16-lane output record and writes the current table result into the selected lane. It does not by itself prove that the same four-byte tuple is reused unchanged for all lanes: the flattened control flow can revisit input-preparation states, and the complete state transition sequence must be reconstructed before claiming a full 16-byte block formula.

## New structural property of the three 64-KiB tables

The extracted payload was independently checked as three 256×256 byte matrices.

For each of T0, T1, and T2:
- all 256 byte values occur exactly 256 times in the full 65,536-byte table;
- all 256 rows are permutations of the 256 byte values;
- all 256 columns are also permutations of the 256 byte values;
- all 256 rows are distinct.

Each table is therefore a Latin square (a quasigroup operation table) over byte values. This is a stronger structural description than merely saying the tables have uniform output histograms.

A test for the simple special case where every row is just an XOR-shift or modular rotation of row zero failed for all three tables. Thus the tables are not trivial row rotations of a single 256-byte S-box.

This property does not identify a standard cipher or establish that the three tables alone implement a complete cryptographic round function.

## Remaining work

1. Trace the input base pointer held in `r10+0x10` back to the exact field in the 48-byte tagged descriptor passed to `0x24d98`.
2. Recover the flattened-state transitions around input preparation, table lookups, and lane increments to establish how 16 lanes are populated.
3. Identify how the resulting 16-byte work records combine into the 32-byte tagged output.
4. Validate the complete transform against a known sign2 input/output pair.

No runtime execution or signature-vector validation was performed.
