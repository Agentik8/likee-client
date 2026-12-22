# Likee API host and playback transport audit — 2026-12-22

## Scope

Static review of the Viewer API client and the original-app runtime-inspection plan. No live request was sent to Likee, no TLS was intercepted, and no new media URL was observed in this audit.

## Confirmed Viewer request construction

`src/app/likeeviewer/Api.java` currently defines:

- API base: `https://api.like-video.com`
- Site base: `https://likee.video`
- RPC prefix: `/likee-activity-flow-micro/`
- Profile feed method: `videoApi/getUserVideo`
- Guest recommendation method: `videoApi/getSquareVideos`
- RPC requests are JSON POSTs and expect a JSON object with `code == 0` and `data.videoList`.

When a session token is present, the client attaches `X-Auth-Token`, `X-Channel`, `X-Client-Deviceid`, and `X-Uid` to requests whose URL begins with the configured `apiBase + "/"`. Redirects are disabled for signed requests.

## Why api.likee.video is not substituted yet

The device connection inventory independently shows the original Likee package opening TLS to `api.likee.video:443`. This confirms that the original app uses that host, but a TCP/TLS connection does not identify its HTTP path, request method, payload schema, or response contract.

The Viewer currently uses a different host, `api.like-video.com`. It would be unsafe to replace the host based only on the connection list:

1. The host may serve a different API generation, region, or service.
2. The current RPC path and headers may not be accepted there.
3. Changing `apiBase` also changes the destination to which the Viewer sends its session token and device identifiers.
4. A successful TLS handshake or HTTP 200 would not establish that the expected `videoList`/media fields are returned.

Therefore this audit deliberately makes no production API-host change and does not send the Viewer session token to the newly observed host.

## What the original-app instrumentation now observes

`tools/likee-runtime-inspector.js` remains read-only and now attempts to observe:

- OkHttp request URLs;
- selected media fields in OkHttp `ResponseBody.string()` and `ResponseBody.bytes()`;
- Cronet request URLs at request-builder creation (not Cronet response bodies);
- WebView `loadUrl` navigations;
- Android `MediaPlayer.setDataSource(String)`;
- ExoPlayer and Media3 HTTP data-source URLs;
- generic `URL.openConnection()` URLs.

Query values are redacted by default. The script does not dump cookies, authorization headers, or arbitrary response bodies, and it does not modify requests or playback.

## Interpretation of the three observed hosts

- `api.likee.video:443`: confirmed original-app TLS destination; strongest candidate for API traffic, but exact RPC use is not yet proven.
- `webapp.likee.video:443`: original-app TLS destination; may support embedded web content, but its role is not proven.
- `likeevideo.ru:5743`: original-app TLS destination on an unusual port; role remains unknown. It should not be classified as media delivery without observing a player URL or a corresponding transfer burst.
- `likee.video:443` attributed to `com.openai.chatgpt` is excluded from Likee traffic analysis.

## Evidence needed to implement server URL retrieval

The decisive evidence is one of:

1. A response field from the original app containing a direct CDN URL (for example `videoUrl`, `video_url`, `playUrl`, or a nested equivalent); or
2. The final URL handed to MediaPlayer, ExoPlayer/Media3, or another player transport; or
3. A documented, reproducible RPC request/response pair showing the endpoint, method, required non-secret parameters, and media URL response structure.

A host-level byte counter can prioritize domains, but cannot establish the RPC contract or reveal a URL inside TLS.

## Current conclusion

The immediate blocker remains that the Viewer feed parser receives metadata but no direct `videoUrl`. The current evidence does not justify changing the API base, copying private SDK authentication/signature logic, or treating `likeevideo.ru:5743` as a CDN. The next engineering step is to capture a sanitized original-app request/response or final player URL, then implement only the proven protocol path.
