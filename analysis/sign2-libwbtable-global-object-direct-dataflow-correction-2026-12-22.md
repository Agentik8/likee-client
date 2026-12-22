# Correction: libwbtable global object is directly consumed by sign2 — 2026-12-22

## Address correction

The global object base is `0x55a44`, not `0x55a42`. The previous `0x55a42` derivation incorrectly rounded the PC read by a 16-bit Thumb high-register `ADD Rd, PC`. For these instructions the PC value is the current instruction address + 4, without word alignment.

The raw instruction/literal calculations are:
1. Constructor `0x246da: add r4, pc`: PC=`0x246de`; literal at `0x246f8` is `0x00031366`; result `0x246de + 0x31366 = 0x55a44`. This pointer is passed to `0x24704`.
2. Asset loader `0x2465c: add r0, pc`: PC=`0x24660`; literal at `0x24698` is `0x000313e4`; result `0x55a44`. This pointer is passed to `0x24754`.
3. sign2 core `0x23ed2: add r1, pc`: PC=`0x23ed6`; literal at `0x24124` is `0x00031b6e`; result `0x55a44`. This pointer is passed to `0x24d98` at `0x23ed8`.
4. Dispatcher call `0x242e4: add r1, pc`: PC=`0x242e8`; literal at `0x24634` is `0x0003175c`; result `0x55a44`. This pointer is passed to `0x24d98` at `0x242ea`.

## Confirmed dataflow

`assets/libwbtable`
→ Android AssetManager loader `0x1487c`
→ parser `0x24754(global=0x55a44, begin, length)`
→ global object backing buffer at `0x55a44 + 0x0c`
→ sign2 core call `0x24d98(output=r9, input=0x55a44, descriptor=r11)`
→ generated tagged object at `r9`
→ 32-byte prefix copied to local buffer at `0x23fba–0x2403e`
→ provider adapter `0x2c0f4` with span length `0x20`.

Constructor `0x24704` zeroes object offsets `+0`, `+4`, and `+8`, allocates `0x55400` bytes, clears the allocation, and stores its pointer at `+0x0c`. Parser `0x24754` receives the same base and uses the same pointer slot at absolute address `0x55a50`.

## Remaining qualification

Pointer identity proves that the dispatcher receives the exact global object populated by the `libwbtable` parser. A complete field-level trace through all relevant state transitions is still required to prove which backing-buffer offsets contribute to the generated 32-byte prefix.

This correction supersedes the earlier `0x55a42` object-base claim. The matching detailed arithmetic is in `sign2-global-address-reconciliation-2026-12-22.md`.

No runtime execution or signature-vector validation was performed.
