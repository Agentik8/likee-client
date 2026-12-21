# sign2 dispatcher global read-site audit — 2026-12-22

## Exact use of the object passed at 0x55a44

The caller at `0x242e2–0x242ea` computes the address `0x55a44` and passes it as `r1` to `0x24d98`. At dispatcher entry, `r1` is saved at stack slot `[r6 + 0x34]` (`0x24de8`).

The only direct dereference of that saved pointer found in the dispatcher is the branch at `0x24ed4–0x24ee4`:

- load a 32-bit word from object offset `+4`;
- load one byte from object offset `+0`;
- calculate `byte XOR 0xfe` and test its bitwise intersection with the original byte;
- if the test is zero, replace the loaded word with its right-shifted-by-one value;
- store the resulting scalar into the local working structure at `[r10 + 0x30]`.

No store through the saved object pointer was found in the dispatcher. The remaining state-machine dataflow uses the local working structure and local buffers.

## Implications

The object is consumed as a small two-field state/configuration record, not as a byte array or a direct input string. Its first byte controls a conditional transformation of the 32-bit field at offset `+4`. The dispatcher stores the derived scalar locally and continues with its flattened state machine.

This materially narrows the recovery task: the next target is the writer or initializer of the two-field record at `0x55a44`, not a search for a long secret string. However, the current static references do not identify a writer. The address is not a named dynamic symbol, and the dispatcher itself does not mutate the record.

## Search boundary and caution

The audit covers the dispatcher body and the explicit PC-relative reference at its caller. It does not prove that no writer exists through an alias, pointer arithmetic, external constructor, or runtime-generated pointer elsewhere in the library. It also does not identify the semantic meaning of either field. In particular, do not label the record as a key, nonce, device identifier, or entropy source without additional evidence.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or APK modification.
