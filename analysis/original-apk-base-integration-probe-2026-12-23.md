# Original APK base integration probe — 2026-12-23

## Decision

The reference Likee APK is used as the base application, rather than stored as an asset inside Viewer. This keeps the original Application class, SDK runtime, private YYService, protocol models, native libraries and resources in one Android package boundary.

Reference APK:
- Likee 5.52.1, versionCode 7347.
- SHA-256: `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`.
- Original package: `video.like`.
- Application class: `com.yy.iheima.MyApplication`.
- Private service: `com.yy.sdk.service.YYService`, process `:service`.

## Why the original base is needed

The original SDK constructs an explicit local Intent for `YYService` and binds through `vbs`. The service is not exported, so a separate `app.likeeviewer` process cannot bind to it through ordinary cross-app IPC.

The original `MyApplication` is retained. It initializes the app/SDK runtime before Viewer activities start. The private service and its Binder facade remain in the same package as the SDK caller.

## Packaging implementation

The workflow uses a binary Android XML encoder to patch only `AndroidManifest.xml`; it does not rebuild the original resource table.

The build:
1. Downloads the reference APK and verifies its SHA-256.
2. Decodes the original binary manifest, adds Viewer activities and makes Viewer the only launcher entry.
3. Re-encodes the manifest while preserving numeric resource references.
4. Copies the original APK byte-for-byte, replaces only its manifest, and adds Viewer code as the next DEX (`classes42.dex`).
5. Verifies that `resources.arsc` and all 41 original DEX files are byte-identical to the reference APK.
6. Aligns and signs the experimental package.
7. Runs AAPT2 manifest validation and APK signature verification.

The original Java signer class already exists in the base APK. Viewer therefore calls `sg.bigo.sdk.exchangekey.SignUtil` reflectively and does not add a duplicate class to DEX 42.

## Runtime bridge and server-side video resolution

`src/app/likeeviewer/OriginalSdkBridge.java` now:

- Registers a callback with `video.like.vbs` and requests local `YYService` binding.
- Checks the SDK's bound state without reading or logging token contents.
- Calls `sg.bigo.live.manager.video.x.W(...)` for `USER_POST_VIDEO` (tab type 0), count 30, and the selected profile UID.
- Uses the original SDK callback interface `video.like.b0d` through a reflection proxy.
- Scans returned `m.x.common.pdata.VideoPost` objects for the selected `post_id`.
- Reads `VideoPost.video_url` (`h`), then `urls` (`n`), then `video_water_url` (`j`).
- Paginates using the last returned post ID, up to 10 pages.
- Accepts only an HTTPS server URL and never uses local-cache data.

The profile request is the original mode-0 HTTP fallback path through `enh.x().w(0,...)` and `guj`; the original SDK retains responsibility for its own token refresh, request envelope and signing. The Viewer does not copy a token into its own preferences or logs.

`MainActivity` passes the numeric profile UID to `PlayerActivity`. If the REST list has no MP4 URL, playback first tries the original profile RPC. Only if that request cannot provide the selected post does the existing server-side resolver fallback run. The local-cache playback entry point is removed from the experimental Viewer UI.

## Two experimental APK variants

### Original-package variant

- Package remains `video.like`.
- Useful for static inspection and controlled testing only.
- Re-signed, so it cannot update the official Likee installation in place.
- Must not be installed over the user's existing Likee app.

### Side-by-side clone variant

- Package: `app.likeeviewer.original`.
- Preserves original component class names as fully qualified `video.like.*` / `com.yy.*` names after package rename.
- Rewrites only package-local authorities and permissions; external queried package/provider names are retained.
- Removes the original launcher filter and makes Viewer MainActivity the only launcher entry.
- Intended to install alongside both official Likee (`video.like`) and the existing Viewer (`app.likeeviewer`).

Changing the package name can still affect SDK package/signature checks and the server's service-token policy. Successful packaging does not establish that the clone will receive a token.

## Build and verification status

- Original APK manifest/Application/YYService: confirmed from the reference APK.
- Binary manifest patch and AAPT2 validation: CI passed.
- Original resources and DEX preservation: CI passed.
- Original-package experimental APK: built.
- Side-by-side clone APK: built and downloaded for inspection.
  - Package: `app.likeeviewer.original`.
  - Size: 123,209,236 bytes.
  - SHA-256: `d2515ba75fcd38beecfd94d6b02375d6daeabc2ccb60de46fbfab9d9f961a190`.
  - CI artifact: `LikeeViewer-Clone-Experimental` from run `51414063046` (temporary artifact, not a public release).
- Original SDK profile RPC resolver: compiled into Viewer DEX.
- Runtime YYService bind: not yet tested on a device.
- Live service token: not yet confirmed in the clone.
- Server response containing a matching MP4 URL: not yet confirmed.
- Actual video playback: not yet verified.

The latest CI run after the launcher-filter adjustment is `51414063046`:
https://github.com/Agentik8/likee-client/actions/runs/51414063046

No experimental APK is published as a public release until runtime binding, a live server MP4 URL and actual playback are verified.
