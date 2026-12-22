# sign2 global-address overlap audit: 0x55a42 versus 0x55a44 — 2026-12-22

## Finding

The current analysis notes assign two different object identities to addresses that overlap:

- the table-backed object passed to `0x24d98` is reported at base `0x55a42`;
- the tagged object passed to `0x24d98` / consumed by `0x26fa4` is reported at `0x55a44`.

Numerically, `0x55a44 = 0x55a42 + 2`. These cannot be treated as independent, non-overlapping global objects without additional evidence about the actual pointer values and structure layout.

This matters because the notes also assign a backing-buffer pointer at object offset `+0x0c` to each object. If both bases are accurate, those fields refer to different absolute addresses (`0x55a4e` and `0x55a50`) inside a region only two bytes apart. A constructor/parser description for one object cannot be transferred to the other merely because their addresses are close.

## Conflicting address derivations in the current notes

The notes contain incompatible Thumb PC-relative calculations:
- one derivation resolves a literal to `0x55a42` for the table object;
- another resolves a literal to `0x55a44` for the tagged object and asset parser;
- a third note claims the same constructor initializes `0x55a44`, while the table-object note attributes that constructor to `0x55a42`.

At least one of the recorded instruction addresses, aligned-PC assumptions, literal locations, or object-base interpretations is wrong. The disagreement cannot be settled by choosing the more recent prose report.

## What remains reliable

The following call-site facts can be retained provisionally, but the object identity must remain unresolved until the raw instructions are rechecked:
- the sign2 core has a table-generator call at `0x23ed8`;
- the generator consumes a global pointer and a tagged descriptor;
- a separate helper `0x26fa4` selects inline or pointer-backed bytes from a tagged representation and applies the custom-IV 64-byte transform;
- the asset loader calls parser `0x24754`;
- the current notes do not yet provide a single internally consistent pointer arithmetic proof connecting all these roles.

## Required resolution procedure

Re-open the original ELF/disassembly and for each relevant PC-relative instruction record:
1. exact instruction address and width;
2. architectural Thumb PC value (`Align(address + 4, 4)` where applicable);
3. literal-pool address and raw 32-bit value;
4. add/subtract operation and destination register;
5. resulting pointer as observed at the actual call instruction;
6. the exact register passed as the object argument.

Then compare the resulting absolute addresses and object field offsets. Also recheck the constructor's `r0` at entry to `0x24704` and parser's `r0` at entry to `0x24754`. Do not infer identity from comments or previously transcribed arithmetic.

## Status

This is a consistency correction, not a new algorithm recovery. Until the raw address arithmetic is reconciled, claims that the table payload object and the custom-IV tagged object are either the same object or separate globals should be treated as unresolved. No runtime execution or signature-vector validation was performed.
