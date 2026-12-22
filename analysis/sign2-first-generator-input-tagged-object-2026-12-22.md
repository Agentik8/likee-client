# sign2 first generator input: tagged compact byte-buffer object at 0x54d51 — 2026-12-22

## Finding

The first top-level call to dispatcher `0x24d98` at `0x23730` passes `r1 = 0x54d51`. This is not an arbitrary untyped configuration pointer: dispatcher `0x24d98` retains it as an object pointer, and a reachable state invokes helper `0x26fa4` with that pointer as its first argument.

The helper parses the object using a tagged compact byte-buffer representation with a string-like layout:

- byte at object offset `+0`: representation/tag byte;
- 32-bit word at `+4`: length-like field;
- 32-bit word at `+8`: heap data pointer when pointer-backed;
- inline payload begins at `+1` when the representation flag selects inline storage.

The helper selects inline versus pointer-backed storage, then copies a 64-byte block from the selected data pointer into its scratch buffer. This establishes the object layout and fixed block size used by this helper; it does not identify the runtime tag, logical length, payload bytes, or semantic purpose.

## Call chain and exact register provenance

### First top-level generator call

At `0x23722–0x23730`:
- `0x23722`: loads literal word at `0x23830`;
- literal value: `0x00031623`;
- `0x2372a: add r1, pc`, with Thumb PC `0x2372e`;
- result: `0x2372e + 0x31623 = 0x54d51`;
- `0x23730`: calls `0x24d98` with `r1=0x54d51`.

At dispatcher entry `0x24d98`:
- `0x24de8`: saves the input pointer `r1` at local `[r6,#0x34]`;
- `0x24dea`: also computes and saves `r1+0x0c` at `[r6,#0x04]`;
- later state `0x25640–0x2564a` reloads the original pointer and passes it as `r0` to helper `0x26fa4`.

At the helper call:
- `r0 = 0x54d51` (tagged compact byte-buffer object);
- `r1 = [r10+0x48]` (separate state/buffer pointer);
- `r2 = [r10+0x1c]` (separate length/index-like value).

### Tagged object parsing in 0x26fa4

At helper entry:
- `0x26fa4` saves `r0` in `r4`;
- `0x27350`: loads byte `[r4]`;
- `0x27362`: loads word `[r4,#4]`;
- `0x2748c`: loads word `[r4,#8]`;
- `0x27496`: when the computed inline flag is set, substitutes `r4+1` as the payload pointer;
- `0x274e8–0x274f6`: copies exactly `0x40` (64) bytes from the selected payload pointer into the helper scratch buffer.

The tag test is derived from the first byte using `(tag ^ 0xfe) & tag`, followed by `clz` and a shift. In the inline branch, the helper derives a compact length from `tag >> 1). The alternate branch uses the stored length-like field and heap pointer. This is compatible with a small-inline/heap-backed byte-buffer representation, but the exact ABI/type name is not established.

## ELF placement and unresolved initialization

ELF section metadata places address `0x54d51` inside:
- section `.relro_padding`;
- type `NOBITS`;
- virtual range `[0x548ac, 0x55000)`;
- flags `WA`.

The relocation inventory contains no relocation entry at `0x54d51`. The ELF file therefore provides neither initialized bytes for this NOBITS address nor a relocation directly explaining the object. NOBITS storage is zero-filled by the loader, but code may mutate it before the first sign2 call; the current static trace has not identified that producer.

The init-array entries observed in this ELF are `0x1455d`, `0x182b5`, and `0x246d5`. The third is the libwbtable constructor. The first two constructors were not established as producers for `0x54d51); the visible constructor at `0x182b4` initializes a different object around `0x55a1c`. Do not infer that either one initializes the first-call byte-buffer object.

## What this resolves and what it does not

Resolved:
1. `0x54d51` is the first generator's input object pointer.
2. The object uses a tagged inline-versus-heap byte-buffer representation.
3. Helper `0x26fa4` selects its payload and copies a 64-byte block.
4. The first and second top-level generator calls remain distinct: `0x54d51` versus asset-backed `0x55a44`.

Unresolved:
1. Which code path writes the object at `0x54d51` before sign2.
2. Its runtime tag byte and logical length.
3. Whether its payload is inline or heap-backed on the active path.
4. The exact 64-byte payload and its semantic role.
5. The precise state/buffer meaning of helper arguments `r1` and `r2`.

## Next static target

Search for writes into the `.relro_padding` range that can reach offset `0x54d51`, including writes through a base pointer rather than an absolute literal. Trace global initialization and any setter called before JNI `sign2`. Once the object's runtime representation is understood, reproduce the `0x26fa4` input transformation.

Static analysis only; no runtime execution or signature-vector validation was performed.
