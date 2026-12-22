# sign2 dispatcher object full-layout correction — updated 2026-12-22

## Object identity and call contract

The dispatcher `0x24d98` receives the asset-backed global object at `0x55a44`. The calls at `0x23730`, `0x23ed8`, and `0x242ea` all pass this same address; the former `0x54d51` claim was an endianness error.

The call contract at `0x26fa4` is:
- `r0`: saved dispatcher object pointer;
- `r1`: destination/workspace pointer;
- `r2`: size/count parameter used by the transform.

Inside `0x26fa4), `r4` retains the object pointer. The function reads:
- byte at object `+0` as a representation tag;
- word at object `+4` as a length/representation field;
- word at object `+8` as an external data pointer when the representation is pointer-backed.

At `0x2748c–0x27498), it selects either the pointer from `[object+8]` or inline address `object+1`. It copies 64 bytes from the selected source into local scratch and passes that block to custom-IV transform `0x31948`.

## Producer path

The producer is no longer unknown at the call-graph level:
- init-array constructor `0x246d4` calls `0x24704(object=0x55a44)`;
- constructor allocates and clears a `0x55400)-byte backing buffer at object offset `+0x0c);
- sign2's `call_once` callback reaches asset loader `0x24640);
- the loader reads `assets/libwbtable` and calls `0x24754(object=0x55a44, asset_begin, asset_length));
- parser fills the backing allocation from the asset payload.

See [asset-backed global payload producer](sign2-asset-backed-global-payload-producer-2026-12-22.md) and [global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).

## Revised interpretation and remaining uncertainty

The object is a tagged compact data representation associated with an asset-backed table buffer. The helper's inline-versus-pointer selection is established, but the exact active tag and selected 64-byte source are not yet reconstructed. Do not assign a standard C++ string ABI or a semantic label such as key/nonce without further evidence.

The dispatcher also derives a scalar from object offsets `+0` and `+4` before later passing the same object to `0x26fa4`; the earlier scalar-only interpretation is superseded.

No runtime execution, dynamic memory inspection, or signature-vector validation was performed.