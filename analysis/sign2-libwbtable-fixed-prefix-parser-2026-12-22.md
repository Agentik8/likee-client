# libwbtable parser: fixed prefix copy and unresolved tail — 2026-12-22

## Confirmed asset layout

The extracted `assets/libwbtable` is exactly `0x55404` bytes (349,188).

- Bytes `[0x0000, 0x0004)`: 4-byte header `f6 38 82 06` (little-endian word `0x068238f6`).
- Bytes `[0x0004, 0x5404)`: exactly `0x5400` (21,504) bytes.
- Bytes `[0x5404, 0x55404)`: exactly `0x50000` (327,680) bytes.

The full-file SHA-256 is `d6e5ce9f6d0a9d89b784e1ab6bf60c5371b4fe43b92bf76a8892259f0eea38ec`.

## Parser dataflow at 0x24754

The asset reader at `0x24640` obtains the asset's begin/end range through the Android AssetManager reader and calls:

`0x24754(global_object=0x55a44, begin, end-begin)`.

The parser initializes:
- `r10` = global object;
- `r4` = constant `0x5400`;
- `sp+0x04` = `global_object + 0x0c` (address of the backing-buffer pointer field);
- `sp+0x08` = `begin + 4`;
- `sp+0x0c` = `begin`;
- `sp+0x10` = `global_object + 2`.

It computes a length predicate from `length - 0x5404`, so the materialization path is guarded by a minimum-size check consistent with the 4-byte header plus 0x5400-byte payload.

In the materialization branch around `0x24c84–0x24cae`:
- writes tag byte `8` at object offset `+0`;
- copies the original four header bytes into object offsets `+1..+4` (low byte, halfword, high byte);
- writes zero at object offset `+5`;
- obtains the backing buffer pointer from the field at object `+0x0c`;
- calls `__aeabi_memcpy(backing_buffer, begin+4, 0x5400)`.

Thus the exact confirmed copy is `asset[4:0x5404] -> backing_buffer[0:0x5400]`. The copy length is fixed, not the full asset length.

## Important limit on the conclusion

The file tail `asset[0x5404:0x55404]` is not included in this copy operation. In the inspected `0x24754` path there is no second copy or cursor walk over that tail. The asset reader closes the asset after this parser returns.

This proves only that this parser materializes the 4-byte header and a fixed 0x5400-byte prefix. It does **not** prove that the remaining 0x50000 bytes are globally unused: another asset access path or another independent loader would need to be ruled out before making that claim.

## Why this matters for sign2 tracing

The parser's backing buffer is a candidate source for downstream table-driven transformations, but a direct dataflow edge from this exact buffer to the final sign2 provider's 128-byte second-pass block has not yet been established. The previously mapped 64-byte custom-IV transform at `0x26fa4` receives a separate object pointer from its caller; it must not be conflated with the global asset object without proving the pointer relationship.

## Next static targets

1. Recover all references to the global object and its backing pointer at `+0x0c`.
2. Determine whether the `0x5400` prefix is indexed as a lookup table and identify the access pattern.
3. Find any independent asset-loading path or references to the remaining `0x50000` bytes.
4. Establish a concrete pointer/dataflow link from the global backing buffer to the sign2 provider's second-pass block.

No runtime instrumentation or signer compatibility test was performed.
