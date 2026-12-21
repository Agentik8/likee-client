# sign2 callback-chain cross-reference — 2026-12-22

## Confirmed static cross-reference

The earlier observation that GOT slot `0x54678` contains `0x2bd3d` can now be extended to a concrete indirect-callback chain:

1. At `0x20920`, code loads a PC-relative literal whose value plus the PC at `0x20926` resolves to GOT slot `0x54678`.
2. At `0x20928`, it dereferences that slot, obtaining the Thumb function pointer `0x2bd3d` (function entry `0x2bd3c`).
3. At `0x2092e`, it calls `0x2b7bc`, passing that function pointer in `r1`.
4. `0x2b7bc` forwards the callback into `0x2b694`. The latter stores the callback pointer in its object at offset `+312` (decimal).
5. `0x2b714` later loads the callback pointer from object offset `+312` into `r3`, prepares `r0` as callback context, `r1` as a scratch/output buffer, and `r2` as the requested length, then executes `blx r3`.
6. The indirect call therefore invokes `0x2bd3c` through the stored callback pointer.

This proves that `0x2bd3c` is not merely an unreferenced address in the GOT: it is installed as a callback and invoked indirectly by the `0x2b714` path.

## Relationship to sign2: still not fully established

The callback chain above is statically proven within the native library. It does **not yet** prove that this particular object/callback invocation is on the externally visible `sign2` call path rooted at JNI wrapper `0x12ab0` / core `0x234b0`.

The core `0x234b0` contains an obfuscated dispatcher and interface/provider calls; the remaining task is to connect the caller containing `0x20920` to that core/provider execution path, or to identify the relevant indirect dispatch edge. Until that edge is established, describe the callback as a confirmed native digest-accumulator callback, but do not claim it is the final sign2 output stage.

## Evidence locations

- `.got` slot `0x54678`: relocated value `0x2bd3d`.
- `0x20920–0x2092e`: resolves the GOT slot and passes the function pointer to `0x2b7bc`.
- `0x2b694`: stores the callback at object offset `+312`.
- `0x2b714`: indirect invocation through `blx r3`.
- `0x2bd3c`: callback implementation / accumulator finalization routine.

All conclusions are from static ELF/Thumb disassembly. No runtime hook, device execution, or dynamic validation was performed.
