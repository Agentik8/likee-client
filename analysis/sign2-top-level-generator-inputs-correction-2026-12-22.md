# sign2 top-level generator calls: corrected second-argument provenance — 2026-12-22

## Critical correction

The two top-level calls to `0x24d98` do **not** pass the same second argument.

The first call at `0x23730` passes a PC-relative address derived from literal `0x00031623` at `0x23830`. The second call at `0x23ed8` passes `0x55a44`, the asset-backed `libwbtable` global object.

The previous report `sign2-two-call-statefulness-proof-boundary-2026-12-22.md` incorrectly stated that both calls pass `0x55a42`. That claim is withdrawn.

## First call at 0x23730

Raw instructions:
- `0x23722: ldr r1, [pc, #0x10c]` loads the word at `0x23830`;
- raw bytes at `0x23830`: `23 16 03 00` = `0x00031623`;
- `0x2372a: add r1, pc`;
- Thumb PC read for this high-register ADD is `0x2372e`;
- computed address: `0x2372e + 0x31623 = 0x54d51`;
- `0x23730: bl 0x24d98`, with `r0=r4`, `r1=0x54d51`, `r2=r5`.

The descriptor in `r5` is prepared immediately before the call:
- tag byte `0x41` at offset +0;
- length `0x30` (48) at offset +4;
- pointer at offset +8 to the copied 48-byte local span.

Address `0x54d51` lies inside the ELF `.relro_padding` NOBITS range `[0x548ac, 0x55000)`. Its odd low bit and exact runtime object interpretation are not resolved here; do not silently normalize it to `0x54d50` or label it as a particular key/config object without tracing its use and initialization.

## Second call at 0x23ed8

Raw instructions:
- `0x23ed0: ldr r1, [pc, #0x250]` loads the word at `0x24124`;
- raw bytes at `0x24124`: `6e 1b 03 00` = `0x00031b6e`;
- `0x23ed2: add r1, pc`;
- Thumb PC read is `0x23ed6`;
- computed address: `0x23ed6 + 0x31b6e = 0x55a44`;
- `0x23ed8: bl 0x24d98`, with `r0=r9`, `r1=0x55a44`, `r2=r11).

The descriptor in `r11` is also prepared as tag `0x41`, length `0x30` (48), with a pointer to a copied 48-byte local span. The second call therefore shares the same descriptor shape and visible local source span, but it does not share the same second argument as the first call.

## What this changes

1. The two top-level generator invocations have different second arguments: `0x54d51` and `0x55a44`.
2. The second call's input object is the asset-backed `libwbtable` global object, initialized by the constructor/parser path.
3. The first call's input points into `.relro_padding`; its object layout, initialization, and semantic role remain unresolved.
4. The claim that the two calls are identical-input invocations is invalid.
5. The previous equality/statefulness discussion must be reframed as a comparison of two distinct generator inputs. Output equality or inequality is still not established.

## Next target

Resolve the first-call object at `0x54d51`:
- inspect all ELF relocations and constructor references that can initialize the `.relro_padding` address range;
- map the exact bytes/fields read from `0x54d51` by dispatcher `0x24d98`;
- determine whether the low-bit tag is meaningful and whether the pointer is an inline/compact representation;
- compare the first and second descriptors' full 48-byte payload provenance.

The corrected global object base `0x55a44` is documented in `sign2-global-address-reconciliation-2026-12-22.md`. This report is static instruction analysis only; no runtime execution or signature-vector validation was performed.
