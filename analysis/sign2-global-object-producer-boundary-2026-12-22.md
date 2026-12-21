# sign2 global constructor and producer boundary — 2026-12-22

## Constructor identity is now certain

The `.init_array` entry at `0x246d5` enters `0x246d4`. The PC-relative literal at `0x246f8` is `0x00031366`; the Thumb `add r4, pc` at `0x246da` uses PC `0x246de`, giving exactly `0x55a44`. The constructor passes this address to `0x24704`.

`0x24704` initializes the object at `0x55a44` by zeroing offsets `+0`, `+4`, and `+8`, allocating a `0x5400`-byte buffer, zeroing it, and storing its pointer at `+0x0c`. Its companion cleanup routine `0x24736` frees the `+0x0c` allocation and conditionally frees `+0x08` when the high bit of the tag byte indicates pointer-backed storage.

## Tagged representation interpretation

The cleanup and transform code together support a tagged inline-versus-pointer representation:
- `0x26fa4` selects `object + 1` for the inline case;
- it selects the pointer stored at `object + 8` for the pointer-backed case;
- `0x24736` conditionally frees `object + 8` when the tag's high bit is set.

The transform helper copies 64 bytes from the selected source into scratch and invokes custom-IV transform `0x31948` (variant 0). This confirms that the representation's selected data region feeds the cryptographic transform. It does not establish that the object contains a conventional string or that the 64 bytes are exactly the logical payload length.

## Parser helper boundary

`0x24754` is called from `0x24660` and accepts an object pointer, a byte pointer, and a length. It uses an object's `+0x0c` backing allocation and has branches that write tagged metadata and inline bytes. However, the current static call-site calculation for `0x24660` does not yet prove that its first argument is the global `0x55a44`. Therefore it would be premature to claim `0x24754` is the runtime writer for the dispatcher object.

## Current conclusion

- Proven: the init-array constructor initializes the exact global address `0x55a44` consumed by sign2's dispatcher.
- Proven: the constructor creates its backing buffer at `+0x0c`; initial tag/length/pointer fields are zero.
- Proven: sign2 later reads the same object and routes a selected 64-byte region through the custom-IV hash transform.
- Not proven: which runtime path changes the object's tag/payload before signing, whether `0x24754` is that writer, and what the 64 selected bytes are in a real call.

This supersedes the earlier note that excluded constructor `0x246d4`. It also narrows, but does not close, the producer/writer question. Static ELF/Thumb disassembly only; no runtime execution or dynamic memory inspection.
