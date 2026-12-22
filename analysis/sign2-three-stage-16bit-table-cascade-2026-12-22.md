# sign2: recovered three-stage 16-bit-index table cascade — 2026-12-22

## Key result

The flattened state machine `0x24d98` contains a concrete three-stage byte transform using three contiguous 64-KiB regions of the `libwbtable` payload.

Let the payload base be the pointer at `[r10+0x28]). The table bases are:

- `T0 = payload + 0x25400`;
- `T1 = payload + 0x35400`;
- `T2 = payload + 0x45400`.

Each table is 0x10000 (65,536) bytes and is indexed by a 16-bit value. Each lookup returns one byte.

## Input-byte preparation

The state machine establishes four consecutive input-byte pointers:
- `[r10+0x58] = input + 1`;
- `[r10+0x5c] = input + 2`;
- `[r10+0x60] = input + 3`;
- `[r10+0x10] = input`.

The input pointer's first two bytes are loaded at `0x2685e–0x2686e):
- `b0 = input[0]`;
- `b1 = input[1]`;
- index = `(b0 << 8) | b1`.

The pointer `[r10+0x54]` is initialized to `payload+0x25400` at `0x26e14–0x26e18`. The lookup at `0x26872` therefore computes:

`a = T0[(b0 << 8) | b1]`.

The next two input bytes are retained separately:
- `b2 = input[2]` at `0x2687e`, saved in stack local `[r7-0xe5]`;
- `b3 = input[3]` at `0x2689e`, saved in stack local `[r7-0xdd]`.

## Second and third lookup

At `0x2687a`, the first lookup result is shifted left by 8 and saved at `[r10+0x94]`.

At `0x2689a`, `b2` is shifted left by 8 and saved at `[r10+0x9c]).

At `0x25db2–0x25dc6`:
- load `b3`;
- OR with `b2 << 8`;
- add table offset `0x35400);
- read `c = T1[(b2 << 8) | b3]`.

At `0x25dc8–0x25ddc`:
- OR `c` with `a << 8`;
- add table offset `0x45400`;
- read `d = T2[(a << 8) | c]`.

At `0x25de2–0x25dee`, the output byte `d` is written into a 16-byte-strided work record:
`work_base + (record_index << 4) + lane_index`.

Thus the recovered transform for each four-byte input group is:

`a = T0[(b0 << 8) | b1]`
`c = T1[(b2 << 8) | b3]`
`d = T2[(a << 8) | c]`

The state-machine instructions use OR rather than addition, but the fields do not overlap: each first operand is shifted into the high byte and each second operand is a byte.

## Table size and byte statistics

The three table regions are exactly:
- payload `[0x25400, 0x35400)`;
- payload `[0x35400, 0x45400)`;
- payload `[0x45400, 0x55400)`.

Each contains 65,536 bytes. Each region contains all 256 output byte values exactly 256 times, giving a perfectly uniform one-byte output histogram.

This does not mean each 64-KiB table is a permutation: each maps 65,536 possible 16-bit indices to 256 possible byte outputs. The earlier observation that the first 256-byte window of each region is a permutation was only a property of that small window, not of the full table.

## What this means

The table transform is not a simple 256-entry S-box lookup. It is a three-stage cascade:
- 16-bit input → 8-bit output;
- 16-bit input → 8-bit output;
- two 8-bit intermediate values → 16-bit index → 8-bit output.

The output is accumulated into 16-byte work records. This is consistent with a byte-oriented custom substitution/round transform, but no standard cipher identification is established.

## Remaining questions

- How the 4-byte input groups are selected and iterated for each 16-byte work record.
- How the other table regions and arithmetic operations contribute to the full 16-byte transform.
- How the 16-byte work records are assembled into the 32-byte tagged result passed to the provider.
- Whether both generator invocations execute the same sequence of table rounds.
- Final sign2 output still requires end-to-end reconstruction and validation against a known vector.

No runtime execution or signature-vector validation was performed.
