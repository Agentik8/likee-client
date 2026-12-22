# sign2 tagged byte-span descriptor, chunk count, and correction to string-layout hypothesis — 2026-12-22

## Correction: do not identify the input as libc++ std::string

The prior note `sign2-string-buffer-correction-2026-12-22.md` described the input object as strongly matching libc++ `std::string`. That was too specific.

The caller at `0x23e4a–0x23e64` explicitly constructs the 64-byte object passed as argument r2:
- byte/tag at offset +0: `0x41`;
- 32-bit length at offset +4: `0x30` (48);
- data pointer at offset +8: pointer to a copied 48-byte local span;
- the payload is copied into that pointed-to allocation.

The callee stores r2 at `[r6+8]`. It reads:
- first byte/tag from `[r2]`;
- length from `[r2+4]`;
- data pointer from `[r2+8]`.

The callee also supports an inline representation whose data begins at object+1, selected by a discriminator derived from the first byte. This is best described as a **tagged byte-span / compact-string descriptor**, not proven libc++ `std::string`. The caller's explicit tag/length/pointer construction is stronger evidence than a superficial resemblance to a standard-library layout.

For the currently observed caller-created descriptor, tag=`0x41` selects the external-data-pointer path, and the length is 48 bytes.

## Exact chunk count and iteration

The callee computes the effective byte length at `0x26b52–0x26b68`:
- external representation: length from `[r10+0x18]`, initially loaded from descriptor offset +4;
- inline representation: length from the packed tag byte `[r6+0x56] >> 1`.

At `0x26e0e`, it computes:
`chunk_count = length >> 4`
and stores that count in `[r10+0x4c]`.

The chunk index is initialized to zero at `0x256ee–0x256f0`. At `0x25686–0x256b0`, it selects a 16-byte slice at:
`data_pointer + 16 * chunk_index`
and copies it into the 16-byte stack buffer at `[r10+0x0c]`.

The state at `0x25f54–0x25f6a` compares the current index `[r10+0xb8]` against the chunk count `[r10+0x4c]`, then copies the current index into `[r6+0x30]`. This ties the 16-byte chunk selection to the calculated chunk count. The exact increment site for `[r10+0xb8]` is still part of the flattened state machine and should be retained in the control-flow reconstruction.

For the caller-created 48-byte descriptor, the length is 48 and therefore:
`chunk_count = 48 >> 4 = 3`.

Thus the observed invocation processes three 16-byte chunks, subject to the state machine's completion path. No fourth partial chunk is implied by this loop.

## 16-byte chunk transform

Each selected chunk follows the already documented pass:
1. copy 16 bytes to the stack buffer at `[r10+0x0c]`;
2. substitute each byte through the 256-byte table at payload+`0x25200`;
3. write the substituted bytes in 4×4-transposed order.

The 16-byte chunks are slices of the caller-provided 48-byte tagged span. This is a more precise provenance statement than the previous “record array” or “std::string data” descriptions.

## Related same-length allocation

The routine allocates a second buffer at `[r10+0x44]` and the tagged-span copy at `[r10+0x48]`, each with the effective span length. A later loop XORs bytes from the latter into the former. The initial contents of the first buffer are not proven by allocation alone.

## Confirmed and unresolved

Confirmed:
- caller builds tag=`0x41`, length=48, data pointer at +8;
- callee reads this as a tagged byte-span descriptor;
- effective chunk count is `length >> 4`;
- the caller's 48-byte span divides into three 16-byte chunks;
- each selected chunk is substituted and 4×4-transposed.

Unresolved:
- semantic identity of the 48-byte span;
- the source of the second same-length buffer before XOR;
- exact state transition/increment sequence for all three chunk iterations;
- relationship of this pass to the second generator invocation and provider output.

No runtime execution or signature-vector validation was performed.
