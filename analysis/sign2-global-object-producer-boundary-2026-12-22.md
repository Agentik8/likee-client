# sign2 global constructor and producer boundary — corrected 2026-12-22

## Constructor identity

The `.init_array` entry at `0x246d5` enters `0x246d4`. The PC-relative literal at `0x246f8` is `0x00031366`; the Thumb `add r4, pc` at `0x246da` uses PC `0x246de`, yielding `0x55a44). The constructor passes this address to `0x24704`.

Function `0x24704`:
- zeroes object offsets `+0`, `+4), and `+8`;
- allocates and clears `0x55400` bytes;
- stores the backing-buffer pointer at object offset `+0x0c).

The allocation is `0x55400`, not `0x5400`. The companion cleanup routine `0x24736` frees the `+0x0c` backing allocation and conditionally frees `+0x08` when the high bit of the tag byte indicates pointer-backed storage.

## Parser producer is confirmed

The earlier version of this report said that parser `0x24754` had not been proven to receive object `0x55a44`. That boundary is closed by the direct call-site calculation at `0x24660):

- `0x2465a` loads literal bytes `e4 13 03 00` = `0x000313e4`;
- `0x2465c: add r0, pc` uses Thumb PC `0x24660`;
- result: `0x24660 + 0x313e4 = 0x55a44`;
- `0x24660` calls `0x24754) with `r0=0x55a44`, `r1=asset_begin`, `r2=asset_length`.

The call is reached from asset loader `0x24640`, which opens `assets/libwbtable` through Android AssetManager. Parser `0x24754` uses the backing allocation at object `+0x0c` and processes the asset bytes. See [asset-backed global payload producer](sign2-asset-backed-global-payload-producer-2026-12-22.md) and [call_once initialization path](sign2-call-once-libwbtable-initialization-path-2026-12-22.md).

## Tagged representation and transform boundary

The cleanup and transform code support a tagged inline-versus-pointer representation:
- `0x26fa4` selects `object + 1` for the inline case;
- it selects the pointer stored at `object + 8` for the pointer-backed case;
- the selected source is copied as a 64-byte block and passed to custom-IV transform `0x31948` (variant 0).

The helper's object layout is a tagged compact representation; an ordinary C++ `std::string` ABI has not been established. The exact active tag, selected 64-byte source, and runtime branch remain to be reconstructed.

## Corrected call-site identity

The calls at `0x23730`, `0x23ed8`, and `0x242ea` all pass `r1=0x55a44`. The first-call value `0x54d51` in earlier reports was caused by reversing bytes in the literal at `0x23830`; it is withdrawn. See [generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).

## Current conclusion

- Proven: constructor `0x24704` initializes object `0x55a44` and allocates its `0x55400)-byte backing buffer at `+0x0c`.
- Proven: the one-time asset loader passes the same object to parser `0x24754` with bytes from `assets/libwbtable`.
- Proven: the sign2 dispatcher uses the same object and sends a selected 64-byte region through the custom-IV transform path.
- Unresolved: exact active parser representation/tag, selected 64-byte block, full state-machine branch sequence, and final signature reproduction.

Static ELF/Thumb disassembly only; no runtime execution or dynamic memory inspection.