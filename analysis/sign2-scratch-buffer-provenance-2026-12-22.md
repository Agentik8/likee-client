# sign2 four-byte scratch construction: state-machine provenance — 2026-12-22

## Correction to the previous input description

The four-byte tuple consumed by the three-stage table cascade is **not read directly from the 48-byte descriptor payload**.

Inside `0x24d98`, state `0x4143...` allocates an 8-byte stack scratch area:
- `0x25512`: computes `sp-8`;
- `0x25528`: stores that pointer in the local state field `r10+0x10`.

The table input pointers are then derived from this scratch pointer:
- `r10+0x10` = scratch base;
- `r10+0x58` = scratch base + 1;
- `r10+0x5c` = scratch base + 2;
- `r10+0x60` = scratch base + 3.

This is explicit at `0x269b6–0x269d4`. The table cascade reads the first four bytes of this generated 8-byte scratch buffer, not four bytes copied straight from the original descriptor.

## Provenance of a scratch byte

The flattened state machine writes into the scratch buffer through a pointer-plus-index path:

1. At `0x253bc`, a byte is copied from local state field `[r6+0x2c]` into temporary byte `[r7-0x29]`.
2. At `0x25720–0x2572a`, the code computes `scratch_base + [r7-0x30]` and saves the destination pointer in `[r7-0x50]`.
3. At `0x25a4e–0x25a56`, the byte from `[r7-0x29]` is written through that destination pointer.
4. A second state at `0x25d30–0x25d3c` also writes the byte from `[r7-0x29]` to `scratch_base + [r7-0x30]), then increments the local index.

The byte in `r6+0x2c` is itself produced earlier:
- `0x2557a–0x2558e` computes a bitwise expression from `r6+0xc0` and stores it in `[r7-0xff]`;
- `0x26b40–0x26b44` transfers that byte into `r6+0x2c`.

This establishes that at least one scratch-buffer byte is synthesized by preceding state-machine logic, rather than copied as a raw descriptor byte.

## What remains unknown

- The full set and order of writes that populate all eight scratch bytes.
- The exact meaning of index `[r7-0x30]` in every state and its runtime range.
- The semantic provenance of the intermediate fields `r6+0xc0`, `r6+0x2c`, and the values feeding them.
- Whether the four-byte table input tuple is stable across all 16 output lanes or is regenerated as the flattened state machine cycles through states.

The previous report's statement that the tuple comes from an input pointer should be read narrowly: the immediate pointer points to an 8-byte stack scratch buffer built inside `0x24d98`; it is not itself the original descriptor pointer.

## Table structure: stronger verified result

Each of the three 64-KiB regions at payload offsets `0x25400`, `0x35400`, and `0x45400` was reshaped as a 256×256 matrix.

For every matrix:
- each row contains every byte value 0–255 exactly once;
- each column contains every byte value 0–255 exactly once;
- all 256 rows are distinct;
- each byte value occurs exactly 256 times in the whole table.

Thus all three are Latin squares / quasigroup operation tables. Testing whether rows are simple XOR translations or modular rotations of row zero returned false for all three.

This describes the table combinatorics, not a standard cipher identification.

## Next static target

Recover all writes to the 8-byte scratch buffer and the state transitions that choose its byte index. That is the missing bridge between the 48-byte tagged generator descriptor, the 4-byte table-cascade input, and the 16-byte output work record.

No runtime execution or signature-vector validation was performed.
