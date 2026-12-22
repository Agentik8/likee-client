# sign2 span provenance: request-derived compact object vs generated 32-byte object — 2026-12-22

## Executive correction

The two spans passed to provider adapter `0x2c0f4` are not interchangeable:

- At `0x2390e`, the adapter receives a variable-length copy of a tagged object already held in local object `r4` (decoded into stack buffer `r8`), with length `r5`.
- At `0x2403e`, the adapter receives exactly 32 bytes from a second tagged object `r9`, copied into stack buffer `r4`. This second object is first produced by a call to `0x24d98` at `0x23ed8`, using a PC-relative static pointer and local descriptor `r11`.

The second 32-byte span is therefore a 32-byte prefix of a generated compact/tagged object, not yet proven to be a key, nonce, salt, or independent request field.

## First adapter call: 0x2390e

The code at `0x23876–0x238b8` decodes a tagged representation at object `r4`:
- reads the representation tag at `[r4]`;
- obtains its length from `[r4+4]` (or decodes inline length from the tag);
- obtains its data pointer from `[r4+8]` (or uses inline bytes at `r4+1`);
- copies exactly that length into stack buffer `r8`.

At `0x23900–0x2390e` it calls the provider adapter with:
- `r1 = r8`;
- `r2 = r5` (decoded length);
- `r0` = provider/interface object;
- additional stack arguments include the local output/context fields.

This is the variable-length span passed to `0x2bf44` by the adapter. The origin of the tagged object `r4` before this decode still needs to be followed further upstream in the state machine.

## Second adapter call: 0x2403e

The second object is prepared independently:
- At `0x23ed0–0x23ed8`, the code calls `0x24d98(r0=r9, r1=static_PC_relative_pointer, r2=r11)`.
- The output is stored as a tagged object at `r9`.
- At `0x23fba–0x23ffe`, the code decodes that tag, obtains its data pointer and length, and copies the full object payload into stack buffer `r4`.
- It checks `r5 >= 0x28` (40 bytes). Only on that branch does it proceed to the second provider call.
- It loads two words from offsets `+0x20` and `+0x24` of the copied payload and stores them at `r8+0` and `r8+4`.
- At `0x2403a–0x2403e`, it calls the adapter with `r1=r4`, `r2=0x20` (32 bytes).

Thus the exact second HMAC-helper input is the first 32 bytes of the copied payload of the object returned by `0x24d98`, conditional on the tagged payload having at least 40 bytes. The two words at payload offsets 0x20 and 0x24 are separately copied into `r8` for the subsequent provider update path.

## Adapter's post-helper update

For the second call, `0x2c0f4` preserves:
- adapter `r3` as a pointer used as the subsequent update data;
- stack argument 1 as the corresponding update length.

After `0x2bf44` succeeds, it calls provider method at `[provider+0x14]` with that pointer and length, then calls `0x2c068` for finalization.

At this call site those values are:
- update pointer = `r8+8`;
- update length = local value loaded from `[r7-0x34]` at `0x24032`.

The value stored at `r8+8` is part of the preceding local 64-byte context/work structure; its exact contents and semantic role remain unresolved. It must not be assumed to be the remaining 8 bytes of the 32-byte span.

## What this establishes

1. The second provider invocation's keyed-digest helper consumes a 32-byte prefix from a generated tagged object.
2. That object is produced by `0x24d98` from a static PC-relative input plus a local descriptor.
3. The same adapter invocation then performs another provider update using a separate pointer/length pair.
4. The semantic identity of the static input, generated object, 32-byte prefix, and subsequent update buffer remains unresolved.

## Next targets

- Resolve the PC-relative static pointer used at `0x23ed0` to its exact rodata bytes/string.
- Trace the descriptor `r11` setup and the flattened state machine path in `0x24d98`.
- Trace the first adapter call's tagged object `r4` producer.
- Determine the exact source and length stored in `r8+8` before the second adapter call.
- Only then label the spans as key/message/nonce/salt or claim a full sign2 input recipe.

No runtime execution or signature-vector validation was performed.
