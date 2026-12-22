# sign2 inline source window overlaps entropy-segment singleton state — 2026-12-22

## Newly mapped adjacent globals

The 64-byte inline source selected by tag 8 is `[0x55a45,0x55a85)`. This range crosses more than the table-object fields. It also includes two adjacent BSS globals:

- `0x55a54`: one-byte initialization flag;
- `0x55a58`: base of a segment-accumulator/entropy context object.

A PC-relative literal scan of the Thumb disassembly resolves these addresses directly. At `0x20734–0x20754`, the code loads the flag at `0x55a54`, locks a mutex, sets the flag to 1, and calls `0x2bb88` with `r0=0x55a58`.

## What the singleton initializer does

Function `0x2bb88`:
- stores zero at context offset `+0`;
- clears `0x190` bytes beginning at context offset `+0xe4`;
- calls `0x30b70` with `context+8`.

Function `0x30b70` clears `0xd8` bytes beginning at its input pointer. With input `0x55a60`, this clears `[0x55a60,0x55b38)` and then stores the length `0xd8` at context offset `+0xd0` (outside the first 64-byte snapshot window).

The global flag is set before `0x2bb88` is called. The code at `0x206e4` is reached from multiple call sites, including `0x1599a`, `0x1692a`, `0x20422`, `0x20460`, and `0x21b52`. The exact ordering relative to the `0x26fa4` transform in a real `sign2` invocation has not been dynamically verified.

## Refined 64-byte window layout

Assuming the parser's tag-8 handler at `0x24c84` is taken, the source beginning at `0x55a45` has this statically explained layout:

| Source offsets | Absolute addresses | Contents |
|---|---|---|
| `0..3` | `0x55a45..0x55a48` | asset header `f6 38 82 06` |
| `4..10` | `0x55a49..0x55a4f` | zero-initialized object bytes |
| `11..14` | `0x55a50..0x55a53` | runtime pointer to the `0x55400`-byte table allocation |
| `15` | `0x55a54` | singleton initialization flag: zero before initializer, set to 1 by `0x206e4` |
| `16..63` | `0x55a55..0x55a84` | adjacent BSS; context initialization clears the context range beginning at `0x55a60`; the byte at `0x55a5c..0x55a5f` remains subject to other writers |

The pointer value is process/runtime-specific. The flag byte depends on whether `0x206e4` has executed before the snapshot. The remaining adjacent bytes need a complete writer audit before declaring them all zero at transform time.

## Sign2 call-path distinction

The initializer `0x206e4` has direct call sites at `0x1599a`, `0x1692a`, `0x20422`, `0x20460`, and `0x21b52`. The last call is in legacy JNI `SignUtil_sign`'s helper `0x21448`, which also contains dispatcher calls at `0x21692` and `0x21792`. The `sign2` JNI wrapper enters core `0x234b0`; no direct call to `0x206e4` appears in the sign2 core or its identified dispatcher path. Thus sign2 itself does not ensure the singleton flag is set. If another operation has not initialized it earlier in the process, the flag remains zero. If legacy `SignUtil_sign` ran first, it can be one.

The 64-byte window has the form `f6 38 82 06 00 00 00 00 00 00 00 || heap_pointer_le32 || init_flag || 00...`, subject to the parser tag-8 branch and audited BSS assumptions. The pointer is runtime allocation-dependent; the flag is process-history-dependent.

## Consequence

The 64-byte custom-IV input is a snapshot of a global memory window, not simply a fixed 64-byte asset slice. The `sign2` path does not itself initialize the adjacent entropy singleton, so the flag must be modeled as process-state-dependent. The heap pointer is allocation-dependent. Static inspection can establish the source address and much of its layout but cannot supply a complete runtime vector. Full call-path boundary: [sign2 inline snapshot and legacy entropy initialization](sign2-inline-snapshot-legacy-entropy-init-boundary-2026-12-22.md).

## Evidence boundary

- Proven statically: `0x55a54` is the flag used by `0x206e4`; `0x55a58` is passed to `0x2bb88`; `0x2bb88` and `0x30b70` clear the documented context ranges.
- Proven statically: `0x26fa4` selects `0x55a45` for tag 8 and copies 64 bytes.
- Not proven: whether the entropy initializer runs before the custom-IV snapshot on every relevant path, the allocation pointer value, and all writes to adjacent BSS before the copy.

No runtime execution or memory sampling was performed.
