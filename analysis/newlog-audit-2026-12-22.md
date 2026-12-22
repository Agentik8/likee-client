# New Likee playback log audit — 2026-12-22

Input: `22_12-16-36-42_325.log` (1,321,342 bytes; 7,146 lines).
Device metadata: Android SDK 35, realme RMX5303 / RMX5303RU, ABI list includes arm64-v8a and armeabi-v7a.
Observed process: `video.like` (main PID 22076, with app subprocesses).

## Findings

- Capture spans approximately 30.5 seconds of monotonic log time (1797939404.735–1797939435.231).
- The capture contains no HTTP(S) URL, API endpoint, request/response payload, Likee method name, `videoUrl` field, `getVideoInfo`, `getUserVideo`, `getSquareVideos`, `welog_http2yy_ex`, `PCS_KKBatchGetVideoPost`, `sign2`, HTTP status, or `52010` marker.
- It does show the Likee app initializing and entering local media playback paths: `HardwareCodec: initHWCodecConfigForLocalPlay`, `LocalPlayerAudioPlayThread`, `AudioTrack` start/stop, SurfaceTexture/BufferQueue activity, and 682 H.264 NAL-type log entries (`naltype =3/5`).
- The native MP4v2 reader reports 423 `ReadBytes: not enough bytes, reached end-of-file` and 373 `SetPosition: seek failed` messages. These are media-container/file-reader diagnostics; this capture does not establish whether they are fatal, whether they correspond to the same clip, or which upstream URL/source supplied the media.
- Firebase Installations token acquisition reports service unavailable / FIS auth errors during startup. This is not evidence of a Likee media API failure and cannot be causally tied to playback from this log alone.
- Android WebView reports a missing variations-seed signature. No page URL or relevant web request is present.
- No OkHttp/Cronet request trace or network-layer payload is present.

## Conclusion

This is a useful playback-path capture, not a network/API trace. It confirms the original Likee process initialized its local media pipeline and emitted H.264-related decode/read activity, but it does not expose the server video URL or the API exchange that supplied it. The repeated MP4v2 EOF/seek diagnostics warrant correlating against a capture that includes the player source selection and request layer; they must not be interpreted as proof that the server returned a truncated MP4.

The existing blocker therefore remains: prior app-level API logs showed metadata responses with `videoUrl: null` and `getVideoInfo` returning `52010 system busy`; this new system log does not add evidence about those responses.
