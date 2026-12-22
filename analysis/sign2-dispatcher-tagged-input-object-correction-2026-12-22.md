# sign2 dispatcher input object and inline block — updated 2026-12-22

## Object identity

The dispatcher `0x24d98` receives the asset-backed global object at `0x55a44`. Calls at `0x23730`, `0x23ed8`, and `0x242ea` all pass this address. The former `0x54d51` claim was a little-endian literal error.

## Call contract at 0x26fa4

The dispatcher saves its incoming `r1` at `[r6+0x34]`. At call sites `0x25648` and `0x25cf8`, it reloads that saved pointer into `r0` and calls `0x26fa4`. Thus the helper receives the same `0x55a44` global object.

The helper reads:
- byte at object +0 as a tag;
- word at +4 as representation metadata;
- word at +8 as an external data pointer if pointer-backed mode is selected.

At `0x27350–0x27370`, it derives the inline flag. For tag `8`, the expression evaluates to 1. At `0x2748c–0x27498`, that flag causes selection of `object+1` instead of the pointer at +8.

## Exact copy window

The selected source is `0x55a45`. State `0x274e8` copies exactly `0x40` bytes from that address into scratch, so the copied interval is `[0x55a45,0x55a85)`. The helper then calls custom-IV transform `0x31948` in place over those 64 bytes.

The parser `0x24754` contains tag-write handlers that assign `8` to the global object. The constructor `0x24704` zeroes object offsets +0..+11 and stores the allocated table-buffer pointer at +0x0c. Parser metadata occupies +1..+5. Therefore the 64-byte copy includes the runtime heap pointer at +12..+15 and extends into adjacent BSS for offsets +16..+63. The exact runtime pointer and any later writes to the adjacent BSS are not known.

This means the 64-byte transform input is not the first 64 bytes of the `libwbtable` asset. The asset is held separately in the backing buffer at object +0x0c and used by table lookups.

Detailed proof and uncertainty: [sign2 inline 64-byte source selection](sign2-inline-64-byte-source-selection-2026-12-22.md).

## Producer path

- Init-array constructor `0x246d4` calls `0x24704(object=0x55a44)`.
- Constructor allocates and clears a `0x55400)-byte backing buffer at object +0x0c.
- sign2's `call_once` callback reaches loader `0x24640`.
- Loader reads `assets/libwbtable` and calls `0x24754(object=0x55a44, asset_begin, asset_length)`.
- Parser copies the complete payload after the four-byte header into the backing allocation.

## Remaining uncertainty

The valid tag-8 selection and source address are statically reconstructed, but the exact runtime parser path, metadata bytes, heap-pointer value, adjacent BSS mutations, custom-IV output, and downstream provider assembly have not been validated dynamically. Do not assign a semantic label such as key or nonce without further evidence.

No runtime execution or signature-vector validation was performed.