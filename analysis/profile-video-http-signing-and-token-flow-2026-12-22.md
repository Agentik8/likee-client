# Likee profile PCS HTTP dispatch, signing envelope, and token source

Reference APK: Likee 5.52.1, SHA-256 verified by the repository workflow.
Source: `video/like/guj.java`, `video/like/t9j.java`, `video/like/u9j.java`, `m/x/common/pdata/VideoPost.java`.
All conclusions below are static source findings; no live request was executed.

## Confirmed profile request path

The profile-liked-video puller calls `sg.bigo.live.manager.video.x.W(...)` with tab type `1` (`USER_LIKE_VIDEO`), count `30`, the target UID, and the cursor. The builder creates `t9j` (`PCS_KKBatchGetVideoPost`, RPC ID 828189) and dispatches through `enh.x().w(0, request, callback)`.

The mode-0 dispatcher selects the HTTP fallback and calls `guj.a().d(qqa, callback)`. The `guj.d` implementation initializes its context if needed and calls:

```java
v(new w("https://welogapi.bigo.sg/welog_http2yy_ex",
        qqaVar, null, xVar));
```

This is the actual HTTP endpoint for this profile-feed fallback.

## Request body and signing input

Before sending, `guj.v` assigns a sequence number using `s1l.v().u()`. It serializes the request with `qqaVar.marshallJson().toString()` and constructs the outer JSON object with:

- `body`: serialized protocol request JSON string;
- `fromUid`: unsigned 32-bit value of `yk3.A()`, rendered as a string;
- `token`: internal token obtained from `dhb.Cf()`;
- `token_ext`: empty string;
- `uri`: `azc.z(qqaVar.uri())` (URI mapping function; its exact output mapping is not established here);
- `ts`: `SystemClock.elapsedRealtime()`, rendered as a string;
- `sign_ver`: `SignUtil.getSignVersion()`, rendered as a string;
- `sign`: result of the private helper `guj.u(elapsedRealtime, bodyJson, token)`.

The signing helper forms the exact input string:

```java
String input = bodyJson + token + elapsedRealtime;
byte[] bytes = input.getBytes("utf-8");
RunUtil.safelyRun(new huj(resultHolder, input));
return resultHolder[0] == null ? "" : mnq.y(resultHolder[0].length, resultHolder[0]);
```

The source imports `sg.bigo.sdk.exchangekey.SignUtil` and uses `SignUtil.getSignVersion()`; the `huj` runnable and native signing call are the remaining bridge to inspect before asserting the exact native method and output encoding. The call site does **not** show a plain Java digest implementation. Earlier native analysis established the existence and characteristics of `SignUtil.sign2`, but this report does not yet claim the exact `huj.run()` target until its source is exported and checked.

The HTTP client invocation is `((sp9) s7n.z(sp9.class)).d().z(h6a.z(url, outerJson, requestConfig))`. The request configuration is selected from `o8a.z(...)` according to the numeric protocol URI. Exact header construction and any additional transport-level behavior inside `h6a` / `o8a` remain to be inspected.

## Token acquisition and refresh boundary

The token is not the REST login cookie in this source path. The private token holder `guj.y.u()` obtains bytes from `vbs.G().Cf()` (the YY config Binder facade) and converts them to a string. If the token is empty, the request is queued and a token-update operation is initiated through `vbs.A()` / `mba.id(new z8m(callback))`. On the observed invalid-token response path, the queued request is retried after token refresh; after repeated failure, queued requests receive `update token fail`.

This establishes a dependency on the original app's internal YYService configuration/session state. It does not establish that the current app's REST `cookie` can substitute for this service token. The exact producer and refresh protocol for `dhb.Cf()` remain unresolved.

## Response and server media URL fields

The response model is `u9j` (`PCS_KKBatchGetVideoPostRes`, RPC ID 828445). Its JSON parser reads top-level `code`, then `result.posts`, and calls `VideoPost.unMarshallJson` for each post.

`VideoPost.unMarshallJson` maps:
- `video_url` to the primary video URL field;
- `video_water_url` to the watermarked URL field;
- `urls` to a list of URL strings.

Thus the profile response schema explicitly carries server-hosted media URL fields. This is a schema and parser fact, not evidence that a live response currently populates them for a given account or post.

## What this establishes / what remains open

Established:
1. Exact profile-liked-video request builder and RPC ID.
2. Exact HTTP fallback host/path.
3. Outer JSON envelope and signing-input concatenation order.
4. Internal token source (`dhb.Cf()`) and token-refresh entry point.
5. Response parser path to server media URL fields.

Still open:
1. Exact implementation of `huj.run()` and its native signer call.
2. Exact `mnq.y` byte-to-string encoding.
3. Exact URI string mapping in `azc.z`.
4. HTTP headers/request options in `h6a` and `o8a`.
5. Producer/refresh semantics for the internal YYService token.
6. Whether the current Likee backend accepts this legacy endpoint and returns non-empty `video_url` / `urls` for the target account.

No playable URL has been recovered from a live server response yet.
