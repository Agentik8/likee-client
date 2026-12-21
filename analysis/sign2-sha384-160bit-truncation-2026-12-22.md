# sign2 provider digest size versus emitted signature width — 2026-12-22

## Descriptor 4 fields recovered from ELF data

Provider table index 4 resolves to descriptor address `0x5430c`. Its words are:

| Offset | Value | Meaning supported by call sites |
|---|---:|---|
| `+0x00` | `0x7` | provider/type selector; symbolic enum not recovered |
| `+0x04` | `0x6623` | opaque descriptor metadata |
| `+0x08` | `0x30` | digest output length: 48 bytes |
| `+0x0c` | `0x80` | compression block size: 128 bytes |
| `+0x10` | `0x2cc2b` | init/context method trampoline |
| `+0x14` | `0x2cc31` | update method trampoline |
| `+0x18` | `0x2cc35` | finalize method trampoline |
| `+0x1c` onward | additional provider methods | provider-specific helpers |

The method mapping is corroborated by the adapter call sites and trampoline targets. The descriptor's `+0x08` and `+0x0c` values are read directly by the provider wrapper/finalization helpers as digest length and block size, respectively. The provider implementation is SHA-384-family, consistent with the previously mapped SHA-384 update/finalize routines.

## Exact two-pass sequence in 0x2c068

The helper performs:

1. Finalize the current context into a 64-byte stack temporary.
2. Reinitialize/reset the provider context.
3. Update with the second block-sized region at `wrapperBuffer + 128`, length 128.
4. Update with the intermediate digest temporary, length `descriptor[+8] = 48`.
5. Finalize into the caller's output buffer.

Thus the second pass consumes a full 48-byte SHA-384 intermediate digest, not a 64-byte digest. The 64-byte stack temporary is capacity, not the digest length.

## Emitted signature truncation

After `0x2c068` returns, `0x27620` formats only 20 bytes from the caller output buffer:
- loop index starts at zero;
- one byte is read from `output[index]`;
- it is inserted as a hexadecimal integer with width 2 and fill character `0`;
- loop ends when index reaches `0x14` (20).

Therefore the externally returned text is the first 20 bytes of the 48-byte final provider output, encoded as 40 hexadecimal characters. This is a 160-bit truncation of the final SHA-384-family output. It is not the full 48-byte digest and not the full 64-byte scratch capacity.

## What is now established and what is not

Established statically:
- provider digest length = 48 bytes;
- provider block size = 128 bytes;
- the second pass receives a 48-byte intermediate digest;
- final textual output serializes the first 20 bytes of the final provider output;
- the resulting text length is 40 hexadecimal characters.

Still unresolved:
- exact semantic contents of the 128-byte second-pass block;
- exact first-stage compact-string bytes generated from the mutable global object passed to `0x24d98`;
- whether all initialization/provider branches follow this same descriptor path;
- runtime test vectors and validation against original `SignUtil.sign2` outputs.

Static ELF data and Thumb disassembly only. No runtime execution, dynamic validation, or APK modification.
