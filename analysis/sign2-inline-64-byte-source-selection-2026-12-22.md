# sign2: exact inline-source selection at 0x26fa4 — static reconstruction, 2026-12-22

## Summary

The call sites at dispatcher addresses `0x25648` and `0x25cf8` pass the original dispatcher input object to `0x26fa4`. In the principal calls, that object pointer is the asset-backed global `0x55a44`.

The helper's inline-versus-pointer decision can be reduced from the instructions. When the parser has assigned tag byte `8` to the object, the helper selects **`object + 1`**, not the pointer at `object + 8`. It then copies exactly 64 bytes from that address into scratch and invokes custom-IV transform `0x31948` in place.

This narrows the source address to `0x55a45` for the global object. It does not yet yield a complete runtime byte vector because the 64-byte range crosses the object's fields, including its dynamically allocated backing-buffer pointer at `0x55a50`.

## Call-site proof

Dispatcher `0x24d98` stores its incoming `r1` at `[r6 + 0x34]` near `0x24de8`. The two relevant states later load that saved pointer into `r0`:
- `0x25640–0x2564a`: `ldr r0, [r6,#0x34]`; `bl 0x26fa4`.
- `0x25cee–0x25cf8`: same saved pointer; `bl 0x26fa4`.

At the principal sign2 call sites, the dispatcher receives `r1=0x55a44`. Therefore the object passed as `r0` to `0x26fa4` is `0x55a44`.

## Inline-selection calculation

At `0x27350–0x27370`, the helper loads the tag byte and calculates:

```
v = tag & (tag XOR 0xfe)
inline_flag = CLZ(v) >> 5
```

For tag `0x08`:
- `0x08 XOR 0xfe = 0xf6`;
- `0x08 AND 0xf6 = 0`;
- `CLZ(0) = 32`;
- `32 >> 5 = 1`.

The resulting nonzero flag is stored at local `[r7-0x71]` (the stack byte later read at `0x2748e`). At `0x2748c–0x27498`, the helper first loads `[object+8]`, then conditionally replaces it with `object+1` when this flag is nonzero. Thus tag `8` selects `object+1`.

The parser has two visible state handlers that write tag `8` to the global object:
- `0x2495e`: writes `8` to `[r10]`;
- `0x24c92`: writes `8` to `[r10]`.

No other store to the parser's object tag was found in the `0x24754–0x24d98` function body. The helper call follows parser initialization in the sign2 call path. The exact runtime parser branch sequence has not been executed, so tag `8` is the statically identified valid representation state, not a dynamically sampled value.

## Exact 64-byte source range

For object base `0x55a44`, inline source `object+1` is `0x55a45`. The helper copies 64 bytes, so the source interval is:

```
[0x55a45, 0x55a85)
```

The constructor at `0x24704` initializes the object:
- offsets `+0..+7) to zero using `strd` at `0x24718`;
- offset `+8..+11) to zero at `0x2471c`;
- allocates a `0x55400)-byte table buffer and stores its pointer at offset `+0x0c) at `0x2472c`.

The parser's tag-8 handlers write metadata into offsets `+0..+5`; the parser's backing-buffer pointer remains at `+0x0c). Consequently the 64-byte inline copy includes:
- parser-populated metadata at offsets `+1..+4`;
- zero-initialized bytes at offsets `+5..+11), except for any later unobserved writes;
- the runtime heap pointer at offsets `+12..+15`;
- adjacent BSS bytes at offsets `+16..+63`.

The ELF places `0x55a44` in `.bss` (section starts at `0x55908`); the source range extends through `0x55a84`. NOBITS storage is zero-initialized by the loader, but this alone does not prove that no runtime code mutates the adjacent bytes before the transform.

## Copy and transform proof

The selected source pointer is saved at `[r7-0x5c]` at `0x27498`. State `0x274e8` calls `__memcpy_chk` with:
- destination: local scratch `[r7-0x78]`;
- source: selected pointer `[r7-0x5c]`;
- length: `0x40` (64).

State `0x274a6` then calls `0x31948` with scratch as both input and output, length `0x40), selector `0`. The second branch at `0x27126` has the same 64-byte in-place call shape.

## Important implications and unresolved points

1. The source is not the first 64 bytes of the `libwbtable` payload. It is the 64-byte memory window beginning at the global object's tag byte + 1.
2. That window includes the heap pointer stored at global offset `+0x0c`. Its runtime value is not available from static ELF analysis.
3. The bytes at offsets `+16..+63` are in adjacent BSS and are zero on initial load, but runtime writes have not been comprehensively ruled out.
4. A complete deterministic 64-byte test vector cannot yet be asserted. If the pointer bytes are genuinely included in the hash input, the resulting transform may depend on the process allocation address; this is a consequence to test, not yet a confirmed protocol property.
5. The custom-IV output is not yet traced all the way to the final provider's 128-byte working block or the final 40-hex signature.

No runtime execution, memory sampling, or signature-vector validation was performed.
