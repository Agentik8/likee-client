# Superseded: libwbtable fixed-prefix parser interpretation

This report is superseded by [the full-payload-size correction](sign2-libwbtable-full-payload-size-correction-2026-12-22.md).

The earlier claim that parser `0x24754` copied only `0x5400` bytes and left the remaining `0x50000` bytes unused was caused by reading the `movw #0x5400` instruction without the following `movt #0x5`.

The actual 32-bit copy size is `0x55400`. The extracted asset is `0x55404` bytes including its four-byte header, and the parser copies the entire payload after that header:

`asset[4:0x55404] -> backing_buffer[0:0x55400]`.

The correct global object base is `0x55a44`, not `0x55a42`. All previous claims in this report about an unused `0x50000)-byte tail must be disregarded.

For the corrected end-to-end address and parser path, see:
- [global-address reconciliation](sign2-global-address-reconciliation-2026-12-22.md)
- [generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).