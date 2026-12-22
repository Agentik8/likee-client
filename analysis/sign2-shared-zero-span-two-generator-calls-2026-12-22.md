# sign2: shared 48-byte descriptor source across both generator calls — 2026-12-22

## Finding

The two calls to the table-driven generator `0x24d98` in core `0x234b0` construct their 48-byte descriptor payloads from the same local source block.

### First call

At `0x23704–0x2372a`, the core:
- allocates a 0x40-byte descriptor object;
- writes tag `0x41`;
- writes payload length `0x30` (48);
- stores a pointer to a copied 48-byte payload at descriptor offset +8;
- appends a NUL byte at payload offset 0x30.

The 48-byte source is the local block at `r10` (with an alternate local block selected by a global mode byte on another path). The visible initialization sequence at `0x23600–0x23644` zeroes the local block using NEON stores.

The generator call at `0x23730` receives output `r4`, global input object `0x55a42`, and the tagged descriptor.

### Second call

At `0x23e4a–0x23e64`, the core constructs a second descriptor with the same tag, length, and pointer-backed layout. It copies 48 bytes from the same local `r10` source block and appends the same NUL terminator.

The call at `0x23ed8` receives output `r9`, the same global input object `0x55a42`, and the second descriptor.

## Consequence

The two generator invocations are not fed independently assembled 48-byte source arrays in the visible path. Both descriptor payloads originate from one shared 48-byte local block, which is zero-initialized by the observed setup path.

This narrows the likely dataflow:
1. initialize local 48-byte source block(s);
2. copy the selected block into descriptor A;
3. run `0x24d98`;
4. pass generated object A to provider adapter call 1;
5. copy the selected block into descriptor B;
6. run `0x24d98` again against the same global `0x55a42`;
7. pass the first 32 bytes of generated object B to provider adapter call 2, provided its decoded payload length is at least 40.

## Important limits

- Zero initialization is a static-path observation from the visible core instructions. The flattened control flow has not been symbolically executed end-to-end, so intervening writes on an alternate path are not ruled out.
- The two output objects are independently generated. Sharing the same source descriptor payload does not imply identical outputs: the generator may depend on mutable global state, internal counters, or other state.
- The semantic meaning of the 48-byte zero-initialized source block is unknown.
- This does not resolve the internal same-length buffers `[r10+0x44]` and `[r10+0x48]` inside `0x24d98`, nor prove the exact XOR operand values.
- No runtime execution or known-vector validation was performed.

## Next static target

Compare the two invocations' state inputs and outputs, and trace the mutable state read/written by `0x24d98`. In particular, determine whether the generator is stateful across calls and whether the two generated tagged objects differ because of call sequence rather than descriptor contents.
