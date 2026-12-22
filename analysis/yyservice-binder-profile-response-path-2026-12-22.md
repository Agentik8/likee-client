# Original Likee profile PCS: Binder bridge and response handoff

Date: 2026-12-22

Reference: Likee Android 5.52.1, package `video.like`, versionCode 7347. The reference APK is downloaded by the trace workflow and checked against SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`.

This note records static decompilation evidence. It does not claim that the request was executed successfully or that a playable URL was returned.

## 1. Application-to-service binding is explicit

In `video.like.vbs`:

- `B()` creates an explicit `Intent(gn0.w(), YYService.class)`.
- It adds `FromYYGlobal=true`.
- It calls `bindService(intent, connection, 65)`.
- `C()` invokes `B()` unless the Binder is already alive and the service-ready flag is set.
- The service connection's `onServiceConnected` wraps the incoming Binder using `chb.z.y(iBinder)`, stores it in the static client field, then performs client initialization.
- `W()` tests both Binder liveness and the initialized flag.

The service is app-internal: the manifest declares `com.yy.sdk.service.YYService` in process `:service`; `exported` is not explicitly enabled.

## 2. Binder endpoint and service facade

In `com.yy.sdk.service.YYService.onBind()`:

- It obtains the service-side object using `(cas) vbs.E()`.
- It returns that `cas` object as the Binder.

The client wrapper `video.like.chb` uses Binder interface descriptor `com.yy.sdk.client.IYYClient`. Its proxy methods issue numbered Binder transactions. For example, the interface includes methods for retrieving manager binders by class name and for Linkd-related operations. This confirms a real Binder IPC boundary rather than a placeholder or an HTTP-only abstraction.

In `vbs.V(String)`, a service facade registry is configured. The registry associates manager interfaces such as `dhb`, `mba`, `rja`, `uea`, and others with proxy/adaptor objects. The code creates a `cas` client-side object and calls `b2()` to initialize it.

Important distinction: this establishes the Binder client/service architecture. It does not yet identify which exact `IYYClient` transaction carries `PCS_KKBatchGetVideoPost`.

## 3. Profile request and response handoff

The profile puller calls `sg.bigo.live.manager.video.x.W(...)`. That method:

1. Constructs `t9j`.
2. Sets UID, tab type, count, and `last_postId` cursor.
3. Adds the supported request flags to `otherValue`.
4. Calls `enh.x().w(0, t9jVar, new l(...))`.

The request model `video.like.t9j` identifies itself as RPC 828189, `PCS_KKBatchGetVideoPost`. Its JSON representation includes `uid`, `seqId`, `tabType`, `count`, `last_postId`, `platform`, `clientVersionCode`, and `otherValue`.

The response model `video.like.u9j` identifies itself as RPC 828445, `PCS_KKBatchGetVideoPostRes`. Its decoder:

- Reads the response status/code.
- Reads `result.uid`, `result.seqId`, and `result.tabType`.
- Iterates `result.posts`, constructing one `m.x.common.pdata.VideoPost` per item and calling `VideoPost.unMarshallJson(...)`.
- Retains `otherVal`.

The request callback `sg.bigo.live.manager.video.x.l` receives `u9j`. It forwards the response status, post list, and `otherVal` to `kvd.J(...)`. The callback does not itself extract a media URL.

## 4. What is still unresolved

The following links are now established:

```text
profile puller
  -> x.W(...)
  -> t9j (RPC 828189)
  -> enh.x().w(0, request, callback)
  -> [dispatcher mapping still unresolved]
  -> YYService Binder architecture (vbs / chb / cas)
  -> u9j (RPC 828445)
  -> VideoPost list
  -> kvd.J(...)
```

The remaining static-analysis targets are:

- The implementation of `enh.x().w(...)` and the underlying `s1l`/Linkd or ProtoX dispatch.
- The exact Binder transaction or service call used by that dispatcher.
- `kvd.J(...)`, which consumes the response list.
- The complete `VideoPost` media-field mapping, including the field that represents the server-hosted playback URL.
- The service/session credential path used by the internal request. The REST login cookie is not proven to be interchangeable with the internal service token.

No URL is synthesized from a post ID. A playable server URL is only considered recovered if it is explicitly present in the decoded response or obtained from a verified server response path.
