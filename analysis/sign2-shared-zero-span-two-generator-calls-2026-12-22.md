# sign2: shared 48-byte descriptor source across both generator calls — 2026-12-22

## Finding

The two calls to table-driven generator `0x24d98` in core `0x234b0` construct their 48-byte descriptor payloads from the same local source block on the visible path. Their **second arguments are different**, however.

### First call at 0x23730

The core builds a pointer-backed tagged descriptor:
- tag `0x41`;
- payload length `0x30` (48);
- pointer to a copied 48-byte payload at descriptor offset +8;
- NUL terminator at payload offset 0x30.

The 48-byte source is the local block at `r10` (with an alternate local block selected by a global mode byte on another path). The visible initialization sequence at `0x23600–0x23644` zeroes the local block using NEON stores.

The generator's second argument is `0x54d51), computed at `0x2372a` from literal `0x00031623` at `0x23830`. This address lies in the ELF `.relro_padding` NOBITS range; its object layout and initialization are unresolved.

### Second call at 0x23ed8

The core constructs a second descriptor with the same tag, length, and pointer-backed layout. It copies 48 bytes from the same local `r10` source block and appends the same NUL terminator.

The generator's second argument is `0x55a44), computed at `0x23ed2` from literal `0x00031b6e` at `0x24124`. This is the asset-backed `libwbtable` global object populated by parser `0x24754`.

## Consequence

The two descriptor payloads originate from one shared 48-byte local block in the visible path, but the generator calls do not have identical argument sets:
1. initialize local 48-byte source block(s);
2. copy the selected block into descriptor A;
3. run `0x24d98` with second argument `0x54d51`;
4. pass generated object A to provider adapter call 1;
5. copy the selected block into descriptor B;
6. run `0x24d98` with second argument `0x55a44`;
7. pass the first 32 bytes of generated object B to provider adapter call 2, provided its decoded payload length is at least 40.

Sharing the descriptor payload does not imply identical outputs. The second argument is different, and additional mutable state may also affect the generator.

## Important limits

- Zero initialization is a static-path observation; alternate flattened paths have not been fully symbolically executed.
- The semantic meaning of the 48-byte source block is unknown.
- The first-call object at `0x54d51` has not been resolved.
- No runtime execution or known-vector validation was performed.

Detailed call-site arithmetic: `sign2-top-level-generator-inputs-correction-2026-12-22.md`.
