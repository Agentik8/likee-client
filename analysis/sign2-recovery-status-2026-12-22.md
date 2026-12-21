# Native `sign2` recovery status — 2026-12-22

## Confirmed call path

The profile-puller HTTP fallback in the inspected Likee APK uses `SignUtil.sign2`. Its request envelope is assembled in Java by `video.like.guj`; the signed input is not the same as the separate legacy `video.like.ifj` HTTP signing path.

For the profile-puller route, the Java layer builds the body from `qqa.marshallJson()`, obtains a service token from `vbs.G().Cf()`, reads elapsed realtime, and computes the signature over the UTF-8 bytes of:

```
body || token || elapsedRealtime
```

The native method returns bytes which the Java layer hex-encodes. This describes the Java call boundary; it does not identify the native algorithm.

## Confirmed native components

- `getSignVersion()` returns 2 in the inspected APK.
- `getSignLen()` returns 64.
- The selected digest-provider descriptor is SHA-384 (48-byte standard digest mode).
- The native library also has a custom-IV SHA-512-width operation at `0x31948`: it installs one of two embedded 64-byte initial states, hashes the supplied input, and writes 64 output bytes.
- The segment helper `0x2bbd8` frames data as one-byte tag, one-byte effective length, then data. Inputs of 65 bytes or more are first transformed through custom-IV variant 0 and represented as 64 bytes.
- `0x2bc7c` iterates 20-byte segment records and invokes their callbacks into a 128-byte scratch buffer.
- `0x2bb88` registers a callback at Thumb address `0x2be48`. Its resolved literals are `/dev/urandom` and `rb`; it reads the requested number of random bytes with `fread`.
- `0x2bd3c` processes the registered segments, finalizes an aggregate digest, then performs a separate custom-IV transform of a zero-filled 64-byte block before returning its working output.

## Interpretation limits

These facts do **not** establish that the overall construction is HMAC-SHA-384. The static evidence does not yet show the complete key/data flow, the semantic purpose of the random segment, the full assembly of the 64-byte block transformed in `0x26fa4`, or how the segment accumulator output is combined with the rest of `sign2`.

The earlier shorthand that described the embedded constants as message prefixes, secret keys, or HMAC pads is withdrawn. They are custom initial-state material. The random callback is an entropy source, not a persistent credential file.

## Remaining reverse-engineering targets

1. Recover every caller of the segment-registration helper and identify all registered callback sources.
2. Trace the record fields at offsets `+0x0c` and `+0x10` to determine chunk limits and record semantics.
3. Reconstruct the complete caller-side data flow into `0x26fa4`, including the pointer-versus-inline representation and the later block copies.
4. Trace the return value of `0x2bd3c` into the final `sign2` result.
5. Map the old-sign/exchange-key mode switch to the exact native branch selected at runtime.

## Delivery status

No signer implementation has been added to the Android client. No APK has been built from this analysis. The current evidence is static reverse engineering only; a byte-for-byte compatible signer is not yet available.
