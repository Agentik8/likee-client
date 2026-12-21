# sign2 static-string and compact-string correction — 2026-12-22

## New literal resolution

The PC-relative literal used at 0x276d6 resolves to .rodata address 0x6468, whose bytes begin `database\0`.

The literal used by the error branch at 0x27700 resolves to .rodata address 0x66e3, beginning inside the message `crypto initialization failed\0`. The latter is an error string, not a second cryptographic input on the normal path.

## Corrected interpretation of 0x27620

At 0x276a8, 0x27620 calls 0x138e8 with the pointer/length pair extracted from its first input object. 0x138e8 is a compact-string constructor:
- lengths up to 10 bytes are stored inline with a tagged length byte;
- longer strings allocate storage and copy the bytes, with a trailing NUL.

This call does not perform cryptography and does not prove a call to a secret-password routine. The disassembler's inherited symbol label Java_sg_bigo_sdk_exchangekey_SignUtil_getSecPass is a misleading function-range label for this address.

If the resulting length equals 0x10, the routine converts the PC-relative C string `database` through 0x137a0 into another compact-string object at its local r10. 0x137a0 is also a compact-string constructor from a NUL-terminated C string: it calls strlen, stores short strings inline, and allocates/copies longer ones.

The `database` string is confirmed as a static string used in the length-16 branch. Its role in the full native signing state machine is not yet proven. Do not call it a salt, key, domain separator, or digest input without tracing its consumer.

## Provider wrapper path

The same branch selects provider descriptor index 4 at 0x276e0, initializes the three-field wrapper at 0x2beb4, and binds the descriptor using 0x2bef4. The wrapper contains:
- descriptor pointer at offset +0;
- provider context pointer at offset +4;
- allocated two-block buffer pointer at offset +8.

The 0x2bef4 routine calls descriptor method +0x20 to create the provider context and allocates two blocks of the descriptor's block size when requested. This is a provider/context wrapper, not a string or raw key.

## What remains unresolved

- The exact transformation performed by 0x24d98 before its result reaches 0x27620.
- Whether the `database` compact-string object is consumed later, and by which interface method.
- The relationship between the result of the HMAC-shaped helper call at 0x27790 and subsequent provider operations.
- The final 64-byte sign2 output path.

## Corrections to earlier notes

Earlier notes described the normal post-helper flow as processing a second static string. The 0x27700 literal is actually on an error branch. The separately resolved `database` literal is initialized before the keyed-digest call in the length-16 branch; its eventual consumer is not yet established. These distinctions supersede the earlier shorthand.

Static ELF/Thumb disassembly only. No runtime execution, dynamic validation, or APK modification.