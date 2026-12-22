# sign2 core: provider-adapter call sites and asset-path separation — 2026-12-22

## Function boundary

The JNI wrapper `Java_sg_bigo_sdk_exchangekey_SignUtil_sign2` at `0x12ab0` dispatches into native core `0x234b0`.

The large routine beginning at `0x24128` is separate: the JNI `getSecPass` wrapper at `0x12cd0` calls it directly at `0x12cf2`. The `libwbtable` asset loader is embedded in this `getSecPass` routine, not in the sign2 core.

This corrects the earlier working assumption that the asset necessarily supplies sign2 key material.

## Provider adapter calls inside sign2 core

The sign2 core contains direct calls to adapter `0x2c0f4`, including:

### Call site 0x2390e

Immediately before the call:
- `r1 = r8` (span pointer);
- `r2 = r5` (span length);
- `r3` and two stack arguments are populated from local context fields;
- `r0` is the adapter/provider object.

The span's semantic role is not yet resolved.

### Call site 0x2403e

Immediately before the call:
- `r1 = r4` (span pointer);
- `r2 = 0x20` (32-byte span);
- `r3` points to a local output/context field;
- stack arguments include a local context pointer and `r8+8`.

The 32-byte span is confirmed by the call-site constant; its content and semantic label remain unknown.

## Adapter behavior

At `0x2c0f4`:
1. It receives a provider/interface object and the span arguments.
2. It invokes the provider object's method at offset `+0x20` to create/init a digest context.
3. It allocates a two-block working buffer using the provider block-size field.
4. It calls `0x2bf44` with the supplied span pointer and length.
5. On success it invokes the provider method at offset `+0x14` with a further caller-supplied pointer/length.
6. It then invokes finalization helper `0x2c068`.

The `0x2bf44` helper has an HMAC-shaped inner/outer-pad construction, but the same supplied span is used in the pad derivation and inner update. Do not describe this as standard HMAC with independently established key and message inputs.

## Current conclusion

The provider adapter and keyed-digest helper are on the sign2 core path. The `libwbtable` asset parser is on the separate `getSecPass` path. No direct pointer/dataflow edge has been demonstrated from the asset's 0x5400-byte prefix to either sign2 adapter span or the provider's final 128-byte block.

The next useful target is to resolve the provenance and exact bytes of the two spans passed at `0x2390e` and `0x2403e`, then connect them to the provider finalization sequence and the 40-hex-character output.

No runtime signer vectors or compatibility validation were performed.
