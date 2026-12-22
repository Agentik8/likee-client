# sign2 top-level generator calls: corrected global-object provenance — 2026-12-22

## Critical correction

The earlier first-call calculation at `0x23730` reversed the first two bytes of a little-endian literal. The correct result is that both principal calls pass the same global object, `0x55a44`.

### First call at 0x23730

- `0x23722`: loads the word at `0x23830`.
- Raw bytes at `0x23830`: `16 23 03 00`.
- Little-endian value: `0x00032316`.
- `0x2372a: add r1, pc`; Thumb PC is `0x2372e`.
- Result: `0x2372e + 0x32316 = 0x55a44`.
- `0x23730`: calls `0x24d98) with `r1=0x55a44`.

The previous value `0x00031623` and computed address `0x54d51` were incorrect.

### Second call at 0x23ed8

- `0x23ed0`: loads the word at `0x24124`.
- Raw bytes: `6e 1b 03 00` = `0x00031b6e`.
- `0x23ed2: add r1, pc`; Thumb PC is `0x23ed6`.
- Result: `0x23ed6 + 0x31b6e = 0x55a44`.
- `0x23ed8`: calls `0x24d98) with `r1=0x55a44`.

### Additional call at 0x242ea

- `0x242e2`: loads the word at `0x24634`.
- Raw bytes: `5c 17 03 00` = `0x0003175c`.
- `0x242e4: add r1, pc`; Thumb PC is `0x242e8`.
- Result: `0x242e8 + 0x3175c = 0x55a44`.
- `0x242ea`: calls `0x24d98) with `r1=0x55a44`.

## Consequence

The first and second principal generator calls use the same second argument, the asset-backed `libwbtable` object at `0x55a44). The additional call at `0x242ea` also uses that object. The alleged separate object at `0x54d51` was an endianness-calculation artifact.

The two descriptor payloads built at `0x23730` and `0x23ed8` retain the same visible 48-byte source provenance described in [shared descriptor source](sign2-shared-zero-span-two-generator-calls-2026-12-22.md). Their generated outputs are not yet proven equal; state-machine path and mutable-state effects remain to be reconstructed.

See [sign2 generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md) for the full audit. No runtime execution or signature-vector validation was performed.