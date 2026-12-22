# Superseded: sign2 global-address overlap hypothesis — 2026-12-22

This note's proposed conflict between `0x55a42` and `0x55a44` was incorrect. The raw Thumb instructions have now been rechecked.

The constructor, asset parser, and sign2 dispatcher references all resolve to one object at `0x55a44`. The earlier `0x55a42` result came from incorrectly applying word-alignment to the PC read by 16-bit Thumb high-register `ADD Rd, PC` instructions.

See the corrected instruction-by-instruction calculations and dataflow in:

- [sign2 global-address reconciliation](sign2-global-address-reconciliation-2026-12-22.md)
- [corrected libwbtable global-object dataflow](sign2-libwbtable-global-object-direct-dataflow-correction-2026-12-22.md)
- [corrected call_once initialization path](sign2-call-once-libwbtable-initialization-path-2026-12-22.md)

The object pointer slot is consistently `0x55a44 + 0x0c = 0x55a50). There is no two-byte object overlap established by these call sites. No runtime execution or signature-vector validation was performed.
