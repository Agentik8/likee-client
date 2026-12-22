# Correction: libwbtable global object is directly consumed by sign2 — 2026-12-22

## Address correction

An earlier note placed the global object at `0x55a44`. Recalculation of the Thumb PC-relative address arithmetic shows the actual object base is `0x55a42`.

Both independent references resolve to the same address:

1. Constructor `0x246d4`:
   - literal at `0x246f8` contains `0x00031366`;
   - the `add r4, pc` at `0x246da` uses aligned PC `0x246dc`;
   - `0x246dc + 0x31366 = 0x55a42`;
   - this pointer is passed to constructor `0x24704`, which clears fields and allocates the 0x5400-byte backing buffer at object offset `+0x0c).

2. sign2 core `0x234b0`:
   - at `0x23ed0`, literal `0x00031b6e` is loaded from `0x24124`;
   - the `add r1, pc` at `0x23ed2` uses aligned PC `0x23ed4`;
   - `0x23ed4 + 0x31b6e = 0x55a42`;
   - this exact pointer is passed as `r1` to `0x24d98` at `0x23ed8`.

The same global object is therefore constructed by `0x24704`, populated by asset parser `0x24754`, and subsequently passed into the sign2 core's state machine `0x24d98`.

## Confirmed dataflow

`assets/libwbtable`
→ Android AssetManager loader `0x1487c`
→ parser `0x24754(global=0x55a42, begin, length)`
→ global object backing buffer at `0x55a42 + 0x0c`
→ sign2 core call `0x24d98(output=r9, input=0x55a42, descriptor=r11)`
→ generated tagged object at `r9`
→ 32-byte prefix copied to local buffer at `0x23fba–0x2403e`
→ provider adapter `0x2c0f4` with span length `0x20`.

This is a real pointer/dataflow connection. It supersedes the earlier conclusion that the `getSecPass` asset path was separate from sign2.

## Remaining qualification

The call `0x24d98` is a flattened state machine. The pointer equality proves that it receives the exact global object populated by the `libwbtable` parser, but a full field-level trace through all relevant state transitions is still required to prove which backing-buffer offsets contribute to the generated 32-byte prefix.

The exact global object begins at `0x55a42`; references to `0x55a44` in previous notes were off by two bytes and should be treated as superseded.

## Next targets

1. Trace the relevant `0x24d98` states and reads from object offsets `+0`, `+4`, `+8`, and `+0x0c`.
2. Recover the exact 32 bytes emitted into the tagged object at `r9`, including whether any table lookup or transform is applied.
3. Tie those bytes to the first adapter's variable span and second-stage provider update.
4. Only after that, determine whether the asset tail is used elsewhere or is unrelated to the sign2 path.

No runtime execution or signature-vector validation was performed.
