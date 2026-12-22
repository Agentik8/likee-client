# Likee 5.52.1: profile PCS request, Binder service and service-token boundary

Date: 2026-12-22  
Reference APK: Likee 5.52.1, SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`.

This report records static findings from the SHA-256-verified original APK decompilation. It does not claim that the request has been replayed or that a current server response contains a playable URL.

## 1. Confirmed profile request model

The user-liked-video puller `sg.bigo.live.community.mediashare.puller.e0` calls:

```java
sg.bigo.live.manager.video.x.W(
    false, this.k, (byte) 1, false, 30, cursor,
    null, null, null, callback
);
```

The concrete builder `sg.bigo.live.manager.video.x.W(...)` constructs `video.like.t9j`:

- `c`: profile UID
- `f`: tab type; 1 means `USER_LIKE_VIDEO`
- `g`: requested count (30 in this puller)
- `h`: last-post cursor
- `l`: additional string flags, including `use_title_cover=1`, `support_picture=1`, and conditionally `support_superfollow=1` / `support_short_play=1`
- dispatch call: `enh.x().w(0, t9jVar, callback)`

The request model's `L()` returns 828189 and its protocol name is `PCS_KKBatchGetVideoPost`. Its binary serializer and JSON serializer both expose the same core fields; JSON additionally writes `reqFrom=0`.

## 2. Response model and video post objects

The response model `video.like.u9j` has protocol ID 828445 and represents `PCS_KKBatchGetVideoPostRes`. Its binary decoder reads:

1. base response fields,
2. UID,
3. sequence ID,
4. tab type,
5. a list decoded as `m.x.common.pdata.VideoPost`,
6. optional key/value metadata.

Its JSON decoder reads `result.posts` and constructs a `VideoPost` for each entry. This establishes the response-to-post object mapping. The exact `VideoPost` JSON key and the callback's final player-model mapping have not yet been exported in complete source form; do not assume a field name from a different model such as `DuetV2Info.video_url`.

## 3. Binder service is real and app-internal

The original manifest declares `com.yy.sdk.service.YYService` as an enabled Android service in process `:service`; `exported` is not set and there is no public intent-filter contract in the manifest inventory.

The app-side `video.like.vbs` manager binds explicitly to `YYService.class` using an Intent and `bindService(..., 65)`. On connection it wraps the returned Binder as `chb` using `chb.z.y(iBinder)`.

The service's `onBind()` obtains `(cas) vbs.E()` and returns that Binder. The client-side manager's `V(String)` registers manager adapters, including `dhb.class` (config) and other service interfaces, against the Binder proxy. This proves that the internal service facade is not a missing external SDK abstraction: it is present in the original APK and connected through a private app service.

The `chb` interface uses Binder descriptor `com.yy.sdk.client.IYYClient`. Its proxy contains concrete transaction codes, but those are general service-facade operations; they are not yet mapped to the profile PCS request. No transaction code should be assigned to `enh.x().w(0,...)` based only on the current evidence.

## 4. Service token accessor is identified

The config interface `video.like.dhb` exposes:

```java
byte[] Cf() throws RemoteException;
```

Its Binder proxy implements this accessor with descriptor `com.yy.sdk.config.IYYConfig`, transaction code 6, and reads the return value using `Parcel.createByteArray()`.

The existing profile HTTP-fallback trace calls `vbs.G().Cf()` as the token source used in the signed fallback envelope. The full APK source therefore confirms that this value is a byte array obtained from the internal YY config service, not the REST login cookie.

This closes the earlier uncertainty about where the token accessor lives. It does not yet establish how the token is populated, its lifetime/refresh rules, or whether the current app's REST login can initialize the same internal session.

## 5. Remaining unresolved dispatcher boundary

The profile builder calls `enh.x().w(0, request, callback)`, but the complete definition of `video.like.enh` and its downstream protocol transport has not been captured in the current source export. The current source extract includes `vbs`, `chb`, `cas`, `dhb`, `t9j`, `u9j`, the profile builder, and `YYService`; it does not include a complete `enh` or `s1l` source section.

The next static trace must resolve:

1. the concrete implementation behind `enh.x()`,
2. how protocol ID 828189 is submitted to the Linkd/PCS transport,
3. where the internal token/session state is attached,
4. how response ID 828445 is routed to the callback,
5. which `VideoPost` property supplies the player URL.

Until those links are established, this is a confirmed request/response model and Binder/session boundary, not a recovered standalone HTTP endpoint.

## 6. Practical consequence for the current client

The current REST-only client cannot reproduce this profile path merely by copying `t9j` JSON fields or by treating its REST cookie as the internal service token. The original implementation depends on the YYService/Linkd stack and its internal protocol session. A faithful implementation requires either a compatible transport/session integration or a separately verified public server endpoint.

No local-cache route is considered here; the target remains server-hosted media URLs.
