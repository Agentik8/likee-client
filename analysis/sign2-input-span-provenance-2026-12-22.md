# sign2 input-span provenance — 2026-12-22

## Confirmed producer/consumer chain

The tagged span consumed by the keyed-digest helper is not fabricated inside `0x27790`. Its immediate source is an input object passed to the normalizer `0x27620`.

The call chain observed in Thumb disassembly is:

1. At `0x24388–0x24390`, the caller passes:
   - `r0 = sp + 0x0c` (an output/temporary object);
   - `r1 = sp + 0x18` (the tagged input-span object).
2. `0x27620` reads the tagged representation from `r1`.
3. If the low-byte tag denotes an external span, it reads pointer and length words from offsets `+4` and `+8`, then calls `0x138e8` to normalize/copy the span into its local output object at `r9`.
4. If the tag denotes inline storage, it copies the inline 8-byte value and associated length/metadata into the local object.
5. The normalized object is validated, then passed at `0x27790` to `0x2bf44` as one pointer/length pair.

The tag decode is visible at `0x27698–0x276bc`; the normalized span is read at `0x27778–0x2778c`; the keyed-digest call is `0x27790`.

## What is now known about provenance

- The span is supplied to `0x27620` by an upstream caller as a tagged value (inline or pointer-backed).
- The normalization step does not itself generate a fixed secret or read a hardcoded key. It copies/normalizes the caller-provided span.
- The same normalized span pointer and length are passed to `0x2bf44`.
- At this call site, there is no second independent message pointer/length in the argument registers. The helper uses this one span in its key-pad construction and inner digest update.

## What remains unresolved

The object at `sp+0x18` is prepared before the shown call at `0x24390`; its semantic origin is still inside the obfuscated upstream state machine. The current disassembly slice does not establish whether the span represents:
- a secret/key,
- an already assembled request/signing payload,
- a seed or nonce,
- or a composite of multiple fields.

The wrapper `0x27620` has only been identified as a tagged-span normalizer at this point; the exact contract of the upstream object and the helper `0x138e8` must be traced further before assigning semantic names.

## Corrected interpretation

The strongest defensible statement is: the HMAC-shaped helper receives one caller-supplied tagged byte span, normalizes it, and uses that same span in its keyed inner/outer digest construction. It is not yet possible to call that span a standalone secret key or to identify the exact bytes being signed.

Static ELF/Thumb disassembly only. No runtime execution, device logs, or dynamic validation.
