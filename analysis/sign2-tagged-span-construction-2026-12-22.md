# sign2 tagged-span construction site — 2026-12-22

## Confirmed local construction

The tagged object consumed by `0x27620` is prepared in the caller's stack frame; it is not simply forwarded from an external API argument.

At `0x242e2–0x242ea`, the state-machine routine calls `0x24d98` with:

- `r0 = sp + 0x18`: destination object later passed to `0x27620`;
- `r1 = PC-relative address loaded from the literal at `0x24634`: static/configuration-side input pointer;
- `r2 = sp + 0x0c`: local parameter/descriptor structure.

Immediately afterwards, the routine proceeds through obfuscated state checks and, at `0x24388–0x24390`, calls `0x27620(sp+0x0c, sp+0x18)`. Thus the object normalized by `0x27620` is the output of the preceding `0x24d98` call.

The local structure at `sp+0x0c` is initialized immediately before the call. In the observed path it contains:
- a pointer at `sp+0x0c` to a heap-allocated 0x30-byte object (or a stack-local fallback object);
- a 32-bit value `0x20` at `sp+0x10`;
- a one-byte mode/tag value `0x31` at `sp+0x0c` in the heap-allocation path (the stack fallback writes zero to the first byte of its inline storage).

The allocation path initializes the 0x30-byte object with two 16-byte constant blocks and a trailing zero byte. The fallback path initializes an equivalent 0x20-byte inline region from constants and zeroes its final byte. These are inputs to `0x24d98`, not proven to be the final keyed-digest span.

## What this establishes

- The tagged span passed to `0x2bf44` is created by a native state-machine stage, via `0x24d98`.
- Its immediate inputs include a PC-relative static object and a local structure containing a 0x20 value plus a pointer/inline representation.
- `0x27620` then normalizes the object produced by `0x24d98`; it does not independently decide the semantic content.
- This is a stronger provenance chain than the prior finding that only identified the immediate tagged-span normalizer.

## Remaining uncertainty

The body of `0x24d98` is control-flow flattened and its state transitions have not yet been reduced to a reliable semantic transformation. The PC-relative literal target and the meaning of the local `0x20` field also remain unresolved. Consequently, the current evidence does not justify naming the resulting bytes as a key, message, nonce, or request payload.

The constants used to initialize the 0x30/0x20-byte input object are not, by themselves, evidence that the final span is a fixed key. They are merely initialization material passed into the state machine.

Static ELF/Thumb disassembly only. No runtime execution or dynamic validation.
