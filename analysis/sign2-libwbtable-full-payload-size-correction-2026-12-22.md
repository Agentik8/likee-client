# Critical correction: libwbtable allocation and parser copy are 0x55400 bytes — 2026-12-22

## Correction

Previous notes incorrectly interpreted the Thumb constant as `0x5400` because they read only the `movw` half and missed the following `movt #0x5`.

Both constructor and parser form the full 32-bit value:

`movw ..., #0x5400`
`movt ..., #0x5`

Therefore the value is `0x00055400`, not `0x00005400`.

## Constructor 0x24704

At `0x2470c–0x24718`:
- `movw r5,#0x5400`
- `movt r5,#0x5`
- resulting allocation size `r5 = 0x55400` (349,184 bytes).

The constructor allocates exactly 349,184 bytes, clears that entire region, and stores the pointer at global object offset `+0x0c`.

## Parser 0x24754

At `0x2475e–0x24766`:
- `movw r4,#0x5400`
- `movt r4,#0x5`
- resulting copy length `r4 = 0x55400`.

The parser computes the minimum-size predicate from `length - (r4 + 4)`, i.e. requires at least `0x55404` bytes.

At `0x24c84–0x24cae`, it copies:
`asset[4 : 4 + 0x55400] -> backing_buffer[0 : 0x55400]`.

The asset is exactly `0x55404` bytes, so this copies the entire payload after the 4-byte header. No 0x50000-byte tail is left behind.

## Consequence for sign2

The sign2 state machine `0x24d98` reads from this same global object's backing buffer. Its table accesses at offsets such as:
- `0x1200` (`0x25ba8));
- `0x5400` (`0x25dd6));
- `0x35400` (`0x25dc0));
- computed multidimensional offsets using `<< 14`, `<< 10`, and `<< 8` (`0x25b92–0x25ba3`, `0x26bbc–0x26bdc));
- `0x25400` and `0x27400)-range derived locations (`0x26e04–0x26e18)).

These offsets are within the allocated `0x55400)-byte payload. They are table lookups into the copied asset, not out-of-bounds accesses.

## Corrected end-to-end relation

`assets/libwbtable` (0x55404 bytes)
→ constructor allocates 0x55400-byte payload buffer
→ parser copies the entire asset payload after the 4-byte header
→ global object at `0x55a42`
→ sign2 state machine `0x24d98` uses that backing buffer for indexed reads and generated-object construction
→ generated tagged object contributes a 32-byte span to provider adapter `0x2c0f4`.

This is now a confirmed structural dataflow relationship. The exact table indices and transform that produce the final 32-byte span still need to be reconstructed.

## Supersedes

This correction supersedes the size/copy claims in:
- `analysis/sign2-libwbtable-fixed-prefix-parser-2026-12-22.md`;
- `analysis/sign2-libwbtable-asset-reader-crossrefs-2026-12-22.md`;
- `analysis/sign2-libwbtable-getsecpass-separation-2026-12-22.md`;
- `analysis/sign2-libwbtable-global-object-direct-dataflow-correction-2026-12-22.md).

The asset is not a 0x5400-byte prefix plus an ignored tail. The full 0x55400-byte payload is loaded and used by the sign2 state machine.

No runtime execution or signature-vector validation was performed.
