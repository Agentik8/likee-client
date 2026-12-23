# Original APK base integration probe — 2026-12-23

## Decision

Do not place the reference APK in Viewer assets and attempt to load it as a nested application. Instead, test the opposite packaging model: use the verified Likee 5.52.1 APK as the base APK, preserve its original Application/SDK/runtime/resources/native libraries, and inject the existing Viewer Java code as an additional DEX plus manifest activities.

This is the most direct way to retain the original app's private YYService inside the same Android package/process boundary as the SDK caller.

## Evidence from the reference APK

Reference APK:
- Version: Likee 5.52.1, versionCode 7347.
- SHA-256: ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7.
- Manifest package: video.like.
- Application class: com.yy.iheima.MyApplication.
- Service: com.yy.sdk.service.YYService, process :service; android:exported is omitted, so it is not exported by default.

### Service binding is package-local

The decompiled video.like.vbs implementation constructs the explicit component using new Intent(gn0.w(), YYService.class) and calls gn0.w().bindService(intent, connection, 65).

The service's onBind() obtains the service-side cas object from vbs.E() and returns its Binder. This means the SDK does not need an exported cross-app endpoint when the service implementation and caller are packaged together.

### SDK startup is not just the service class

The original MyApplication extends BaseApplication. Its attachBaseContext() initializes process-specific application components and SDK prerequisites. Its onCreate() registers service providers, initializes the process component and starts application initialization.

After binding, vbs initializes its manager proxies, invokes service callbacks, starts network/runtime components and calls guj.a().b(context). Copying only YYService, vbs, or the request models would therefore be incomplete.

### Token and profile request path

- vbs.A() returns the app-user-manager Binder facade.
- vbs.G() returns the YY config facade.
- guj requests token refresh through vbs.A().id(callback) when the HTTP RPC has no token.
- The profile RPC uses PCS_KKBatchGetVideoPost (t9j) and parses VideoPost.video_url from the response model u9j.

The current Viewer REST cookie is not a substitute for this SDK token.

## Why the first experiment uses the original package

The first probe deliberately retains package video.like. This preserves package-dependent startup behavior and the SDK's original application identity while testing whether Viewer code can coexist in an additional DEX and call the private service locally.

The probe adds:
- Viewer activities to the original manifest;
- Viewer Java classes as the next DEX after the original multidex set;
- a reflection-only OriginalSdkBridge that requests a local YYService bind and logs only connection status.

It does not print, persist, or transmit the token. It does not change the existing REST authentication path or enable local-cache playback.

## Important installation limitation

The experimental APK retains package video.like. It cannot be installed side-by-side with the official Likee app. Because the probe is re-signed, it cannot update the official installation in place either; installing it on a physical device would require removing the official app first and could lose its private app data.

Therefore the CI artifact is for packaging/inspection only at this stage. Do not install it over the user's existing Likee installation.

A later side-by-side build would need to rename the package to app.likeeviewer and validate all package/signature-dependent checks, authorities, device identity inputs and server acceptance. That is a separate compatibility gate, not assumed to work.

## Probe workflow

.github/workflows/probe-original-apk-base.yml:
1. Downloads the reference APK and verifies its SHA-256.
2. Decodes its binary manifest/resources while keeping original DEX opaque.
3. Adds Viewer activities while preserving com.yy.iheima.MyApplication.
4. Rebuilds the APK and restores the original DEX files byte-for-byte.
5. Compiles Viewer source into the next DEX.
6. Aligns/signs the experimental artifact and uploads it as a short-lived CI artifact, not a public release.

## Success criteria

Packaging success alone is not a playback fix. The next runtime checks are:
1. Viewer launcher activity starts under the original Application class.
2. OriginalSdkBridge receives onYYServiceBound(true).
3. The SDK can obtain a nonempty service token (only length/status may be logged).
4. A PCS_KKBatchGetVideoPost request for a known public post returns a nonempty video_url.
5. The URL is fetched as MP4 and played by the Viewer player.

No step beyond static source confirmation has been runtime-validated yet.

## Current status

- Original APK manifest/Application/YYService: confirmed.
- Local service-binding implementation: confirmed in source.
- Viewer-in-original-APK packaging probe: implemented on experimental branch; CI build pending.
- Runtime YYService bind: not yet tested.
- Live service token: not obtained in Viewer.
- Server MP4 and playback: not verified.