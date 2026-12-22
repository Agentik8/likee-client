# sign2 global-address reconciliation: the object base is 0x55a44 — 2026-12-22

## Result

The apparent two-byte conflict between `0x55a42` and `0x55a44` was caused by applying the aligned-PC rule to a 16-bit Thumb high-register `ADD Rd, PC`. For these instructions the architectural PC read is the instruction address + 4; it is not rounded down to a four-byte boundary. Recomputing the four call sites from the raw Thumb instructions gives the same object base, `0x55a44`.

This supersedes notes that identify the table-backed object base as `0x55a42`, including the previous overlap-audit hypothesis.

## Independent instruction-level calculations

### 1. Init-array constructor at 0x246d4

Instructions:
- `0x246d8: ldr r4, [pc, #0x1c]` loads literal word at `0x246f8`.
- Raw literal bytes `66 13 03 00` = `0x00031366`.
- `0x246da: add r4, pc` reads Thumb PC = `0x246de`.
- Result: `0x246de + 0x31366 = 0x55a44`.
- `0x246dc: mov r0, r4`; `0x246de: bl 0x24704`.

Thus constructor `0x24704` receives `r0 = 0x55a44`.

### 2. Asset-loader/parser call at 0x24660

Instructions:
- `0x2465a: ldr r0, [pc, #0x3c]` loads literal word at `0x24698`.
- Raw literal bytes `e4 13 03 00` = `0x000313e4`.
- `0x2465c: add r0, pc` reads Thumb PC = `0x24660`.
- Result: `0x24660 + 0x313e4 = 0x55a44`.
- `0x24660: bl 0x24754`.

Thus parser `0x24754` receives `r0 = 0x55a44`.

### 3. Dispatcher call at 0x242ea

Instructions:
- `0x242e2: ldr r1, [pc, #0x350]` loads literal word at `0x24634`.
- The literal value is `0x0003175c`.
- `0x242e4: add r1, pc` reads Thumb PC = `0x242e8`.
- Result: `0x242e8 + 0x3175c = 0x55a44`.
- `0x242ea: bl 0x24d98`.

Thus this dispatcher call receives `r1 = 0x55a44`.

### 4. Dispatcher call at 0x23ed8

Instructions:
- `0x23ed0: ldr r1, [pc, #0x250]` loads literal word at `0x24124`.
- Raw literal bytes `6e 1b 03 00` = `0x00031b6e`.
- `0x23ed2: add r1, pc` reads Thumb PC = `0x23ed6`.
- Result: `0x23ed6 + 0x31b6e = 0x55a44`.
- `0x23ed8: bl 0x24d98`.

Thus this dispatcher call also receives `r1 = 0x55a44`.

## Constructor and parser object layout agree

Constructor `0x24704`:
- zeroes object offsets `+0` and `+4` using `strd`;
- zeroes offset `+8`;
- allocates `0x55400` bytes;
- clears the allocation;
- stores its pointer at object offset `+0x0c`.

Parser `0x24754`:
- saves `r0) as the same object pointer in `r10`;
- uses `r10 + 0x0c` as the backing-buffer pointer slot;
- reads the asset payload and fills the object-backed buffer.

The absolute pointer slot is therefore `0x55a44 + 0x0c = 0x55a50` in both functions. This removes the previously alleged +2-byte field mismatch.

## Corrected dataflow

`init-array constructor 0x246d4`
`  -> object 0x55a44`
`  -> constructor 0x24704 allocates backing buffer at object+0x0c`
`call_once callback 0x24640`
`  -> AAssetManager reader`
`  -> parser 0x24754(object=0x55a44, asset bytes, length)`
`sign2 dispatcher 0x24d98`
`  -> called with input/global pointer 0x55a44 at 0x23ed8 and 0x242ea`
`  -> accesses the same object and its backing payload`

The prior claim that the table object was based at `0x55a42` is withdrawn. The previous report `sign2-global-address-overlap-audit-2026-12-22.md` is superseded: there is no two-byte overlap between two objects established by these call sites; the evidence points to one object at `0x55a44`.

## Confidence and remaining boundary

The four address calculations above are direct instruction/literal arithmetic from the archived `profile-exchangekey-disassembly-thumb.txt`, not inferred from earlier report prose. They establish the same object pointer at the constructor, asset parser, and both cited dispatcher calls.

The next unresolved work is no longer global-object identity. It is the exact parser output/tagged representation and the dispatcher state-machine read/write behavior, followed by end-to-end signature-vector validation. No runtime execution or signature-vector validation was performed.
