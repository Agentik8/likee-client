# sign2 64-byte inline snapshot: legacy entropy singleton is not initialized by the sign2 core — 2026-12-22

## Executive result

The 64-byte inline source selected by the tag-8 branch is `[0x55a45, 0x55a85)`. A complete static memory map can now be given, except for the runtime heap pointer at object offset `+0x0c` and the possibility of unrelated writes through aliases.

The singleton initializer at `0x206e4` sets byte `0x55a54` and initializes context `0x55a58`. Its only direct call sites are `0x1599a`, `0x1692a`, `0x20422`, `0x20460`, and `0x21b52`. The last is inside legacy JNI `SignUtil_sign`'s native implementation `0x21448`. The `sign2` JNI wrapper instead enters core `0x234b0`; there are no direct calls to `0x206e4` from `0x234b0` or its identified dispatcher path. Thus the sign2 core does not itself establish that the entropy singleton has been initialized. The flag can be zero or one depending on earlier process activity; it must not be hardcoded to one.

## Exact 64-byte layout

Assuming parser handler `0x24c84` is taken and writes the tag-8 representation, helper `0x26fa4` selects `object+1`, absolute address `0x55a45`, and copies 64 bytes.

| Source offsets | Absolute addresses | Contents at snapshot time |
|---|---|---|
| `0..3` | `0x55a45..0x55a48` | asset header `f6 38 82 06` |
| `4..10` | `0x55a49..0x55a4f` | zeroed object bytes |
| `11..14` | `0x55a50..0x55a53` | runtime pointer to allocated `0x55400`-byte table buffer |
| `15` | `0x55a54` | singleton init flag; BSS zero initially, set to 1 by `0x206e4` |
| `16..18` | `0x55a55..0x55a57` | adjacent BSS; no direct writer found in the literal-reference audit |
| `19` | `0x55a58` | first word of singleton context; zeroed by `0x2bb88` if initialized, otherwise BSS zero |
| `20..26` | `0x55a59..0x55a5f` | adjacent/context-prefix bytes; no writer found in audited initialization path |
| `27..63` | `0x55a60..0x55a84` | cleared by `0x2bb88` through `0x30b70` if initialized; otherwise BSS zero on process load |

The pointer occupies four bytes at `0x55a50` and is the only known nonconstant portion of the snapshot. Its runtime value is produced by the constructor's allocation and cannot be recovered from the ELF alone.

## Entropy singleton initializer details

At `0x206e4`:
- `0x20734–0x20738` resolve the flag pointer to `0x55a54` and read it.
- `0x20740–0x20744` resolve the mutex pointer to `0x55ad0`.
- `0x2074c–0x20752` resolve the context pointer to `0x55a58`.
- Under the initialization branch, `0x2074e–0x20750` stores byte value 1 at `0x55a54`, then `0x20754` calls `0x2bb88(context=0x55a58)`.

Function `0x2bb88` writes zero at context offset `+0` (absolute `0x55a58`), clears `0x190` bytes from context `+0xe4`, and calls `0x30b70(context+8)`. Function `0x30b70` clears `0xd8` bytes from `0x55a60`, covering the last 37 bytes of the 64-byte snapshot window.

The init flag is written before the context clear. A concurrent snapshot could theoretically observe an intermediate state; synchronization is via the mutex in `0x206e4`. The sign2 core's own ordering relative to this separate singleton is not guaranteed by the call graph.

## Call-path distinction

- Legacy JNI `Java_sg_bigo_sdk_exchangekey_SignUtil_sign` at `0x1282c` calls native helper `0x21448` at `0x1286e`.
- Within helper `0x21448`, the path at `0x21b52` calls `0x206e4`; this helper also contains dispatcher calls at `0x21692` and `0x21792`.
- JNI `SignUtil_sign2` at `0x12ab0` calls core `0x234b0` (as established in the wrapper trace). The direct `0x206e4` call-site inventory contains no call from `0x234b0` or its range through the three `0x24d98` call sites.

This means the legacy `sign` path has a visible initializer-before-dispatcher sequence, while the `sign2` core's own path does not. Prior invocation of the legacy path elsewhere in the process may still set the process-global flag before sign2 runs.

## Deterministic-input conclusion

The source vector is not a fixed asset constant. On the statically reconstructed tag-8 path it has the form:

`f6 38 82 06 00 00 00 00 00 00 00 || heap_pointer_le32 || init_flag || 00...`

The flag is path/process-state dependent (`0` if the singleton has not initialized; `1` after its initializer completes). The heap pointer is allocation-dependent. The remaining bytes in the audited 64-byte window are zero under the documented initialization/BSS assumptions.

Therefore a cross-process deterministic 64-byte vector cannot be asserted from static ELF analysis. Whether the pointer-bearing block is intentionally hashed as-is, whether a later transform normalizes it, and how its result contributes to final sign2 remain open. No runtime execution or signature-vector validation was performed.
