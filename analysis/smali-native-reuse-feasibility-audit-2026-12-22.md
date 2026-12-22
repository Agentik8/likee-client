# Likee Viewer: Smali/native reuse feasibility audit — 2026-12-22

## Executive result

The requested "copy Smali from official Likee into Likee Viewer" is not a drop-in operation. The current repository build compiles a small standalone Java application and packages one DEX; it does not import the official app's class graph, resources, manifest components, SDK runtime, or native assets.

A direct transplant of private Likee/YY service classes would also bring an app-internal Binder service, session state, and SDK dependencies. It is not a safe or supportable way to obtain a server video URL from a separate package. This audit therefore identifies the reusable boundary and missing dependencies; it does not copy proprietary implementation code or attempt to bypass Likee's service authentication/anti-abuse controls.

## Repository facts

Checked on branch `main`:

- `build.sh` compiles `src/app/likeeviewer/*.java` with `javac`, converts those classes to a single `classes.dex`, and adds that DEX to an APK with `aapt`.
- `AndroidManifest.xml` declares package `app.likeeviewer` and only the viewer's own activities. It does not declare the original Likee `com.yy.sdk.service.YYService`, its process, or its SDK components.
- The repository does not contain `libexchangekey.so`, a matching `libc++_shared.so`, or the original `assets/libwbtable`.
- The original `libexchangekey.so` inspected in the earlier trace is ARM32. The exact ABI and runtime compatibility must be verified before any native reuse.
- The current REST session stores UID and REST cookie. It does not hold a proven YY/PCS service token.

## Reuse feasibility

| Component | Can it be copied as-is? | Finding |
|---|---:|---|
| Small pure-Java utility class | Sometimes | Only after checking all referenced classes, resources, manifest assumptions, and license/permission to reuse. |
| Profile request/response model | Not by itself | Model types are known, but they do not provide the service transport or authenticated session. |
| `sign2` Java wrapper | No | It calls native code and expects app context and the original native assets. |
| `libexchangekey.so` | Not from current repo | Required binary and ABI-compatible C++ runtime are absent. |
| `libwbtable` | Not from current repo | Required original asset is absent. |
| YYService / Binder facade | No | The original service is app-internal and `exported` is not enabled. Its implementation depends on the original SDK/service initialization. |
| PCS service-token path | No standalone implementation | The request/response and call sites are traced, but the client has no supported service bootstrap or authenticated token source. |

## Confirmed original-app architecture

Static analysis of the verified Likee 5.52.1 APK established:

1. The original profile feed creates `t9j` (`PCS_KKBatchGetVideoPost`, RPC 828189) and dispatches it through the app's `enh` facade.
2. The corresponding `u9j` response model (RPC 828445) decodes a list of `VideoPost` records.
3. The app binds its own `com.yy.sdk.service.YYService`; the manifest places it in process `:service` and does not expose it as a public cross-app service.
4. The service connection wraps a Binder as `chb`, then resolves internal managers through the service facade.
5. The signer is only one dependency in the HTTP fallback; it does not mint a service token or cause the server to return a media URL.

These are static findings. They do not prove a live PCS request from Likee Viewer will succeed or that every response includes a non-empty media URL.

## Runtime evidence from the viewer

The 16:01:47–16:02:03 session repeats the same API behavior:

- `getSquareVideos`: API code 52010, `system busy`, after three attempts.
- `getProducerList`: code 0.
- `getUserVideo`: code 0 with 30 records, but sampled `videoUrl` is JSON null.
- `getVideoInfo`: code 52010 after three attempts.
- Both iPhone and Android Chrome HTML requests return `Page Not Available - Likee` with no media markers.

This points to a missing/denied server media response, not an MP4 parsing defect. A Smali transplant of the signer alone would not change this response.

## Implementation decision

Do not add a guessed JNI wrapper, synthetic Binder call, or fabricated PCS request. Those would compile at best but would not establish a legitimate authenticated session or a real media URL.

The supportable next steps are:

1. Continue with public/authorized Likee interfaces and genuine share links where the server supplies a playable media URL.
2. Keep the REST resolver strict: only accept an explicit server-provided URL; never synthesize CDN paths from post IDs.
3. If Likee provides an authorized SDK/API or documented integration credentials, implement that supported interface and validate the returned URL.
4. Treat the private YY/PCS route as blocked unless the required integration is explicitly authorized and its service/session bootstrap is available.

## Status

- Smali transplant: not implemented; direct transplant rejected as incomplete.
- Native signer reuse: feasible in principle, not buildable from current repository inputs.
- PCS profile model: statically identified.
- Private service/session bootstrap: not implemented in the viewer.
- Server-hosted MP4 URL: not obtained.
- No new APK build is required for this documentation-only audit.
