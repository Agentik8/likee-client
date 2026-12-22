# sign2 inline block: asset-header bytes and exact prefix — 2026-12-22

## Finding

Parser state handler `0x24c84` writes the four-byte asset header into the global object immediately before the inline-source block is selected in the sign2 path.

The parser setup stores:
- `begin` at `[sp+0x0c]`;
- `begin+4` at `[sp+0x08]`;
- `object+2` at `[sp+0x10]`.

At `0x24cce–0x24cfa`, the parser loads the 32-bit word at `begin` and splits it into:
- low byte at local `[r7-0x51]`;
- middle halfword at `[sp+0x30]`;
- high byte at `[sp+0x32]`.

At `0x24c84–0x24ca8`, the handler:
- writes tag `8` at object +0;
- writes the low header byte at object +1;
- writes the middle halfword at object +2..+3;
- writes the high header byte at object +4;
- writes zero at object +5.

The archived asset begins with bytes `f6 38 82 06`. Therefore, **if this handler is taken on the successful asset-parse path**, the first bytes of the 64-byte inline source selected at `object+1` are:

```text
f6 38 82 06 00 00 00 00 00 00 00 ...
```

The first 11 bytes of that source are thus statically determined under that branch condition. The next four bytes (source offsets 11..14) are the runtime allocation pointer stored at object +0x0c (absolute address `0x55a50`); the remaining bytes extend into adjacent BSS.

## Relation to the 64-byte transform

For tag `8`, helper `0x26fa4` selects `object+1`, i.e. `0x55a45`, and copies exactly 64 bytes from `[0x55a45,0x55a85)` before calling custom-IV transform `0x31948`.

The complete address and inline-selection proof is in [sign2 inline 64-byte source selection](sign2-inline-64-byte-source-selection-2026-12-22.md).

## Evidence boundary

The parser's initial length predicate is computed from `length - 0x55404` using CLZ and a shift, and the archived asset length is exactly `0x55404`. This is consistent with the successful exact-size path. However, the flattened state machine has not been executed, so this report does not claim that `0x24c84` was dynamically observed during a real sign2 call.

The four-byte header and the static store sequence are proven; the exact runtime branch, allocation pointer bytes, adjacent BSS contents, and final transformed output remain unverified.
