# Rooted-device runtime inspection (Likee)

This is a **read-only diagnostic** for the original Likee app. It observes URLs at
the Java networking/player boundary after the app has constructed them. It does
not modify requests, responses, TLS, player state, or authentication.

## What it can reveal

- Likee API request paths used by the original app.
- Selected JSON fields when OkHttp exposes a response through
  `ResponseBody.string()` or `ResponseBody.bytes()` (for example `videoUrl`,
  `video_url`, `playUrl`).
- Cronet request URLs at `CronetEngine.newUrlRequestBuilder` (URL only; no
  response-body capture).
- WebView top-level `loadUrl` navigations.
- The media URL handed to Android MediaPlayer or supported ExoPlayer /
  Media3 HTTP data sources.

It deliberately does **not** dump request/response headers, cookies, passwords,
authorization values, arbitrary response bodies, or private messages. Query
parameter values are redacted by default.

## Requirements

- Rooted Android device.
- Frida server compatible with the device ABI and the Frida client on a
  workstation.
- The package name of the installed original Likee app.

This repository does not include Frida binaries. Obtain Frida from its official
release channel and use a version-matched client/server pair.

## Use

1. Start the original Likee app and leave it open.
2. From a workstation with Frida installed, attach to the app process:

   ```sh
   frida-ps -U
   frida -U -f PACKAGE_NAME -l tools/likee-runtime-inspector.js
   ```

   Replace `PACKAGE_NAME` with the package identifier shown by `frida-ps -U`.
   If the app is already running, attach by its process name instead of using
   `-f`.
3. Open one video in the original app and wait for playback.
4. Save the local terminal output if needed. Do not upload unredacted logs
   publicly.

## Capturing the exact signed media URL

By default, query values are redacted. A signed CDN URL may contain a temporary
access signature. If exact URL reproduction is necessary, change
`FULL_MEDIA_URL` to `true` in the script and repeat the capture locally.
Treat that output as a secret, do not commit it, and redact it before sharing.
Signed URLs can expire and may be bound to a device/session.

## Interpretation

- `HTTP`: API/metadata request URL.
- `JSON_FIELD`: a candidate media URL found in a JSON response.
- `MEDIA`: URL passed to a platform or player media transport.
- API request present but no `JSON_FIELD`: response may be parsed through
  another converter, a different HTTP stack, or a streaming response API.
- `JSON_FIELD` but no `MEDIA`: inspect player construction / manifest flow.
- `MEDIA` with a CDN URL: this is the strongest lead for implementing the
  same media resolution path in Likee Viewer.

## Coverage limits

This first pass hooks common Java paths: OkHttp, Cronet request construction,
WebView top-level navigation, Android MediaPlayer, ExoPlayer/Media3 HTTP data
sources, and URLConnection. It does not capture Cronet response bodies or
WebView subresource requests. It will not see native C/C++ networking, custom
JNI transports, or every obfuscated player wrapper. A missing log line is not proof that the original app did not make
the request. The script is diagnostic, not an extractor and not an APK patch.
