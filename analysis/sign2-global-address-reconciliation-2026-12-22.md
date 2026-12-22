# sign2 global-address reconciliation: the object base is 0x55a44 — updated 2026-12-22

## Result

The global object base is `0x55a44`. Constructor, parser, and all three relevant dispatcher call sites resolve to this same address. The earlier claim that the first dispatcher call used `0x54d51` was caused by reversing the first two bytes of a little-endian literal at `0x23830`.

## Instruction-level calculations

### 1. Init-array constructor at 0x246d4

- `0x246d8: ldr r4, [pc, #0x1c]` loads literal at `0x246f8`.
- Bytes `66 13 03 00` = `0x00031366`.
- `0x246da: add r4, pc` uses PC `0x246de`.
- Result: `0x246de + 0x31366 = 0x55a44`.
- The address is passed to constructor `0x24704`.

### 2. Asset-loader/parser call at 0x24660

- `0x2465a: ldr r0, [pc, #0x3c]` loads literal at `0x24698`.
- Bytes `e4 13 03 00` = `0x000313e4`.
- `0x2465c: add r0, pc` uses PC `0x24660`.
- Result: `0x24660 + 0x313e4 = 0x55a44`.
- The call at `0x24660` passes the address to parser `0x24754`.

### 3. First principal dispatcher call at 0x23730

- `0x23722` loads the literal at `0x23830`.
- Raw bytes `16 23 03 00` = little-endian `0x00032316`.
- `0x2372a: add r1, pc` uses PC `0x2372e`.
- Result: `0x2372e + 0x32316 = 0x55a44`.
- The call at `0x23730` passes `r1=0x55a44`.

### 4. Dispatcher call at 0x23ed8

- `0x23ed0` loads literal at `0x24124).
- Raw bytes `6e 1b 03 00` = `0x00031b6e`.
- `0x23ed2: add r1, pc` uses PC `0x23ed6`.
- Result: `0x23ed6 + 0x31b6e = 0x55a44`.
- The call at `0x23ed8` passes `r1=0x55a44).

### 5. Additional dispatcher call at 0x242ea

- `0x242e2` loads literal at `0x24634).
- Raw bytes `5c 17 03 00` = `0x0003175c`.
- `0x242e4: add r1, pc` uses PC `0x242e8`.
- Result: `0x242e8 + 0x3175c = 0x55a44`.
- The call at `0x242ea` passes `r1=0x55a44).

## Constructor and parser object layout

Constructor `0x24704):
- zeroes object offsets `+0), `+4), and `+8);
- allocates and clears `0x55400) bytes;
- stores the backing pointer at object offset `+0x0c).

Parser `0x24754):
- receives `r0=0x55a44);
- uses `r10+0x0c` as the backing-buffer pointer slot;
- reads the asset payload and fills the object-backed buffer.

The absolute pointer slot is `0x55a44 + 0x0c = 0x55a50).

## Corrected dataflow

`init-array constructor 0x246d4`
→ object `0x55a44`
→ constructor allocates backing buffer at object+0x0c
→ `call_once` callback `0x24640`
→ Android AssetManager reader
→ parser `0x24754(object=0x55a44, asset bytes, length)`
→ sign2 dispatcher `0x24d98`, called at `0x23730), `0x23ed8), and `0x242ea)
→ table-backed state-machine processing.

The earlier `0x54d51` claim is withdrawn. Full endianness correction: [sign2 generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).

## Remaining boundary

The global object identity and asset producer path are established. The active tagged representation, selected 64-byte source block, exact state-machine path, and end-to-end signature output remain unresolved. No runtime execution or signature-vector validation was performed.