# Native signer reuse and authentication gate — repository audit — 2026-12-22

## Executive result

The original native signer is a plausible way to avoid reimplementing the white-box algorithm, but it is not currently integrable from the checked-in project state. The repository contains neither `libexchangekey.so`, a matching `libc++_shared.so`, nor the original `assets/libwbtable` payload. The current build is a custom `javac`/DEX/`aapt` pipeline with no JNI packaging or native bridge code.

More importantly, reusing the signer would solve only the signature primitive. The current client's REST login returns a REST `cookie`; the original internal profile RPC requires a service token and sender UID supplied by the Likee/YY service context. The recovered PCS email-login response model includes a distinct binary `serviceToken`, but the client has no PCS/LBS transport/bootstrap.

## Repository audit

Checked on branch `main`:

- `build.sh` compiles `src/app/likeeviewer/*.java` with `javac`, runs `dalvik-exchange`, creates an APK using `aapt package`, and appends `classes.dex`.
- `AndroidManifest.xml` declares package `app.likeeviewer`, version 0.6.3, and no native-library loading or SDK service declaration.
- The recursive repository tree contains no `jniLibs`, `lib/armeabi-v7a`, `lib/arm64-v8a`, native `.so` files, or original Likee `assets/libwbtable`.
- `Api.java` implements the public REST transport and stores the REST token used in `X-Auth-Token`. It does not expose a PCS service token.
- `Session.java` persists only UID and that REST token.
- No Gradle/NDK project or JNI bridge class is present.

The custom APK pipeline could in principle be extended to insert native library and asset entries into the APK ZIP, but it cannot do so without the exact binary inputs. The JNI class/method bridge and ABI-specific packaging would also need to be added.

## Original signer reuse requirements

The original Likee 5.52.1 implementation is reported in the existing static trace as exporting JNI entry points for `SignUtil.sign2`, `setContext`, and `setUseOldSign`. Its Java wrapper loads `c++_shared` before `exchangekey`, supplies an Android application context, and calls the native signer.

Required binary/runtime inputs:

1. Exact ARM32 `libexchangekey.so` from the inspected APK.
2. ABI-compatible `libc++_shared.so`.
3. Exact `assets/libwbtable`, including its four-byte header.
4. JNI declarations matching the original exported symbol names and descriptors.
5. The correct old-sign/exchange-key mode selection.
6. A device/runtime that supports 32-bit ARM native libraries.

The inspected `libexchangekey.so` is ARM32 only. An ARM64-only Android runtime cannot load it. The signer has not been executed in this project, and the static report does not prove that setting the context and packaging the asset are sufficient for successful signing.

## Authentication gate: serviceToken is not the REST cookie

The original profile HTTP fallback obtains:

- service token from the internal Likee service context (`vbs.G().Cf()`);
- sender UID from the same service context (`yk3.A()`);
- sequence ID from the Linkd sequence provider;
- encoded RPC URI from the protocol helper;
- signature from `SignUtil.sign2`.

The current app's REST login path stores `uid` and `cookie`, then sends the cookie as `X-Auth-Token` to `api.like-video.com`. There is no evidence that this cookie can substitute for the internal service token.

The PCS/LBS extraction documents `PCS_64EmailLoginReq` (URI 1060884) and a response model containing a separate binary `serviceToken`. The same extraction shows that the existing-account PIN login calls `s23.c(...)` through the Likee SDK service bridge. It does not establish a working standalone transport: the bridge implementation, service bootstrap, protocol runtime, and required client/anti-ban metadata objects are not present in the client.

Thus the service-token acquisition problem is not solved by adding the native signer. A REST password login and a PCS email login are different protocol paths.

## Updated decision

Do not add speculative JNI code or a fake PCS request to the app yet. The immediate blocker is availability of the original native binaries and the PCS/YY session bootstrap.

Recommended order:

1. Restore the exact original native binary inputs to the build workspace/repository artifact store; verify ELF ABI and dependencies.
2. In parallel, trace the PCS password-login response path and the SDK service binding that makes `vbs.G()`, `yk3.A()`, and the Linkd sequence provider available.
3. Only after the session bootstrap is understood, add a minimal JNI wrapper and package the native assets.
4. Validate `sign2` against a known input/output vector before wiring the `welog_http2yy_ex` request.
5. Implement `PCS_KKBatchGetVideoPost` and verify that the server response contains a non-empty `VideoPost.videoUrl`.

## Status

- Original signer reuse: feasible in principle, not currently buildable from checked-in inputs.
- JNI bridge: not implemented.
- PCS/LBS password login and service-token extraction: protocol response model identified, transport not implemented.
- YY/Linkd transport: not implemented.
- Server-hosted video URL: still not obtained.
- No runtime validation was performed in this repository audit.


## Direct REST login source confirmation

A line-level check of `src/app/likeeviewer/Api.java` confirms the REST login behavior rather than merely inferring it from `Session.java`:

- `login(...)` posts to `/likee-activity-flow-micro/accountApi/loginByEmailAndPwd` or `loginByTelAndPwd`.
- On success it reads only `data.uid` and `data.cookie` (lines 466–489).
- It returns exactly the two-element pair `{uid, cookie}`; no `serviceToken` field is read or persisted.
- `Session.save(...)` stores that returned token as the client's REST session credential.

This confirms that the current login response handling cannot currently supply the internal PCS/YY service token. It does not prove that the server's REST JSON response lacks an additional field—the code simply does not inspect one. That distinction remains important: a server-side `serviceToken` field must not be assumed present without an observed response.
