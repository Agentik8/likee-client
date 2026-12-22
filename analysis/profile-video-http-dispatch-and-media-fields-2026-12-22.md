# Likee profile feed: dispatcher mode and server media fields

Date: 2026-12-22  
Reference APK: Likee 5.52.1, SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`.

This report corrects the earlier assumption that the profile request necessarily travels through the app-internal Linkd/PCS Binder path. The exact dispatcher source shows that the profile puller's mode-0 call selects the HTTP branch.

## 1. Exact profile request call

The liked-video puller `sg.bigo.live.community.mediashare.puller.e0` calls:

```java
sg.bigo.live.manager.video.x.W(
    false, this.k, (byte) 1, false, 30, cursor,
    null, null, null, callback
);
```

The builder constructs `video.like.t9j`:
- target UID = profile UID;
- tab type = 1 (`USER_LIKE_VIDEO`);
- count = 30;
- cursor = `last_postId`;
- `otherValue` includes `use_title_cover=1`, `support_picture=1`, and feature-dependent flags.

It dispatches with `enh.x().w(0, t9jVar, callback)`.

## 2. Dispatcher mode 0 selects HTTP, not Linkd

In `video.like.enh`:
- `w(mode, request, callback)` delegates to `u(...)`, then `v(...)`, then private `a(...)`.
- `a(...)` evaluates `y(mode, request)`.
- When the result is 2, it calls `guj.a().d(request, new x(callback, requestState))`, the HTTP client path.
- When the result is 1, it builds the Linkd callback and submits through `s1l.v().w(request, callback, options)`.
- Result 3 is the unavailable-transport failure.

The mode selector `y(int mode, qqa request)` returns 2 for mode 0. Its mode-0 branch checks `vbs.Z().isConnected()`, but regardless of that boolean it falls through to `return 2`. Therefore the concrete profile call `enh.x().w(0,...)` selects the HTTP path, not the Linkd branch.

This is a material correction to the earlier Binder-centric interpretation: the original app does contain an internal YYService/Linkd stack, but this particular profile-feed call is configured to use the HTTP fallback dispatcher.

## 3. Response parsing and server-media fields

The HTTP response callback parses the response string as JSON, creates the expected response model, invokes `unMarshallJson(JSONObject)`, then forwards the parsed model to the request callback.

The response model `video.like.u9j`:
- RPC ID 828445 (`PCS_KKBatchGetVideoPostRes`);
- checks top-level `code`;
- when code is 0, reads `result.posts`;
- creates one `m.x.common.pdata.VideoPost` per item and calls `VideoPost.unMarshallJson(...)`.

The request model `video.like.t9j` is RPC ID 828189 (`PCS_KKBatchGetVideoPost`). Its JSON serializer includes UID, sequence ID, tab type, count, cursor, platform, client version and `otherValue`.

In `VideoPost.unMarshallJson`, the media fields are explicit:
- JSON `video_url` -> instance field `h`;
- JSON `video_water_url` -> instance field `j`;
- JSON `urls` -> list field `n`;
- method `l()` returns the first entry in `n`.

Thus the original server response schema does carry direct server-media URL fields. This is static schema evidence, not proof that a current Likee response populates them for a given account/post. The current standalone app's REST endpoints and response shape are not interchangeable with this internal profile fallback merely because both return JSON.

## 4. Important correction: do not conflate HTTP transports

The `enh` dispatcher source establishes that this profile request uses `guj.a().d(request, callback)`. The current extracted `enh` source does not show `vbs.G().Cf()` or `SignUtil.sign2` being called on that branch. Those elements belong to a separately identified HTTP fallback path (`welog_http2yy_ex`) and must not be attributed to this profile request without tracing `guj` itself.

The internal config accessor `vbs.G().Cf()` is a Binder transaction 6 returning a byte array from `IYYConfig`; its semantic role in this profile HTTP request is not established. Likewise, the native `sign2` implementation is a separate recovery track. The exact `guj` implementation, including its endpoint, headers, body encoding and any signing, is the next source boundary to inspect.

Therefore, the current evidence does **not** justify claiming that the profile request requires the internal service token or `sign2`. The standalone client still needs an exact reproduction of the `guj` HTTP request, but the dependencies remain open until that implementation is inspected.

## 5. What this establishes — and what it does not

Established statically from the SHA-256-verified original APK:
- exact profile request builder and mode-0 dispatch;
- mode-0 HTTP branch selection;
- response model and post-list parsing;
- JSON field mapping for `video_url`, `video_water_url`, and `urls`;
- the internal token accessor exists, but its relationship to this profile HTTP branch is unproven.

Not established:
- a successful request from the standalone client;
- a live response containing a playable URL;
- token provisioning/refresh rules;
- byte-for-byte reproduction of `sign2`;
- downstream player selection between `video_url` and `urls` for every media type.

No URL is fabricated from a post ID. Only server-returned URL values count as recovered media.
