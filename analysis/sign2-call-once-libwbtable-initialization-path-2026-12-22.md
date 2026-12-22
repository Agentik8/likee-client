# sign2 initializes and loads libwbtable through call_once — 2026-12-22

## Direct initialization path from sign2

The sign2 core at `0x234b0` contains a C++ `std::__call_once` call at `0x2369a`.

The callback pointer is resolved to Thumb address `0x2463d), whose code entry at `0x2463c` branches to asset loader `0x24640`. The once-control and initialization argument are prepared immediately before the call; their exact addresses are separate from the table object discussed below.

Function `0x24640`:
1. invokes Android AssetManager helper `0x1487c`;
2. opens asset `libwbtable` in buffer mode;
3. obtains the asset begin/end range;
4. calls parser `0x24754` with global object `0x55a44`;
5. closes/releases the asset buffer.

Thus sign2 itself triggers one-time libwbtable asset initialization through `std::__call_once`.

## Global object identity: corrected

The global object base is `0x55a44`, not `0x55a42`. The earlier two-byte discrepancy came from incorrectly aligning the PC read by 16-bit Thumb high-register `ADD Rd, PC` instructions.

Independent raw calculations:
- constructor: `0x246da` reads PC=`0x246de`; literal `0x31366`; result `0x55a44`; passed to `0x24704`;
- parser: `0x2465c` reads PC=`0x24660`; literal `0x313e4`; result `0x55a44`; passed to `0x24754`;
- sign2 generator call: `0x23ed2` reads PC=`0x23ed6`; literal `0x31b6e`; result `0x55a44`; passed to `0x24d98` at `0x23ed8`;
- second dispatcher call: `0x242e4` reads PC=`0x242e8`; literal `0x3175c`; result `0x55a44`; passed to `0x24d98` at `0x242ea`.

Constructor `0x24704` and parser `0x24754` therefore operate on the same object and same backing-pointer slot at `0x55a50). The allocation and payload copy sizes are `0x55400` bytes.

## Direct sign2 dataflow

`SignUtil.sign2 JNI (0x12ab0)`
→ sign2 core `0x234b0`
→ `std::__call_once` at `0x2369a`
→ callback `0x2463c`
→ asset loader `0x24640`
→ `assets/libwbtable`
→ parser `0x24754`
→ global object `0x55a44` and 0x55400-byte table buffer
→ sign2 state machine `0x24d98`
→ generated tagged object `r9`
→ 32-byte span at `0x2403e`
→ provider adapter `0x2c0f4`.

## Table access evidence inside 0x24d98

The state machine uses the backing payload through local state, including:
- lookup at payload offset `0x1200);
- three-stage tables at offsets `0x25400`, `0x35400`, and `0x45400`;
- multidimensional offsets using shifts `<<14`, `<<10`, and `<<8`;
- additional regions within the `0x55400)-byte payload.

The state machine actively reads the asset-backed payload while generating the tagged object passed to the provider adapter.

## Remaining work

- Reconstruct state-machine indices and exact table bytes selected along the sign2 path.
- Recover the exact 32-byte span emitted in the tagged object.
- Resolve the variable-length span passed at `0x2390e` and separate post-helper update buffer.
- Reproduce the final 40-character signature output and validate against a known vector. No such validation has yet been performed.

No runtime instrumentation or signer compatibility validation was performed.
