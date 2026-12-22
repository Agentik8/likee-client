# sign2: shared 48-byte descriptor source and common global object — 2026-12-22

## Finding

The two principal calls to generator `0x24d98` in core `0x234b0` construct their 48-byte descriptor payloads from the same local source block on the visible path. They also pass the same second argument: global object `0x55a44`.

### First call at 0x23730

- The core builds a pointer-backed tagged descriptor with tag `0x41), payload length `0x30` (48), a pointer to the copied payload at descriptor offset +8, and a NUL terminator at payload offset 0x30.
- The visible source block at `r10` is zero-initialized by NEON stores at `0x23600–0x23644` on the analyzed path.
- At `0x23722), the literal at `0x23830) has raw bytes `16 23 03 00` = little-endian `0x00032316`.
- The ADD at `0x2372a) uses Thumb PC `0x2372e`, producing `0x55a44`.
- The call at `0x23730) therefore passes `r1=0x55a44`.

### Second call at 0x23ed8

- The core builds a second descriptor with the same tag/length/pointer-backed layout and copies 48 bytes from the same visible local `r10) source block.
- The literal at `0x24124) is `0x00031b6e); the ADD at `0x23ed2) uses PC `0x23ed6), producing `0x55a44`.
- The call at `0x23ed8) also passes `r1=0x55a44`.

## Consequence

Both principal calls have the same visible descriptor source and the same global second argument. The global is initialized by constructor `0x24704) and populated from `assets/libwbtable` through the `call_once` path and parser `0x24754`.

A further branch call at `0x242ea) also passes `0x55a44`; its literal calculation is included in the global-address correction report.

## Statefulness boundary

This establishes matching static input provenance for the descriptor source and table-object pointer. It does not prove equal generated outputs. The flattened state machine may depend on call-specific counters, local state, or branch conditions; no byte-for-byte output comparison or runtime vector has been performed.

The earlier statement that the two calls used different second arguments was caused by the endianness error documented in [sign2 generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).