# sign2 tagged input block to custom-IV transform — updated 2026-12-22

## Confirmed data path inside 0x26fa4

Dispatcher branches at `0x25648` and `0x25cf8` pass the saved input pointer to `0x26fa4`. For the principal sign2 calls this pointer is the asset-backed global `0x55a44`.

Inside the helper:
1. It reads the tag byte at object `+0` and representation metadata at `+4`.
2. It computes an inline-selection flag at `0x27350–0x27370`.
3. For tag `0x08`, the expression `CLZ(tag & (tag XOR 0xfe)) >> 5` evaluates to 1.
4. At `0x2748c–0x27498`, the nonzero flag selects `object+1` instead of the external pointer at object `+8`.
5. It copies exactly 64 bytes from that source into local scratch at `0x274e8`.
6. It calls `0x31948` with scratch as input and output, length `0x40), selector 0, at `0x274b0`.

The parser `0x24754` has two visible state handlers that write tag `8` to the global object (`0x2495e` and `0x24c92`). The helper call follows parser initialization in the sign2 path. No runtime execution has sampled the final tag or branch.

## Exact source address and memory composition

For the valid tag-8 representation, the selected source is `0x55a45` and the copied interval is `[0x55a45,0x55a85)`.

The object constructor `0x24704` zeroes offsets +0..+11, allocates a `0x55400)-byte table buffer, and stores its pointer at offset +0x0c (`0x55a50`). The parser writes tag and metadata at offsets +0..+5. Thus the copied 64-byte interval includes:
- parser metadata at offsets +1..+4;
- zero-initialized bytes at +5..+11 (subject to any later writes);
- the runtime allocation pointer at +12..+15;
- adjacent BSS at +16..+63.

The source is therefore not the first 64 bytes of the `libwbtable` payload. It is a 64-byte memory window beginning one byte into the global object. The heap pointer's runtime value and any writes to adjacent BSS are unknown, so a complete 64-byte vector is not yet available.

Detailed instruction arithmetic and limits: [sign2 inline 64-byte source selection](sign2-inline-64-byte-source-selection-2026-12-22.md).

## Producer boundary

The global object `0x55a44` is initialized by constructor `0x24704`; sign2's `call_once` callback loads `assets/libwbtable` and parser `0x24754` fills its `+0x0c) backing allocation with the full `0x55400)-byte payload. The table-backed state machine also reads this backing buffer.

## What this establishes

- The dispatcher object is the same asset-backed global `0x55a44`.
- Tag `8` selects inline source at `object+1`.
- Exactly 64 bytes from `[0x55a45,0x55a85)` are copied and transformed by custom-IV variant 0.
- The table payload is a separate backing allocation at object offset +0x0c.

## What remains unresolved

- Exact runtime parser branch and metadata bytes at +1..+5.
- Runtime heap pointer value at +0x0c and any mutations to adjacent BSS.
- Byte-for-byte relationship between this transformed block and the provider's 128-byte working block.
- Complete final 40-hex sign2 output.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or signature-vector validation.