# sign2 tagged input block to custom-IV transform — 2026-12-22

## Confirmed data path inside 0x26fa4

The two dispatcher call sites at `0x25648` and `0x25cf6` enter `0x26fa4` with the tagged object pointer as `r0`. Inside the helper:

1. It reads the tag byte at object `+0` and the representation word at `+4`.
2. At `0x2748c–0x27498`, it selects either the external pointer stored at object `+8` or the inline address `object + 1`.
3. The selected source is copied into a 64-byte local scratch block (vector stores at `0x2747c–0x27488`).
4. The helper calls `0x31948` with `r0 = scratch`, `r1 = 64`, `r2 = scratch`, and `r3 = 0` (call at `0x274b0`). This is the in-place variant-0 custom-IV SHA-512-width transform previously identified.
5. The transformed 64-byte block is then copied into the destination/work area supplied by the dispatcher call.

A second call site inside the same helper at `0x27126` also invokes `0x31948` with the same in-place 64-byte shape and selector zero. These are state-machine branches within `0x26fa4`; the disassembly does not establish that both execute in one invocation.

## What this establishes

- The tagged object at `0x55a44` supplies a 64-byte source block through either pointer-backed or inline representation.
- That source block is transformed in place by custom-IV SHA-512-width hashing (variant 0) before being copied into the caller's work area.
- The object is therefore directly upstream of a cryptographic transform in the sign2 dispatcher path.

## What it does not establish

- The producer/writer of the tagged object or the origin of its 64-byte source bytes.
- Whether the source is secret material, a challenge, a device-derived value, or another protocol input.
- Whether this transformed block is the same 128-byte block used by the separate provider finalization wrapper; no such identity is proven.
- A complete formula for the final 20-byte/40-hex sign2 output.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or APK modification.
