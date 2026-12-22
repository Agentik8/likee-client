# sign2 correction: indexed 16-byte source is copied std::string data, not a generated record array — 2026-12-22

## Critical correction

The earlier report `sign2-record-selection-and-substitution-source-2026-12-22.md` described `[r10+0x48]` as a record-array base and called the indexed 16-byte slices records. That semantic label was premature and is now corrected.

The allocation/copy sequence at `0x26db8–0x26dee` strongly matches the Android NDK libc++ `std::string` small-string / long-string representation:

1. `r5 = *(r6+8)` obtains the address of a string-like object.
2. `r1 = *(r5+8)` loads the long-string data pointer.
3. `r3 = *(uint8_t*)(r6+0x57)` is the representation discriminator.
4. If the discriminator is nonzero, source pointer is replaced with `r5+1`, i.e. inline short-string storage.
5. The copy length is `r10+0x1c`. It is set at `0x26b52–0x26b68`:
   - default: `r10+0x18`;
   - if the short-string discriminator is nonzero: `byte(r6+0x56) >> 1`.
6. The code allocates `length` bytes for `[r10+0x48]` and copies exactly that many bytes from the selected string data pointer.

The discriminator and packed short length are consistent with libc++ string layout: short strings store characters inline beginning at object+1 and encode short length in the first byte; long strings store a heap pointer at object+8. This identification is high-confidence from the paired pointer/length selection, but exact ABI layout should still be checked against the app's NDK/libc++ build if formal proof is needed.

## Meaning of the 16-byte selection

At `0x25686–0x256b0`, the code selects:
`string_bytes + 16 * [r6+0x30]`
and copies 16 bytes into the local 16-byte buffer at `[r10+0x0c]`.

Therefore the substitution/transpose pass operates on a 16-byte chunk of a string-like byte sequence. It is not selecting a previously generated 16-byte output record from the three-table cascade, and `[r10+0x48]` should not be called a record array.

The exact string field's semantic name and producer remain unresolved. It may be an intermediate binary/text string in the obfuscated transform; no claim is made that it is a key, nonce, salt, or password.

## Related second allocation

At `0x26db8–0x26dce`, the routine also allocates a second buffer of the same length at `[r10+0x44]`. The later byte loop at `0x268dc–0x2690e` reads corresponding bytes from both buffers and updates the `[r10+0x44]` byte with:
`dst[i] = dst[i] XOR string_bytes[i]`
because the code computes `(a & ~b) + (b & ~a)`, whose terms are disjoint and sum to `a XOR b`.

The initialization/source of `[r10+0x44]` before this loop is not yet resolved. Do not infer it is zero-filled: `new[]` allocation alone does not initialize its contents.

## Corrected dataflow

`string-like object at [r6+8]`
`  -> select inline bytes (r5+1) or heap bytes (*(r5+8))`
`  -> copy length bytes to [r10+0x48]`
`  -> select 16-byte chunk at offset 16*[r6+0x30]`
`  -> stack buffer [r10+0x0c]`
`  -> 256-byte substitution table at payload+0x25200`
`  -> 4x4 transpose`

## Remaining work

1. Trace the producer of the string object at `[r6+8]` and identify its semantic content without guessing.
2. Trace how the second same-length buffer `[r10+0x44]` is initialized.
3. Recover the loop bounds for `[r6+0x30]` and the relation between the string length and 16-byte chunk count.
4. Reconnect this string/chunk path to the three-table cascade and provider adapter.

No runtime execution or signature-vector validation was performed.
