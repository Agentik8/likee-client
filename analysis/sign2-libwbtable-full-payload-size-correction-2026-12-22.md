# Critical correction: libwbtable allocation and parser copy are 0x55400 bytes — 2026-12-22

## Allocation and copy size

Previous notes interpreted the Thumb constant as `0x5400) because they read only the `movw` half and missed the following `movt #0x5`.

Both constructor and parser form the full 32-bit value:

```
movw ..., #0x5400
movt ..., #0x5
```

Therefore the value is `0x55400` (349,184 bytes).

### Constructor 0x24704

At `0x2470c–0x24718), the constructor forms `r5=0x55400`, allocates exactly 349,184 bytes, clears the full region, and stores the pointer at global object offset `+0x0c).

### Parser 0x24754

At `0x2475e–0x24766), the parser forms `r4=0x55400`. It requires at least `0x55404` input bytes (four-byte header plus payload), then copies:

`asset[4 : 4 + 0x55400] -> backing_buffer[0 : 0x55400]`.

The extracted asset is exactly `0x55404` bytes, so the entire payload after the four-byte header is copied. There is no 0x50000-byte tail left unused.

## Correct global-object address

The global object base is **`0x55a44`**, not `0x55a42`. Constructor `0x24704`, parser `0x24754), and dispatcher call sites at `0x23730`, `0x23ed8`, and `0x242ea` all resolve to `0x55a44`.

The former `0x54d51` first-call claim was a separate endianness error: bytes `16 23 03 00` at literal `0x23830` decode to `0x00032316`, yielding `0x2372e + 0x32316 = 0x55a44`. See [generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).

## Consequence for sign2

The sign2 state machine `0x24d98` reads from this same global object's backing buffer. Table accesses include offsets such as:
- `0x1200`;
- `0x25400), `0x35400), and `0x45400);
- computed multidimensional offsets using shifts `<<14`, `<<10`, and `<<8`.

These offsets lie within the allocated `0x55400)-byte payload. The state machine uses the copied asset for indexed reads and generated-object construction.

## Remaining work

The full asset payload and global object identity are established. The exact active tagged representation, selected 64-byte block, complete state-machine branch sequence, generated 32-byte provider span, and final signature still require reconstruction and vector validation.

No runtime execution or signature-vector validation was performed.