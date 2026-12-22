# sign2 top-level generator calls: corrected second-argument provenance — 2026-12-22

## Critical correction

The two top-level calls to `0x24d98` do **not** pass the same second argument.

- First call at `0x23730`: `r1 = 0x54d51`.
- Second call at `0x23ed8`: `r1 = 0x55a44`, the asset-backed `libwbtable` global object.

The previous identical-input/statefulness conclusion is withdrawn.

## First call at 0x23730

Raw instructions:
- `0x23722: ldr r1, [pc, #0x10c]` loads the word at `0x23830`;
- bytes at `0x23830`: `23 16 03 00` = `0x00031623`;
- `0x2372a: add r1, pc`, Thumb PC = `0x2372e`;
- result: `0x2372e + 0x31623 = 0x54d51`;
- `0x23730: bl 0x24d98`, with `r0=r4`, `r1=0x54d51`, `r2=r5).

The descriptor in `r5` is pointer-backed: tag `0x41), length `0x30` (48), data pointer at +8, and a 48-byte copied payload.

### New identification of 0x54d51

The pointer is retained by dispatcher `0x24d98` and later passed as `r0` to helper `0x26fa4` at call site `0x2564a`.

Helper `0x26fa4` interprets it as a tagged compact-string-like object:
- byte at +0: representation/tag byte;
- word at +4: length-like field;
- word at +8: heap data pointer;
- inline payload begins at +1 on the inline branch.

The object resides in ELF `.relro_padding` NOBITS range `[0x548ac,0x55000)`; no relocation entry directly initializes address `0x54d51`. Its active tag, length, payload and producer are still unresolved.

Detailed register and helper evidence: [first generator input tagged object](sign2-first-generator-input-tagged-object-2026-12-22.md).

## Second call at 0x23ed8

Raw instructions:
- `0x23ed0: ldr r1, [pc, #0x250]` loads the word at `0x24124`;
- bytes at `0x24124`: `6e 1b 03 00` = `0x00031b6e`;
- `0x23ed2: add r1, pc`, Thumb PC = `0x23ed6`;
- result: `0x23ed6 + 0x31b6e = 0x55a44`;
- `0x23ed8: bl 0x24d98`, with `r0=r9`, `r1=0x55a44`, `r2=r11`.

This is the asset-backed `libwbtable` object initialized by the constructor/parser path.

## Consequence

The calls have matching descriptor shapes and visible 48-byte source provenance, but different second arguments:
1. `0x54d51`: tagged compact-string-like object in `.relro_padding`;
2. `0x55a44`: global table object populated from `assets/libwbtable`.

They are not identical-input invocations. Output equality or inequality is not established.

## Next target

Identify the producer/writer of the compact-string object at `0x54d51), recover its active tag/length/data, and trace the 64-byte transformation performed by `0x26fa4`. Then continue with the state-machine dataflow into the two provider adapter calls.

Static analysis only; no runtime execution or signature-vector validation was performed.
