# sign2 initializes and loads libwbtable through call_once — corrected 2026-12-22

## Direct initialization path from sign2

The sign2 core at `0x234b0` contains a C++ `std::__call_once` call at `0x2369a`.

The callback pointer resolves to Thumb address `0x2463d`, whose code entry at `0x2463c` branches to asset loader `0x24640`. The once-control and initialization argument are prepared immediately before the call.

Function `0x24640`:
1. invokes Android AssetManager helper `0x1487c`;
2. opens asset `libwbtable` in buffer mode;
3. obtains the asset begin/end range;
4. calls parser `0x24754` with global object `0x55a44`;
5. closes/releases the asset buffer.

Thus sign2 itself triggers one-time `libwbtable` asset initialization through `std::__call_once`.

## Global object identity and all relevant call sites

The global object base is `0x55a44), not `0x55a42`. The Thumb high-register `ADD Rd, PC` instructions use the instruction address + 4, not a word-aligned PC. Direct raw literal calculations show that constructor, parser, and all three dispatcher call sites resolve to the same object.

- Constructor: `0x246da` reads PC `0x246de`; literal `0x31366`; result `0x55a44`; passed to `0x24704`.
- Parser: `0x2465c` reads PC `0x24660`; literal `0x313e4`; result `0x55a44`; passed to `0x24754`.
- Dispatcher call at `0x23730`: literal bytes at `0x23830` are `16 23 03 00` = little-endian `0x32316`; PC at ADD `0x2372a` is `0x2372e`; result `0x55a44`.
- Dispatcher call at `0x23ed8`: literal `0x31b6e`; PC `0x23ed6`; result `0x55a44`.
- Dispatcher call at `0x242ea`: literal `0x3175c`; PC `0x242e8`; result `0x55a44`.

The former first-call result `0x54d51` was an endianness error: the first literal's bytes had been reversed in the earlier report.

Constructor `0x24704` and parser `0x24754` operate on the same object and backing-pointer slot at `0x55a50). Allocation and payload copy sizes are `0x55400) bytes.

## Direct sign2 dataflow

`SignUtil.sign2 JNI (0x12ab0)`
→ sign2 core `0x234b0`
→ `std::__call_once` at `0x2369a`
→ callback `0x2463c`
→ asset loader `0x24640`
→ `assets/libwbtable`
→ parser `0x24754`
→ global object `0x55a44` and `0x55400)-byte table buffer
→ sign2 state machine `0x24d98`
→ generated tagged object(s)
→ provider adapter `0x2c0f4).

## Table access evidence inside 0x24d98

The state machine uses the backing payload through local state, including:
- lookup at payload offset `0x1200`;
- three-stage tables at offsets `0x25400`, `0x35400`, and `0x45400`;
- multidimensional offsets using shifts `<<14`, `<<10`, and `<<8`;
- additional regions within the `0x55400)-byte payload.

## Remaining work

- Reconstruct active parser representation/tag and exact selected 64-byte block.
- Reconstruct state-machine indices and exact table bytes selected along the sign2 path.
- Recover the exact 32-byte span emitted in the generated tagged object.
- Resolve the variable-length span passed at `0x2390e` and separate post-helper update buffer.
- Reproduce the final 40-character signature output and validate against a known vector.

No runtime instrumentation or signer compatibility validation was performed.