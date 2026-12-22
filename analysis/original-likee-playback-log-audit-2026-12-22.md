# Original Likee playback log audit — 2026-12-22

Input: `22_12-15-48-29_851.log` (652,270 bytes; 3,730 lines), captured from package `video.like` on realme RMX5303 / Android SDK 35.

## Findings

- The file is a system logcat capture, not an HTTP/network trace. It contains **zero** literal `http://` or `https://` URLs.
- No textual request/response records or identifiers for `welog_http2yy_ex`, `getVideoInfo`, `getUserVideo`, `video_url`, `video_water_url`, `PCS_KKBatchGetVideoPost`, or `sign2` appear in the capture.
- Playback-related platform activity is visible: hardware codec initialization, `AudioTrack` start/stop, `SurfaceTexture` buffer production, and decoder-side H.264 NAL-type messages (`naltype = 3/5`). This confirms media decode/render activity in the captured interval, but does not reveal the source URL or how it was obtained.
- Repeated `mp4v2` messages report `SetPosition: seek failed` and `ReadBytes: not enough bytes, reached end-of-file`. They are decoder/container diagnostics; without the associated media input and network trace they do not identify a URL retrieval failure.
- At line 675, Binder reports a failed outgoing transaction with parcel size 656,532 bytes. The surrounding lines show normal frame-buffer queueing. The log does not identify the Binder interface or payload semantics, so this cannot be attributed to video URL retrieval.
- Firebase Installations token retrieval fails early with `FIS_AUTH_ERROR`; no evidence in this file ties that failure to video playback or media URL acquisition.
- A Linkd `PushPingJobService` is scheduled near the end, but there is no corresponding Linkd RPC payload or service-token exchange in this log.

## Conclusion

This capture is useful to confirm that the original app enters native media decode/render paths, but it does **not** contain the server response or network metadata needed to recover the server-hosted video URL. It neither confirms nor refutes the previously identified HTTP/PCS route and does not change the diagnosis that the viewer's REST `videoUrl` field is null.

A useful next capture must include network-layer request/response metadata from the original app during a single video open, especially the response body/fields that carry the media URL. Sensitive cookies, tokens, authorization headers, and signed request values should be redacted before sharing. A logcat-only capture will not expose these values unless the app itself logs them.
