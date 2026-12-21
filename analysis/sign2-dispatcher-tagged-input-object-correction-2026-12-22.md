# sign2 dispatcher object full-layout correction — 2026-12-22

## Newly recovered use of the object at 0x55a44

The earlier audit considered only direct reads in dispatcher `0x24d98` and concluded that the object contributed a byte at `+0` and a word at `+4`. That was incomplete: the dispatcher stores the object pointer in its local working state and later passes it to `0x26fa4` from two state-machine branches (`0x25648` and `0x25cf6`).

The call contract at `0x26fa4` is:
- `r0`: object pointer (the saved dispatcher object pointer);
- `r1`: destination/workspace pointer;
- `r2`: size/count parameter used by the transform.

Inside `0x26fa4`, `r4` retains the object pointer. The function reads:
- byte at object `+0` as a representation tag;
- word at object `+4` as a length/representation field;
- word at object `+8` as an external data pointer when the representation is not inline.

At `0x2748c–0x27498`, it selects the source address:
- default: load pointer from `[object + 8]`;
- when the tag indicates inline representation: use `object + 1`.

The function then copies 64 bytes from the selected source into its local scratch area using vector stores at `0x2747c–0x27488`. This is a separate use of the object beyond the earlier `+0`/`+4` scalar derivation.

## Revised interpretation

The object is a tagged data-view/compact representation carrying a data source, not merely a two-field scalar configuration. The first byte selects inline versus pointer-backed storage; the `+4` word participates in the representation/length checks; the `+8` word supplies the pointer-backed source. The selected source contributes a 64-byte block to the transform path.

Do not infer that the object is an ordinary C++ `std::string`: the observed 64-byte inline copy and tag/field layout have not been mapped to a known ABI type. Use the neutral term *tagged input object* until its producer and exact structure are identified.

## What remains unresolved

- Which code path writes/constructs the tagged object at `0x55a44`.
- Whether the pointer-backed source is stable global storage, heap storage, or a runtime-generated buffer.
- How the 64-byte copied block is transformed and which branch feeds the sign2 result for a given call.
- Runtime test vectors to validate the recovered object layout.

## Correction to prior note

The previous statement that the dispatcher object is only consumed as a two-field scalar/configuration record is superseded. The dispatcher does derive a scalar from `+0` and `+4`, but the same object is later passed to `0x26fa4`, which also reads `+8` and consumes a 64-byte source block.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or APK modification.
