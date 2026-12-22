# Native `sign2` recovery status — 2026-12-22

## Confirmed Java/RPC call boundary

The profile-puller HTTP fallback in the inspected Likee APK uses `SignUtil.sign2`. The Java layer builds the body from `qqa.marshallJson()`, obtains a service token from `vbs.G().Cf()`, reads elapsed realtime, and signs the UTF-8 bytes of:

```
body || token || elapsedRealtime
```

The native method returns bytes which Java hex-encodes. This describes the Java call boundary; it does not identify the complete native algorithm.

## Confirmed native components

- `getSignVersion()` returns 2; `getSignLen()` returns 64.
- The selected digest-provider descriptor is SHA-384 (48-byte standard digest mode).
- `0x31948` implements a custom-IV SHA-512-width operation with 64-byte output.
- The segment helper `0x2bbd8` frames data as tag, effective length, then data; inputs of 65 bytes or more are transformed through custom-IV variant 0 and represented as 64 bytes.
- `0x2bc7c` iterates 20-byte segment records into a 128-byte scratch buffer.
- `0x2bb88` registers a callback at `0x2be48`; its literals resolve to `/dev/urandom` and `rb`.
- `0x2bd3c` processes registered segments, finalizes an aggregate digest, then performs a separate custom-IV transform of a zero-filled 64-byte block.

## Asset-backed dispatcher input

The sign2 core uses `std::__call_once` to load `assets/libwbtable` into global object `0x55a44`. Constructor `0x24704` allocates a `0x55400)-byte backing buffer at object offset `+0x0c`; parser `0x24754` copies the complete asset payload after its four-byte header into that buffer.

All three identified calls to dispatcher `0x24d98` pass `r1=0x55a44`. The two principal calls also build their 48-byte descriptor payloads from the same visible local source block.

## New finding: exact inline source address

Dispatcher branches at `0x25648` and `0x25cf8` pass the saved input pointer to helper `0x26fa4`. The helper calculates an inline flag from the object's tag. For tag `8`, the calculation yields inline mode, and `0x2748c–0x27498` selects `object+1` rather than the pointer at `object+8`.

The parser contains tag-write handlers that assign `8` to the object. Thus the statically identified valid representation selects the 64-byte range:

```
[0x55a45, 0x55a85)
```

The helper copies those 64 bytes into scratch and invokes `0x31948` in place with variant 0.

The range crosses the global object's fields and includes the runtime heap pointer at `0x55a50` (object offset +0x0c), which points to the allocated table buffer. The bytes after the first 16 bytes lie in adjacent BSS. The pointer's runtime value and any runtime mutations to adjacent BSS have not been sampled. It is therefore too early to claim a complete static 64-byte vector or a deterministic cross-process result.

Full evidence: [sign2 inline 64-byte source selection](sign2-inline-64-byte-source-selection-2026-12-22.md). The window also overlaps the singleton flag at `0x55a54` and entropy-context object at `0x55a58`. The initializer at `0x206e4` belongs to a separate legacy `SignUtil_sign` path and is not directly called by sign2 core `0x234b0`; therefore the flag can be zero or one depending on earlier process activity. See [inline snapshot and legacy entropy initialization](sign2-inline-snapshot-legacy-entropy-init-boundary-2026-12-22.md).

## Interpretation limits

- These facts do not establish that the overall construction is HMAC-SHA-384.
- The semantic purpose of the random segment and its relationship to final output remain unresolved.
- The custom-IV 64-byte transform has not yet been connected byte-for-byte to the provider's 128-byte second-pass block.
- The final 40-character signature has not been reproduced.
- The old-sign/exchange-key mode switch has not been mapped to a runtime-selected branch.

## Remaining reverse-engineering targets

1. Reconstruct the exact parser branch sequence and metadata bytes written at object offsets +1..+5.
2. Resolve the 64-byte source window, including runtime heap-pointer value and any adjacent BSS writes.
3. Trace the transformed block into the dispatcher work area and onward to provider/segment assembly.
4. Recover the exact 128-byte provider working block and final 20-byte/40-hex output.
5. Validate against native test vectors; none have been run.

## Delivery status

No signer implementation has been added to the Android client. No APK has been built from this analysis. Evidence remains static reverse engineering only; a byte-for-byte compatible signer is not yet available.


## New collector/finalizer boundary

Static disassembly now documents the segment collector path: `0x2bbd8` registers tagged spans, normalizing any span of 65 bytes or more through custom-IV `0x31948` to 64 bytes; `0x2bc7c` iterates the 20-byte records and invokes their callbacks; `0x2bd3c` validates the record list, runs aggregate processing, clears/resets context, and applies a separate custom-IV transform to a zero-filled 64-byte block before copying output. This further rules out treating the native construction as one ordinary HMAC call. Full details: [segment collector and finalization boundary](sign2-segment-collector-finalization-boundary-2026-12-22.md).


## Bypass strategy: native signer reuse may avoid algorithm reimplementation

A feasibility assessment was added for two alternatives to a from-scratch sign2 implementation. Preferred first experiment: package the original ARM32 `libexchangekey.so`, its `libc++_shared.so` dependency, and exact `assets/libwbtable`; declare the original JNI class/method signatures; call native `setContext(applicationContext)` and configure `setUseOldSign` before `sign2`. This could reuse the original signer without reproducing the white-box algorithm. It remains untested; ARM32-only ABI support, missing `libc++_shared.so` in the trace archive, and mode/runtime prerequisites remain blockers.

A second option is the original YY/Linkd transport, which bypasses the HTTP fallback signature but requires the full SDK transport and authentication bootstrap. Neither option removes the service-token blocker. The current REST login reads `data.cookie`; the original PCS/LBS email-login response model has a distinct `serviceToken` field. There is no evidence that these values are interchangeable. Existing PCS/LBS notes identify `PCS_64EmailLoginReq` (URI 1060884) and a response carrying `serviceToken`, but the SDK service binding/transport remains unavailable in this client.

Assessment: pause deep sign2 algorithm reconstruction long enough to test native-library reuse and determine whether PCS/LBS auth can supply the service token. Details: [sign2 bypass feasibility](sign2-bypass-native-library-and-linkd-feasibility-2026-12-22.md).


## Repository build and service-token gate recheck

A repository audit confirms that the current custom `javac`/DEX/`aapt` build has no JNI bridge or native-library packaging, and the checked-in tree contains no `libexchangekey.so`, `libc++_shared.so`, or original `assets/libwbtable`. The packaging script could be extended, but the required binaries are not available in the checked-in inputs. The inspected signer is ARM32 only, so 32-bit ABI support is also a runtime constraint.

The authentication boundary is independent and remains decisive: the current client persists the REST `cookie` as `X-Auth-Token`, whereas the internal profile fallback expects the service token returned by the Likee/YY service context. The PCS email-login response model contains a distinct binary `serviceToken`, but the PCS/LBS binder/transport bootstrap is absent. Do not equate the REST cookie with this field.

Detailed repository audit and decision: [native signer reuse and service-token gate](native-signer-reuse-and-service-token-gate-2026-12-22.md). No JNI integration, PCS login transport, or runtime validation has been performed.


## PCS/LBS Binder bridge boundary confirmed

The extracted DEX contains the existing-account PIN login call `s23.c(...)` and the email bind path that obtains a service interface via `vbs.A()` before invoking `mba.cd(...)`. The concrete `s23`, `ktd`, `vbs`, and `mba` bridge definitions are absent from the exported source set. This confirms a Binder/service bootstrap dependency, but does not establish whether the missing implementation resides in another DEX, a separately packaged SDK, or a generated/native wrapper.

Detailed evidence: [PCS/LBS Binder bridge boundary audit](pcs-lbs-binder-bridge-boundary-2026-12-22.md). Do not invent Binder component names, transaction codes, or a raw PCS transport. No runtime validation was performed.


## Build status recheck — 2026-12-22

The standalone Likee Viewer APK build workflow completed successfully for commit `71dce2a5010fbcc62c9dae235fbcf2ac82a7c89c` (run `50962989869`). This confirms the current Java/DEX/aapt project still compiles and packages. It does **not** mean the native signer was integrated: no JNI bridge, native library packaging, PCS login transport, or `sign2` runtime test is part of this build. The full original-APK manifest/service inventory is being generated separately by trace workflow run `50963053201` and is still in progress.
