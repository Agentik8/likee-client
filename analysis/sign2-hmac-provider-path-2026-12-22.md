# sign2 digest adapter and HMAC construction — 2026-12-22

## Corrected call-graph interpretation

The sign2 core at `0x238cc–0x2390e` selects provider-table entry 4, then calls `0x2c0f4`. The latter is an adapter around a digest-provider descriptor. The descriptor pointer is passed as the first word of a stack-local adapter structure to `0x2bf44`.

The earlier shorthand that the adapter's `+0x14` method is simply the digest update call was incomplete. The full sequence in `0x2bf44` shows a higher-level keyed-digest construction.

## HMAC evidence in 0x2bf44

The routine `0x2bf44` receives:
- `r0`: pointer to a small stack structure whose first word is the digest-provider descriptor;
- `r1`: key/material pointer;
- `r2`: key/material length.

It then:
1. Uses descriptor methods at offsets `+0x10`, `+0x14`, and `+0x18` to initialize/update/finalize digest contexts.
2. Reads digest/block parameters from descriptor fields at `+0x08` and `+0x0c`.
3. Builds a block filled with byte `0x36`.
4. Builds the adjacent block filled with byte `0x5c`.
5. XORs the normalized key material into both blocks.
6. Hashes the inner-pad block and supplied message/material, finalizes the inner digest, then feeds the outer-pad block and inner digest through the provider again.

The paired constants `0x36` and `0x5c`, key XOR, and inner/outer digest passes are the defining HMAC construction (RFC 2104 / RFC 4231 pattern). This is strong direct static evidence that the helper implements HMAC over the selected digest provider.

## What this establishes for sign2

- The sign2 core selects digest-provider table entry 4.
- The adapter invokes a keyed-digest helper that uses HMAC ipad/opad constants.
- The selected digest implementation is in the SHA-384 family based on the provider's method trampolines and context routines mapped in the preceding analysis.
- Therefore, the sign2 path includes an HMAC-SHA-384-family operation.

## What remains unknown

This does not yet recover:
- the exact key bytes and their provenance;
- the exact message bytes passed to the HMAC helper at every call site;
- whether this HMAC result is the final returned `sign2` byte array or an intermediate component in the larger flattened state machine;
- the exact role of the separate `0x2bd3c` segment-accumulator callback.

The `0x2bd3c` callback chain remains distinct from this HMAC helper unless a caller/data-flow edge joins them.

Static ELF/Thumb disassembly only; no runtime validation was performed.
