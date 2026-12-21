# sign2 global initializer boundary and unresolved object writer — 2026-12-22

## Constructor inventory

The ELF `.init_array` contains three Thumb entry points: `0x1455c`, `0x182b5`, and `0x246d5`.

The constructor at `0x246d4` is not an initializer for the dispatcher input object at `0x55a44`. Its PC-relative references resolve to a different global structure in `.bss` (the object passed to `0x24704`), which is initialized as a 12-byte descriptor and receives a separately allocated zeroed 0x5400-byte buffer. The constructor then tail-calls a standard-library initialization routine. It must not be cited as the writer of `0x55a44`.

The initializer at `0x1455c` also targets a different global object: its PC-relative address calculations resolve into the high `.bss` region around `0x5db7a`, not `0x55a44`.

## Dispatcher object at 0x55a44

The caller at `0x242e2` computes `0x55a44` from a literal offset and passes it as the second argument to `0x24d98`. The address is within `.bss` (`0x55908` through `0x57f3d`), but it does not correspond to a named dynamic symbol or a direct relocation entry. The current disassembly contains no independently proven constructor or direct static initializer for that exact address.

`0x24d98` treats the pointer as a mutable object/state structure and reads fields from it during its flattened state machine. Because `.bss` is zero-initialized by the loader and no static bytes are stored there, the object's meaningful contents must be written at runtime by some code path or be derived from other state. The writer has not yet been identified.

## Recovery status

This narrows the next search to runtime stores through aliases or computed pointers that reach `0x55a44`, and to callers that prepare the object before the sign2 path. It rules out a tempting but incorrect attribution to the nearby `.init_array` constructor at `0x246d4`.

No claim is made that this object is a key, a secret, or the final signing input. No dynamic execution or memory inspection was performed.
