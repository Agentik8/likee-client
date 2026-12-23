# Video playback fix — 0.6.6

Date: 2026-12-23

## Confirmed client-side defects fixed

1. `PlayerActivity.onCreate()` previously used `String.valueOf(getIntent().getStringExtra(...))` for the `url`, `likeeId`, and `postId` extras. When an extra was absent, Java converted null to the literal string `"null"`. Since `Api.resolve()` checks whether `videoUrl` is non-empty, the literal string short-circuited media resolution and was passed to the player as if it were a URL.
2. `MainActivity` opened `PlayerActivity` with `url` and `likeeId`, but omitted `postId`. The resolver therefore did not receive the selected post identifier.

## Changes in 0.6.6

- Normalize missing intent extras to the empty string.
- Pass the selected video's `postId` to `PlayerActivity`.
- Increment Android versionCode to 12 and versionName to 0.6.6.
- Update the GitHub Actions APK artifact name to `LikeeViewer-0.6.6`.

## Known server-side limitation

The current public REST profile feed has been observed to return cover metadata while omitting `videoUrl` (JSON null). The public `getVideoInfo` route has returned Likee error 52010 in the recorded tests, and tested profile HTML did not expose a playable MP4. Therefore this client-side fix ensures that the resolver is actually invoked with the correct post ID; it does not manufacture a media URL or guarantee that Likee will provide one.

The existing Share-link resolver remains available. A current, live Likee media URL or a reproducible server response is still required to implement automatic playback for feed items whose API response contains no media URL.

## Verification required on device

1. Install the 0.6.6 APK.
2. Open a profile whose thumbnails load.
3. Tap a video with no direct `videoUrl`.
4. Confirm diagnostics show that resolution was attempted for the actual numeric `postId`, not the literal string `"null"`.
5. If Likee still returns no MP4, save the sanitized diagnostic report. Do not share cookies, authorization headers, signed URL query values, or API tokens.
