# Profile-video request builder confirmed in original Likee 5.52.1

Date: 2026-12-22  
Reference APK SHA-256: `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`

## Confirmed profile request path

The full APK source inventory includes `sg/bigo/live/manager/video/x.java`. Its static method:

```java
W(boolean z2, Uid uid, byte b2, boolean z3, int count,
  long cursor, String recommendGroup, String reserve,
  String isReserve, b0d callback)
```

constructs a `video.like.t9j` request and assigns:

- `c = uid` — target profile UID;
- `f = b2` — tab type;
- `g = count` — page size;
- `h = cursor` — last post ID / pagination cursor.

It adds request flags to `t9j.l`:

- `use_title_cover=1`;
- `support_superfollow=1` when the feature predicate is true;
- `support_short_play=1` unless the corresponding storage feature is enabled;
- `get_top_post=1` for tab types 0 or 3 when the boolean guard is false;
- `support_picture=1`;
- optional `recommend_group`, `reserve`, and `is_reserve`.

It then dispatches the request through:

```java
enh.x().w(0, t9jVar,
    new l(b0dVar, t9jVar, z2, SystemClock.elapsedRealtime()));
```

The profile puller `sg/bigo/live/community/mediashare/puller/e0.java` calls this builder as:

```java
x.W(false, this.k, (byte) 1, false, 30, j,
     null, null, null, b0dVar);
```

This confirms a real profile-feed request path: tab type 1, count 30, cursor `j`, target UID `this.k`. The request is dispatched as type 0 via `enh.x().w(...)`.

## Transport boundary now narrowed

The path is no longer merely a guessed protocol ID. The original app's profile puller creates the request model and hands it to a concrete dispatch facade. The remaining static trace is to recover the implementations of `enh`, `vbs`, `chb`, and the Binder interface `cas`, then connect dispatch type 0 to the service method and verify the callback's `u9j` response parsing.

The manifest declares `com.yy.sdk.service.YYService` enabled in process `:service`; `onBind()` returns `(cas) vbs.E()`. The internal service is not exported. This is a private app-internal Binder interface, not a public cross-app API.

## Limits

No request has been sent from the standalone client. No response payload or playable server URL has been obtained from this static trace. The REST cookie is not proven to be the internal PCS service token. Do not copy the private Binder protocol into the standalone app until service bootstrap, authentication, and request serialization are understood.

## Sources

- `analysis/original-likee-service-sdk-inventory.md`
- `analysis/original-likee-AndroidManifest.xml`
- `analysis/yyservice-pcs-next-static-trace-plan-2026-12-22.md`
- Full-source extraction workflow: https://github.com/Agentik8/likee-client/actions/runs/50964351262


## Callback contract recovered and Viewer bridge corrected — 2026-12-25

The original profile callback type `video.like.b0d` is an interface with two methods, confirmed by the original APK's decompiled implementation in `sg/bigo/live/community/mediashare/puller/e0.java`:

- `z(byte status, ArrayList<VideoPost> posts, HashMap<String,String> extras)` — successful page callback.
- `y(int errorCode)` — error callback.

The first experimental `OriginalSdkBridge` implementation searched callback method names for words such as `fail`, `error`, or `timeout`. It therefore did not recognize the actual obfuscated error method `y(int)`. A rejected RPC could leave the Viewer waiting for its own timeout instead of reporting the SDK's error immediately.

The bridge on `experiment/original-apk-base` now dispatches the two actual method names explicitly:
- `z(...)` reads the post list from argument 1, reports only the count, searches the requested post ID, and follows the last post ID as pagination cursor.
- `y(int)` reports the numeric error code immediately.
- Numeric post-ID extraction accepts any boxed `Number`, not only a primitive `long` field.

No token bytes, cookies, or credential material are read or logged by this callback bridge. Only an HTTPS URL already present in the SDK's server response can be handed to the player.

## Verification boundary

- Callback method signatures: statically confirmed from the original APK.
- Corrected bridge: committed on `experiment/original-apk-base`.
- Android compile/package: CI run pending/completed status is tracked separately.
- Runtime YYService binding: not tested on the user's device.
- Accepted live PCS response: not captured.
- Matching server MP4 URL: not obtained.
- Playback: not verified.

The callback correction removes a known failure in the experimental bridge. It does not solve the service-token/bootstrap or package-identity questions by itself.


## Exact public profile-post puller selected — 2026-12-25

The focused Smali audit resolved the earlier tab-type ambiguity:

- `UserPostVideosListFragment.initPuller()` calls `s0.g(dataSource.n(), 23)`, casts the result to `i0` (`UserVideoPuller`), and supplies the profile UID.
- The `i0` constructor's normal profile-post path calls `sg.bigo.live.manager.video.x.W(..., (byte) 0, ..., 30, cursor, ...)`.
- `UserLikeVideosListFragment` instead calls `s0.g(dataSource.n(), 24)`, selects `e0`, and uses `tabType=1`.
- `g0` defaults to `tabType=2`, but is not the puller selected by `UserPostVideosListFragment`.

The experimental bridge now matches the actual public-post path: `tabType=0`, count 30, target profile UID, and server cursor. Its callback handles `y(int)` as an error and `z(byte, ArrayList<VideoPost>, HashMap)` as success. For ordinary profile-post paging, `i0` consumes `is_end` and `next_postid`; the bridge uses those fields and does not apply the separate reserve-list mode.

This is source-level alignment with the original profile UI. It is not yet a runtime proof that the cloned app can bind YYService, obtain an accepted service token, or receive a live MP4.


The public-post `i0` callback also carries the response `reserve` value into the next request (the separate reserve-list cursor is only active when `f7694s == "1"`). The experimental bridge now preserves the ordinary `reserve` value between pages, alongside `next_postid`, and has a 15-second per-page callback timeout so an absent callback cannot leave the player waiting indefinitely.
