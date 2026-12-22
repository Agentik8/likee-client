# Instrumented original Likee 5.52.1

This workflow rebuilds the SHA-256-verified reference APK with a small diagnostic helper.

## Instrumentation point

The patch inserts one call in `video.like.guj$z.onResponse(...)`, immediately after the HTTP response body is materialized as a String. The helper records:

- response body character count;
- top-level JSON keys and API `code`;
- occurrences of media fields such as `video_url`, `video_water_url`, `urls`, `play_url`, and `download_url`;
- for non-empty URL values, only scheme, host, path and string length.

It does **not** write response bodies, URL query strings, cookies, authorization headers, tokens, passwords, PINs, or message text. Output is written to Android Logcat under tag `LikeeDiag`.

The helper is bounded to eight JSON nesting levels and forty media-field observations per response. It is read-only and does not change request parameters, signing, transport, playback selection, or server responses.

## Build and installation caveat

The APK is re-signed with a temporary CI debug key. Android will not install it as an update over the official Likee app because the signatures differ. Installing it under the same package name `video.like` requires uninstalling the official app first, which can remove local app data. Do not uninstall the original unless its data is backed up and you accept this consequence.

The modified package may also be rejected by server-side app-integrity checks or behave differently from the official signed build. The artifact is for controlled diagnostics only, not daily use.

## Reading the log

After launching the instrumented build and opening a public profile/video feed, filter Logcat for:

```text
LikeeDiag
```

Useful examples:

- `http_response bytes=... code=0 top_keys=...`
- `media_field path=$.result.posts[0].video_url value=null`
- `media_field path=$.result.posts[0].video_url scheme=https host=... path=... query=[REDACTED]`

A `value=null` record means the official HTTP response itself supplied a null field. A non-empty host/path record proves the server supplied a media URL at that point, while intentionally omitting query credentials.

Review logs locally before sharing them.
