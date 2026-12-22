# sign2 tagged input block to custom-IV transform — updated 2026-12-22

## Confirmed data path inside 0x26fa4

The dispatcher enters `0x26fa4` from state-machine branches at `0x25648) and `0x25cf6`. The object pointer is the asset-backed global `0x55a44`.

Inside the helper:

1. It reads the tag byte at object `+0` and the representation/length word at `+4`.
2. At `0x2748c–0x27498`, it selects either the external pointer stored at object `+8` or the inline address `object + 1`.
3. It copies a 64-byte block from the selected source into local scratch.
4. It calls `0x31948` with `r0=scratch`, `r1=64`, `r2=scratch`, and `r3=0` at `0x274b0`. This is the in-place variant-0 custom-IV SHA-512-width transform.
5. The transformed block is copied into the destination/work area supplied by the dispatcher.

A second call site inside the helper at `0x27126` also invokes `0x31948` with the same in-place 64-byte shape and selector zero. These are state-machine branches; the disassembly does not establish that both execute in one invocation.

## Producer boundary now closed

The object is initialized by constructor `0x24704` at global address `0x55a44`. The sign2 `call_once` callback invokes asset loader `0x24640`, which reads `assets/libwbtable` and calls parser `0x24754(object=0x55a44, asset_begin, asset_length)`. The parser fills the object's `+0x0c) backing allocation with the full `0x55400)-byte asset payload.

The previous statement that the producer/writer of the object was unknown is superseded. What remains unresolved is the active parser representation/tag and the exact 64-byte source selected by `0x26fa4`.

## What this establishes

- The object consumed by `0x26fa4` is the same `0x55a44` global initialized from `assets/libwbtable`.
- Its selected 64-byte source is transformed in place by custom-IV variant 0 before being copied to the caller's work area.
- The global asset backing buffer is also read by the table-driven state machine.

## What it does not establish

- The active tag value and whether the selected source is inline or pointer-backed on the sign2 path.
- The exact 64 bytes copied by `0x26fa4`.
- Whether the transformed 64-byte block is the same data as the separate 128-byte provider finalization block; no identity is proven.
- A complete formula for the final 20-byte/40-hex sign2 output.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or APK modification.