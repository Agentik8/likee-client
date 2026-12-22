# Avoiding a full sign2 reimplementation — feasibility assessment — 2026-12-22

## Executive conclusion

Yes. Full reverse engineering of `SignUtil.sign2` may be avoidable. The most direct alternative is to call the original Likee native implementation from this client rather than reimplementing its algorithm. A second alternative is to use the original YY/Linkd transport and avoid the HTTP fallback signature entirely.

Neither alternative currently removes the authentication/transport problem: the client has a REST account cookie, while the profile RPC HTTP envelope expects an internal service token, sender UID, sequence ID and URI encoding from the Likee/YY runtime. No evidence currently establishes that the REST `cookie` is interchangeable with the internal service token.

## Option A — Reuse the original native signer (preferred first experiment)

The inspected Likee 5.52.1 APK exposes these JNI methods in `libexchangekey.so`:

- `Java_sg_bigo_sdk_exchangekey_SignUtil_sign2`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_setContext`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_setUseOldSign`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_getSignVersion`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_getSignLen`

The Java declaration in the original app is `SignUtil.sign2(byte[]) -> byte[]`. Its class initializer loads `c++_shared` and `exchangekey`, passes the Android `Context` to native `setContext(Context)`, then selects the old-sign mode with `setUseOldSign(boolean)`. The native library opens the packaged asset `libwbtable` through `AAssetManager` during its sign2 initialization path.

The trace archive contains the exact ARM32 `libexchangekey.so` and `libwbtable` asset payload. ELF inspection confirms it is ARM 32-bit, Android API 21, and depends on `libc++_shared.so` in addition to Android system libraries (`liblog`, `libandroid`, `libc`, `libm`, `libdl`).

### Integration requirements

1. Package the original `libexchangekey.so` under `lib/armeabi-v7a/`.
2. Package a compatible `libc++_shared.so` for the same ABI (the original APK loaded it explicitly).
3. Add `assets/libwbtable` with the exact original bytes, including the four-byte header.
4. Add a Java bridge class with the exact JNI package/class/method signatures (`sg.bigo.sdk.exchangekey.SignUtil`) or otherwise preserve the exported JNI symbol names.
5. Call `System.loadLibrary("c++_shared")`, then `System.loadLibrary("exchangekey")`; call `setContext(applicationContext)` before `sign2`.
6. Match the original app's `setUseOldSign` configuration. The correct mode is not inferred from the current REST login.
7. Validate native initialization and a known signature vector before enabling the HTTP fallback.

### Limitations and risks

- The recovered library is ARM32 only. A 64-bit-only Android device cannot load it. An ARM64 version from a matching Likee release would be needed for such devices.
- `libc++_shared.so` is a required dependency and is not present in the current signature trace archive. It must be obtained from the matching original APK or a compatible NDK runtime.
- The native signer may require additional state set by the original SDK, especially the old-sign/white-box mode selection. `setContext` and the asset alone are not yet proven sufficient.
- This route reuses proprietary native code and must be treated as a compatibility experiment, not as a portable or stable API.
- Even if signing works, it does not produce the service token, sender UID, sequence ID or URI encoding needed by `welog_http2yy_ex`.

## Option B — Use YY/Linkd transport (avoids HTTP sign2)

The original dispatcher `video.like.enh` can send `PCS_KKBatchGetVideoPost` over YY/Linkd when the service connection is available; HTTP fallback is selected when that route is unavailable/unsupported. A working Linkd client would avoid constructing the HTTP fallback's `sign2` envelope.

This is not currently the lower-cost path for Likee Viewer. It requires the YY/Linkd connection lifecycle, authentication/session establishment, sequence management, RPC framing, and the original response codec. The existing app currently implements only the public REST account/session flow and does not embed the YY SDK transport.

## Authentication blocker common to both routes

The existing `Api.login()` reads `data.uid` and `data.cookie` from `loginByEmailAndPwd` / `loginByTelAndPwd`. The original internal RPC HTTP fallback obtains a service token through `vbs.G().Cf()` and sender identity through `yk3.A()`. The profile protocol notes do not establish that the REST cookie equals this internal service token. The original PCS/LBS authentication response models include a distinct `serviceToken` field, so the two values must not be conflated without evidence.

Therefore, the next bypass-track task is to inspect the existing PCS/LBS login and session bootstrap findings for a way to obtain the service token using the credentials/session already supported by the client. If that token can be obtained, native-library reuse is the preferred signing route. If it cannot, the blocker is authentication/session transport rather than the SHA/white-box algorithm.

## Recommendation

Do not spend more time reproducing every internal `sign2` transformation until the following cheap feasibility checks are completed:

1. Verify availability of a matching `libc++_shared.so` and ARM32 support on the target build.
2. Verify whether `setContext()` plus the exact `libwbtable` asset initializes and runs `sign2` in a minimal JNI bridge.
3. Trace the PCS/LBS service-token acquisition path and determine whether the current account login can obtain the required service token.

If checks 1–2 pass but check 3 fails, stop native signer integration and prioritize service authentication or Linkd transport. If check 3 passes, reuse the native signer and skip algorithm reimplementation.

## Status

No APK integration has been committed and no native signer invocation has been executed. This is a static feasibility assessment only.
