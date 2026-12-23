# Service-token integration decision — 2026-12-23

## Current Viewer authentication is not the YY/PCS service-token flow

`src/app/likeeviewer/Api.java` authenticates against the activity-flow REST endpoint:

`/likee-activity-flow-micro/accountApi/loginByEmailAndPwd`

It extracts only:
- `data.uid`
- `data.cookie`

The cookie is used as `X-Auth-Token` for the activity-flow REST API. It is not the token consumed by the original YY HTTP envelope.

The original profile HTTP path obtains its separate service token from `YYService` via `IYYConfig.Cf()`. If absent, `guj` queues the HTTP request and invokes `IAppUserManager.id(callback)` to request it through PCS.

## Why cross-app binding is not a viable Viewer implementation

The original `com.yy.sdk.service.YYService` component is declared non-exported in the reference APK. A separately installed `app.likeeviewer` cannot normally bind to that private service. Knowing the Binder descriptor or transaction ID does not bypass Android component export and UID isolation.

Do not attempt to retrieve the original app's private token through an unexported Binder endpoint, root-only shortcuts, or by reading its private storage. Do not copy a live user's service token into source code, assets, build logs, or a release APK.

## Confirmed PCS service-token request

- Binder interface: `com.yy.sdk.module.userinfo.IAppUserManager`
- Method: `id(o7b)`, transaction 27
- Request model: `video.like.b3j`
- Request URI: `0x13f61d` (decimal 1,308,189)
- Request fields: `z=active UID or visitor UID`, protocol sequence `y`, `x=48`, and `w=sg.bigo.sdk.network.util.y.w(context)`
- Transport: injected Titan `asa/e5b` implementation, selected by SDK startup configuration
- Response model: `video.like.c3j`, response URI `0x13f71d`
- On status 0/200, response bytes are persisted as `SDKUserData.token`.

The request is a binary PCS/Linkd protocol message, not a JSON POST to the activity-flow API. The Titan transport provider and startup wiring are part of the SDK runtime.

## Valid implementation paths

1. **Port the SDK runtime into Viewer.** This requires the relevant service/config/user-data classes, Titan bootstrap, provider selection, Linkd/ProtoX transport, protocol model registration, native dependencies, and lifecycle setup. The current repository contains the reverse-engineering reports and only the native signing bridge; it does not contain this complete runtime. This is a substantial integration, not a small token parser change.
2. **Use a documented public API from Likee/YY** that issues a service token or exposes video media URLs. No such public endpoint has been identified in the current evidence.
3. **Use a response field from the existing REST login only if runtime evidence proves it is present and semantically the YY service token.** The current Viewer code does not observe such a field; it extracts only UID and cookie. Do not assume a field name or silently substitute the cookie.

## Current implementation state

- The Viewer REST login cookie remains scoped to activity-flow REST requests.
- SIGN2 byte-to-lowercase-hex encoding is now matched to the original implementation.
- No service token has been obtained in Viewer.
- No `PCS_KKBatchGetVideoPost` request has been sent from Viewer.
- No server MP4 URL or playback success has been demonstrated.
- The Viewer must continue to use server-returned video URLs only; local-cache fallback is out of scope.

## Build metadata

The manifest and workflow were advanced to 0.6.9. The workflow now names the 0.6.9 artifact/release. A completed Actions run and published release have not yet been verified from this update.
