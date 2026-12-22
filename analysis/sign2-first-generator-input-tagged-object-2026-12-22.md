# Superseded: alleged sign2 first-generator input object at 0x54d51

This report is invalidated by a little-endian literal correction.

At `0x23722`, the code loads the 32-bit literal at `0x23830`. The actual bytes in the ELF are `16 23 03 00`, which decode as little-endian `0x00032316`, not `0x00031623`. The following Thumb `ADD Rd, PC` at `0x2372a` uses PC `0x2372e`, so the computed pointer is:

```
0x2372e + 0x32316 = 0x55a44
```

Therefore the call at `0x23730` passes the existing asset-backed global object at `0x55a44`. There is no evidence from this call site for an object at `0x54d51`, and the tagged-object/producer analysis in the original version of this report must not be relied upon.

The corrected calculations for all three dispatcher call sites are documented in [sign2 generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).

The generic analysis of helper `0x26fa4` and the tagged representation at object `0x55a44` remains in [dispatcher object full-layout correction](sign2-dispatcher-tagged-input-object-correction-2026-12-22.md).