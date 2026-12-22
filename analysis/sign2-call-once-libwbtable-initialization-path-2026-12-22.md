# sign2 initializes and loads libwbtable through call_once — 2026-12-22

## Direct initialization path from sign2

The sign2 core at `0x234b0` contains a C++ `std::__call_once` call at `0x2369a`.

The arguments are prepared immediately before the call:
- `r0`: once-control object, resolved to `0x55cd6`;
- `r1`: initialization argument held in `r8`;
- `r2`: callback pointer resolved to `0x2463d` (Thumb pointer).

The callback address `0x2463d` is the Thumb entry corresponding to code at `0x2463c`. At `0x2463c`, the code unconditionally branches to `0x24640`.

Function `0x24640` is the Android asset loader:
1. invokes the Android AssetManager helper `0x1487c`;
2. opens the asset named `libwbtable` in buffer mode;
3. obtains the asset begin/end range;
4. calls parser `0x24754` with global object `0x55a42`;
5. closes/releases the asset buffer.

Therefore the sign2 core itself triggers the one-time libwbtable asset initialization through `std::__call_once`. The table is not merely initialized by a separate Java `getSecPass()` call and then incidentally reused.

## Global object identity

Both constructor and sign2 state-machine references resolve to the same global base `0x55a42`:
- constructor `0x246d4` passes `0x55a42` to `0x24704`;
- parser `0x24754` populates that object's `+0x0c` backing pointer;
- sign2 calls `0x24d98` with `r1=0x55a42` at `0x23ed8`.

The global buffer allocation and parser copy size are both `0x55400` bytes (not `0x5400`); the asset's full post-header payload is copied.

## Direct sign2 dataflow

`SignUtil.sign2 JNI (0x12ab0)`
→ sign2 core `0x234b0`
→ `std::__call_once` at `0x2369a`
→ callback `0x2463c`
→ asset loader `0x24640`
→ `assets/libwbtable`
→ parser `0x24754`
→ global object `0x55a42` and 0x55400-byte table buffer
→ sign2 state machine `0x24d98`
→ generated tagged object `r9`
→ 32-byte span at `0x2403e`
→ provider adapter `0x2c0f4`.

This closes the earlier uncertainty about whether sign2 itself initializes the table. The first call to sign2 invokes the one-time asset loader through call_once; subsequent calls reuse the initialized global state.

## Table access evidence inside 0x24d98

After resolving the backing pointer into `r10+0x28`, the state machine performs indexed reads including:
- `base + 0x1200 + index` at `0x25ba8`;
- `base + 0x35400 + index` at `0x25dc0–0x25dc6`;
- `base + 0x5400 + index` at `0x25dd2–0x25ddc`;
- multidimensional offsets using shifts `<<14`, `<<10`, and `<<8` at `0x25b92–0x25ba3` and `0x26bbc–0x26bdc`;
- additional regions based at `0x25400) and `0x27400)-range at `0x26e04–0x26e18`.

These offsets are within the 0x55400-byte backing buffer. The table is actively read by the state machine that produces the object later passed to the provider adapter.

## Remaining work

- Reconstruct the state-machine indices and exact table bytes selected along the sign2 path.
- Recover the exact 32-byte span emitted in the tagged object.
- Resolve the variable-length span passed at `0x2390e` and the separate post-helper update buffer.
- Reproduce the final 40-character signature output and validate against known vectors. No such vector validation has yet been performed.

No runtime instrumentation or signer compatibility validation was performed.
