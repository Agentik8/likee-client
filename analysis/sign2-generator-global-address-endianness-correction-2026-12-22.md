# sign2 generator global-address endianness correction — 2026-12-22

## Executive correction

The earlier address calculation for the first dispatcher call at `0x23730` was wrong because the 32-bit literal at `0x23830` was read with its first two bytes reversed.

The literal bytes in the archived ELF are:

```
16 23 03 00
```

As a little-endian 32-bit word this is `0x00032316`, not `0x00031623`.

The Thumb `ADD Rd, PC` at `0x2372a` reads PC as instruction address + 4, or `0x2372e`. Therefore:

```
0x2372e + 0x32316 = 0x55a44
```

The first call at `0x23730` consequently passes `r1 = 0x55a44`, not `0x54d51`.

## Independent raw-byte calculations

All three relevant call-site calculations resolve to the same global object:

| Call site | Literal address | Raw literal bytes | Little-endian value | PC used by ADD | Result |
|---|---:|---|---:|---:|---:|
| `0x23730` | `0x23830` | `16 23 03 00` | `0x32316` | `0x2372e` | `0x55a44` |
| `0x23ed8` | `0x24124` | `6e 1b 03 00` | `0x31b6e` | `0x23ed6` | `0x55a44` |
| `0x242ea` | `0x24634` | `5c 17 03 00` | `0x3175c` | `0x242e8` | `0x55a44` |

The literal bytes were read directly from `profile-libexchangekey.so`; the call and ADD addresses were cross-checked against `profile-exchangekey-disassembly-thumb.txt`.

## Consequences

1. There is no evidence for a first-call object at `0x54d51`. That address was produced solely by the incorrect byte-order interpretation.
2. The first call at `0x23730` and the call at `0x23ed8` both pass the asset-backed global object at `0x55a44`.
3. The call at `0x242ea` is a further branch/call site that also passes `0x55a44`.
4. The helper `0x26fa4` therefore consumes the tagged object at `0x55a44` on the previously misidentified first-call path as well.
5. The constructor at `0x24704` and the `libwbtable` parser at `0x24754` are the relevant initialization path for this object. The separate search for a writer of `0x54d51` was a false lead.

## What remains valid

The following findings remain supported independently of the incorrect first-call address:
- `0x55a44` is the global object initialized by constructor `0x24704`.
- sign2's `call_once` callback loads `assets/libwbtable` and invokes parser `0x24754` with object `0x55a44`.
- `0x26fa4` reads the object's tag/length/pointer representation and copies a 64-byte selected block before the custom-IV transform.
- The two descriptor payloads built at `0x23730` and `0x23ed8` have the same visible 48-byte source provenance on the documented path.

## Statefulness boundary

The two principal generator calls now have the same second argument (`0x55a44`) and matching visible descriptor provenance. This restores the structural basis for comparing their inputs. It does **not** prove their generated outputs are equal: path-dependent state, counters, output destination, and mutable local state still need to be modeled. No runtime vector has been checked.

## Superseded documents

The following earlier claims are incorrect and must not be used:
- `sign2-first-generator-input-tagged-object-2026-12-22.md`: the alleged tagged object at `0x54d51` does not follow from the literal.
- `sign2-top-level-generator-inputs-correction-2026-12-22.md`: its first-call address and different-input conclusion are wrong.
- `sign2-shared-zero-span-two-generator-calls-2026-12-22.md`: its claim that the two calls use different second arguments is wrong.
- `sign2-two-call-statefulness-proof-boundary-2026-12-22.md`: its withdrawal of the same-global-input premise was based on the same endianness error.

No runtime execution, dynamic memory inspection, or signature-vector validation was performed.
