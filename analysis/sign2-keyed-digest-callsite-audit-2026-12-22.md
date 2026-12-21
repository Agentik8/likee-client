# sign2 keyed-digest call-site audit — 2026-12-22

## Why this audit was needed

The helper at `0x2bf44` uses the byte constants `0x36` and `0x5c`, XORs a supplied byte span into two blocks, and performs inner/outer digest passes. This is structurally HMAC-like. However, calling it plain HMAC-SHA-384 with independent key and message inputs would overstate what the observed call signature proves.

## Direct caller at 0x27790

There is a direct BL call from the large state-machine routine at `0x27790` to `0x2bf44`.

Immediately before the call:
- `r0` is set from `r5` (the helper's state/provider wrapper);
- `r1` and `r2` are derived from the tagged byte-span object at `r9`;
- `r1` becomes either the inline data address `r9+1` or the external pointer stored in the object;
- `r2` becomes the corresponding byte length (the low-bit/tagged representation is decoded at `0x27778–0x2778c`).

Thus the caller passes one byte span and its length to the keyed-digest helper. The surrounding obfuscated state machine makes the higher-level semantic label of this span unresolved.

## What 0x2bf44 itself does

The helper:
1. obtains digest/provider parameters and methods from the wrapper passed in `r0`;
2. if the supplied span exceeds the provider block size, hashes it to a shorter normalized value;
3. constructs two blocks initialized with `0x36` and `0x5c`;
4. XORs the supplied/normalized byte material into both blocks;
5. initializes a digest, updates with the inner-pad block, then updates with the supplied byte span and finalizes;
6. initializes/updates the outer pass with the outer-pad block and inner digest, then finalizes.

This is strong evidence for an HMAC-shaped inner/outer keyed-digest construction. The observed register flow shows the same supplied span is used in the key-normalization/pad construction and in the inner update at this call site. There is no separate independent message pointer/length passed in registers to this invocation.

## Corrected conclusion

- The native code contains an HMAC-shaped construction using ipad/opad constants.
- The provider selected in the previously mapped path is SHA-384-family.
- The call at `0x27790` supplies one tagged byte span to this helper.
- It is not yet justified to describe the operation as conventional HMAC-SHA-384 over an independently supplied message under a separately supplied key.
- The semantic role and provenance of the byte span remain unknown because the caller is part of an obfuscated state machine.

## Remaining work

To characterize the actual operation, the next necessary static step is to trace the producer of the tagged span held in `r9` and determine whether it encodes a key, message, concatenated fields, or an already assembled signing input. The output/status path from `0x2bf44` also needs to be followed to determine whether its digest is final or intermediate.

No key bytes, credentials, or runtime-generated signatures were recovered. Static disassembly only; no device execution or dynamic validation was performed.
