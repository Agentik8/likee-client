# sign2 has two table-driven 0x24d98 derivations before provider calls — 2026-12-22

## Two invocations in the sign2 core

The core `0x234b0` calls the same state machine `0x24d98` twice before/around its two provider-adapter invocations.

### First derivation: 0x23730

At `0x23704–0x2372a`:
- allocates 0x40 bytes;
- builds a tagged heap-object descriptor at `r5`: tag byte `0x41`, payload length `0x30` (48), data pointer at `r5+8`;
- copies 48 bytes from the local block at `r10`;
- writes a NUL byte at payload offset `0x30`.

The local block at `r10` is part of the stack scratch region zero-initialized by the preceding NEON stores at `0x23600–0x23644`. Depending on a global mode byte, `r10) may select the alternate local block at `lr`; that block is also included in the zero-initialization sequence. No nonzero write to the 48-byte source span is visible before this copy in the current linear path.

At `0x2372a`, the PC-relative literal resolves to `0x55a42), and `0x23730` calls:
`0x24d98(output=r4, input=0x55a42, descriptor=r5)`.

After the call, the tagged object at `r4` is decoded at `0x23876–0x238b8`, copied into stack buffer `r8`, and passed to the first provider adapter call at `0x2390e` with its decoded length.

### Second derivation: 0x23ed8

At `0x23e4a–0x23e64`, the core allocates another 0x40-byte block and builds a matching tagged descriptor at `r11`:
- tag byte `0x41`;
- payload length `0x30` (48);
- pointer to a 48-byte copy from the same local `r10` block;
- trailing NUL at payload offset `0x30`.

At `0x23ed0–0x23ed8`, the PC-relative pointer again resolves to `0x55a42), then:
`0x24d98(output=r9, input=0x55a42, descriptor=r11)`.

The output object at `r9) is decoded and copied at `0x23fba–0x23ffe). If its payload length is at least 40 bytes, the core passes the first 32 bytes to the second provider adapter call at `0x2403e`.

## Significance

Both generated values are table-driven outputs of `0x24d98) using the same globally initialized `libwbtable` object. The first generated value feeds the variable-length span in the first provider call; the second generated value contributes the fixed 32-byte span in the second provider call.

This provides a more precise high-level recipe:
1. sign2 ensures the global table is initialized by call_once;
2. it runs the table-driven generator twice with 48-byte tagged zero-block descriptors;
3. it passes the first generated object into the first provider adapter;
4. it passes a 32-byte prefix of the second generated object into the second provider adapter;
5. the second adapter performs a separate provider update and finalization.

## Qualifications

The claim that the source payloads are zero-filled is based on the visible stack initialization and the absence of an intervening nonzero write in the inspected core path. The full control-flow-flattened function has not yet been symbolically executed, so this should be treated as a strong static-path observation rather than a runtime-confirmed invariant.

The exact output bytes from `0x24d98`, the selected table indices, and the semantic meaning of the generated objects remain unresolved. No final signature vector has been reproduced.
