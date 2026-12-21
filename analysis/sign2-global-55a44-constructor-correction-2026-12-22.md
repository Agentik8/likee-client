# Correction: init-array constructor owns sign2 global at 0x55a44 — 2026-12-22

## Address calculation

The `.init_array` entry at `0x246d5` enters constructor code at `0x246d4`. At `0x246d8`, it loads the literal at `0x246f8`, whose 32-bit value is `0x00031366`. The following Thumb PC-relative add at `0x246da` uses PC=`0x246de`, yielding:

`0x246de + 0x31366 = 0x55a44`.

This is the exact global address passed in `r0` to `0x24704`. The earlier note claiming that this constructor targets a different global was incorrect and is superseded.

## Constructor behavior at 0x24704

`0x24704` receives the global object pointer in `r0`, retains it in `r4`, and:
- zeroes the first 12 bytes (`strd` at offsets 0 and 4, then store at offset 8);
- allocates `0x5400` bytes;
- zero-fills that allocation;
- stores the allocated buffer pointer at object offset `+0x0c`.

The companion cleanup routine at `0x24736` frees the buffer at `+0x0c`; it also conditionally frees the pointer at `+0x08` when the low bit of the tag byte at offset 0 indicates the pointer-backed representation. This is consistent with a tagged object that owns a backing buffer and may also hold a separately allocated representation pointer.

## Parser helper at 0x24754

`0x24754` receives an object pointer in `r0`, a byte pointer in `r1`, and a length in `r2`. It retains the object pointer in `r10`, accesses the allocated backing buffer through `object + 0x0c`, and runs a flattened parser over the supplied bytes. Observed state branches write representation metadata into the object (including the tag byte and inline payload bytes). The current disassembly slice does not yet establish a definitive store of the final 64-byte source pointer to `object + 0x08`; that exact producer relation remains to be traced.

## Relationship to sign2 dispatcher

The sign2 core at `0x234b0` passes the global address `0x55a44` to dispatcher `0x24d98` at `0x242ea`. The dispatcher later passes its saved object pointer to `0x26fa4` from state branches at `0x2564a` and `0x25cf8`. The helper selects inline or pointer-backed source bytes according to the object's tag and applies the variant-0 custom-IV transform to a 64-byte block.

Therefore the init-array constructor is now definitively linked to the exact global object consumed by the sign2 path. What remains unproven is which runtime parser/producer populates the source representation before the dispatcher consumes it, and which concrete 64 bytes are present in a given signing invocation.

## Correction and limitations

This replaces the previous claim that constructor `0x246d4` initializes a different global. The address arithmetic proves it initializes `0x55a44`. It does not yet prove the object's semantic identity or the origin of its final payload. Static ELF/Thumb disassembly only; no runtime execution or dynamic memory inspection.
