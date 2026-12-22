# sign2 has two table-driven 0x24d98 derivations before provider calls — 2026-12-22

## Two invocations in the sign2 core

The core `0x234b0` calls the same state machine `0x24d98` twice, but the calls do **not** use the same second argument.

### First derivation: 0x23730

At `0x23704–0x2372a`:
- allocates 0x40 bytes;
- builds a tagged heap-object descriptor at `r5`: tag byte `0x41`, payload length `0x30` (48), data pointer at `r5+8`;
- copies 48 bytes from the local block at `r10`;
- writes a NUL byte at payload offset `0x30`.

The local block at `r10` is part of the stack scratch region zero-initialized by the preceding NEON stores at `0x23600–0x23644`. Depending on a global mode byte, `r10` may select the alternate local block at `lr`; that block is also included in the zero-initialization sequence. No nonzero write to the 48-byte source span is visible before this copy in the current linear path.

The second argument is computed at `0x2372a):
- literal at `0x23830` = `0x00031623`;
- Thumb PC read = `0x2372e`;
- result = `0x54d51`.

Thus `0x23730` calls:
`0x24d98(output=r4, input=0x54d51, descriptor=r5)`.

Address `0x54d51` lies in the ELF `.relro_padding` NOBITS range. Its odd low bit and object initialization/layout are unresolved; do not normalize it or label it as a particular key/config object without further tracing.

After the call, the tagged object at `r4` is decoded at `0x23876–0x238b8`, copied into stack buffer `r8`, and passed to the first provider adapter call at `0x2390e` with its decoded length.

### Second derivation: 0x23ed8

At `0x23e4a–0x23e64`, the core allocates another 0x40-byte block and builds a matching tagged descriptor at `r11`:
- tag byte `0x41`;
- payload length `0x30` (48);
- pointer to a 48-byte copy from the same local `r10` block;
- trailing NUL at payload offset `0x30`.

At `0x23ed0–0x23ed8`, the second argument resolves to `0x55a44):
- literal at `0x24124` = `0x00031b6e`;
- Thumb PC read = `0x23ed6`;
- result = `0x55a44`.

Thus:
`0x24d98(output=r9, input=0x55a44, descriptor=r11)`.

This is the asset-backed `libwbtable` global object. The output object at `r9` is decoded and copied at `0x23fba–0x23ffe`. If its payload length is at least 40 bytes, the core passes the first 32 bytes to the second provider adapter call at `0x2403e`.

## Significance

Both invocations use matching 48-byte tagged descriptor shapes and, on the visible path, copies from the same zero-initialized local source block. However, their second arguments differ:
- first call: `0x54d51`, unresolved object in `.relro_padding`;
- second call: `0x55a44`, parsed `libwbtable` global.

Therefore the calls cannot be described as identical-input invocations. The first generated value feeds a variable-length span in provider call 1; the second generated value contributes a fixed 32-byte span in provider call 2.

## Qualifications

The claim that the source payloads are zero-filled is based on visible stack initialization and the absence of an intervening nonzero write in the inspected core path. The full flattened function has not been symbolically executed, so this is a static-path observation rather than a runtime invariant.

The exact output bytes, first object's layout, selected table indices, and semantic meaning of generated objects remain unresolved. No final signature vector has been reproduced.

Detailed pointer arithmetic: `sign2-top-level-generator-inputs-correction-2026-12-22.md`.
