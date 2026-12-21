# sign2 database-span consumer and digest finalization — 2026-12-22

## Confirmed consumer of the literal `database`

The `database` string is not an unused local and is not on the error path. In the length-16 branch of `0x27620`:

1. `0x276d6–0x276dc` converts the NUL-terminated static string `database` into compact-string form at local object `r10` using `0x137a0`.
2. The routine later decodes `r10` at `0x27832–0x27846` into pointer and length.
3. It calls `0x2c044` at `0x2784a` with `r0=r5` (the provider wrapper), `r1=database bytes`, and `r2=database length`.
4. `0x2c044` validates the wrapper/context and dispatches through the provider interface's update method (vtable slot `+0x14`).

Therefore `database` is confirmed as a fixed byte string fed into the selected digest-provider context after the HMAC-shaped helper call at `0x27790`, on the observed length-16 branch. Its exact cryptographic role is not yet established: it may be a domain-separation label or another protocol constant, but naming it more specifically would be speculation.

## Next provider operation

After the `database` update, the caller invokes `0x2c068(r5, r4)` at `0x2785a`. The helper:
- invokes provider method `+0x18` with a stack output buffer;
- invokes provider method `+0x10` to reset/reinitialize the context;
- updates the provider with a second buffer region;
- finalizes again into the stack output buffer;
- copies a 64-byte region through the local helper at `0x2d46c`.

The call is a multi-step provider operation, not a simple direct `sign2` return. The dataflow from the resulting stack buffer into the outer state machine's eventual output still needs to be followed before calling this the final signature.

## Important corrections

- The string `crypto initialization failed` belongs to an error branch and is not a normal digest input.
- The string `database` is a normal-path digest update input, not merely an unused allocation.
- The first input passed to `0x2bf44` is still one compact string span. The subsequent `database` update is a separate provider update after that helper.
- This supports a multi-stage keyed-digest-plus-provider-update construction, but does not yet establish a standard named MAC/KDF or the exact final output formula.

Static ELF/Thumb disassembly only. No runtime execution, dynamic validation, or APK modification.
