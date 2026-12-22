# Native sign2 segment collector and finalization boundary — 2026-12-22

## Scope

This note records the statically verified contract between segment registration (`0x2bbd8`), segment iteration (`0x2bc7c`), and aggregate finalization (`0x2bd3c`). It does not claim that the full sign2 dispatcher has been dynamically executed.

## Segment registration: `0x2bbd8`

The function receives a context pointer in `r0`, a one-byte segment tag in `r1`, a source pointer in `r2`, and source length in `r3`.

- Lengths below `0x41` (65) retain the original source pointer and length.
- Lengths of 65 bytes or more are passed through `0x31948` with selector `0` into a 64-byte stack buffer. On success, the registered payload length becomes exactly `0x40` and the payload pointer becomes that stack buffer.
- The tag and effective length are retained as one-byte fields.
- Registration appends a segment record in the context's record area, whose base is context `+0xe4`; records are traversed at a 20-byte stride by the iterator.
- The registration path also maintains a record count at context `+0xe0`.

This confirms the threshold behavior: an input of 64 bytes or less is registered directly; an input of at least 65 bytes is represented by a 64-byte custom-IV transform before registration. The transform is not standard SHA-384 with a prefixed salt: it calls the custom-IV routine `0x31948`.

## Segment iteration: `0x2bc7c`

The iterator reads the record count from context `+0xe0`, then walks records beginning at context `+0xe4`. For each record it:

1. loads the record's callback/function pointer and associated fields;
2. invokes the callback with an 0x80-byte working span;
3. checks the callback's returned status and whether it produced a segment result;
4. when a segment result is present, passes the result through `0x2bbd8` as another registered segment;
5. accumulates the returned effective length in the record/context bookkeeping.

The callback loop is bounded by the stored record count. The record pointer advances by 20 bytes in `0x2bd3c`'s validation walk; the loop count and record count are checked before aggregate processing.

## Aggregate finalization: `0x2bd3c`

The finalizer receives context in `r0`, output pointer in `r1`, and output capacity in `r2`.

- If output capacity exceeds `0x40`, it returns the negative error `-0x3c` (shown as `mvn r5,#0x3b`).
- It walks the registered records and checks each record's two stored bounds/length-related fields. If the record checks fail, it exits the validation loop rather than finalizing.
- It initializes a 64-byte zero-filled stack block.
- It runs the context's aggregate-processing helper at `0x316d6`, then context cleanup/reset helpers `0x30b7c`, `0x30b70`, and `0x30b98`.
- It submits the 64-byte zero block to `0x31948` with selector `0` and in-place output.
- On success, it copies the requested output span from the stack block to the caller's output pointer.

The visible finalizer therefore includes a distinct custom-IV transform of a zero-filled 64-byte block after aggregate processing. This is a separate operation from the earlier per-segment transform in `0x2bbd8`.

## What this establishes

The native design is a tagged segment accumulator with a 64-byte custom-IV normalization rule for long segment payloads, a callback-driven aggregation pass, and a final custom-IV transform of a zero block. This is materially different from a single conventional `HMAC(key, message)` call.

## What remains unresolved

- Exact semantic labels and contents of each 20-byte record field.
- Exact callback output bytes and their relation to the two top-level generator outputs.
- Whether and how the `0x26fa4` snapshot is registered into this collector on the actual sign2 branch.
- Exact 128-byte provider working block and the 40-character final signature.
- Runtime verification against a known native sign2 vector.

All conclusions are static disassembly findings. No native execution, Frida trace, or device-side validation was performed.
