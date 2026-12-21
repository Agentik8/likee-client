# sign2 provider finalization call contract — 2026-12-22

## Recovered contract for 0x2c068

The previous shorthand that described `0x2c068` as a generic copy/finalization helper was incomplete. Its actual call sequence is visible in the Thumb disassembly:

- `r0` is the provider wrapper; `r1` is the caller-supplied output buffer.
- The wrapper fields are descriptor at `+0`, provider context at `+4`, and allocated two-block buffer at `+8`.
- It calls descriptor method `+0x18` with the context and a 64-byte stack temporary.
- It reads the provider block size from descriptor `+0x0c`.
- It calls descriptor method `+0x10` on the context.
- It calls descriptor method `+0x14` to update with the second block of the wrapper buffer (`buffer + blockSize`, length `blockSize`).
- It calls descriptor method `+0x14` again to update with the stack temporary, using the digest-length field from descriptor `+0x08`.
- It calls descriptor method `+0x18` again with the caller-supplied output buffer.

This is consistent with a two-pass keyed-digest finalization pattern: finalize an intermediate digest, initialize/reset a provider context, feed a prebuilt second block and the intermediate digest, then finalize to the caller's output buffer. The exact semantic identity of the two blocks and the full surrounding call contract still require confirmation from the provider descriptor and all callers.

## Link to sign2 caller

In `0x27620`, the call is:

- `r0 = r5` provider wrapper;
- `r1 = r4` local output buffer;
- `bl 0x2c068`.

On success, the function continues by converting the produced data through compact-string construction and writing a tagged result into its first argument, which is the output object supplied by the top-level sign2 routine at `0x24390`.

The top-level call site is therefore established: `0x234b0` invokes `0x27620` as part of its sign2 processing and receives a compact-string result object. This links the provider finalization path to the top-level sign2 routine, but the complete final return-buffer copy and exact string encoding still need to be traced.

## What this does and does not prove

- It does prove that `0x2c068` performs a two-pass provider sequence and writes into the buffer supplied by `0x27620`.
- It does not by itself prove a standard HMAC-SHA384 formula. The provider interface and buffer construction need to be accounted for as a whole.
- It does not yet identify the final `sign2` return bytes or their exact encoding.
- It does not establish that the separate `/dev/urandom` segment accumulator callback is part of this call path.

Static ELF/Thumb disassembly only. No runtime execution, dynamic validation, or APK modification.
