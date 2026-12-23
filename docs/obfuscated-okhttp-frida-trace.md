# Obfuscated OkHttp trace

The original Likee 5.52.1 runtime inspected on a rooted Android device exposes an obfuscated OkHttp-compatible stack:

- `video.like.t2i` — HTTP client
- `video.like.l4m` — request
- `video.like.qjl` — call
- `video.like.m8m` — response
- `video.like.dkl` — WebSocket connection

Useful request accessors observed by Frida reflection:

- `l4m.b()` — HTTP method (observed value: `POST`)
- `l4m.u()` — URL object (`video.like.fu9`)
- `l4m.x()` — header map
- `l4m.d()` — request-body object
- `qjl.request()` — request
- `qjl.execute()` — synchronous call
- `qjl.h(video.like.ue2)` — asynchronous call registration

## Run on Windows

Download the current script from the repository:

```cmd
cd /d C:\platform-tools
curl -L "https://raw.githubusercontent.com/Agentik8/likee-client/main/tools/frida/trace-obfuscated-okhttp.js" -o trace-obfuscated-okhttp.js
```

Attach to the original Likee process, then open a video:

```cmd
for /f %p in ('adb shell pidof video.like') do "C:\Users\Admin1\AppData\Local\Python\pythoncore-3.15-64\Scripts\frida.exe" -U -p %p -l trace-obfuscated-okhttp.js
```

The current probe prints a startup line containing `probe revision=media-transport-v1` (or a later revision). If output still contains the old fields `headerNames=` and `bodyClass=`, the old script is running; download it again and verify the revision line.

## Output and privacy

The probe logs HTTP method, host, path, query-key names, request/response class signatures, and media request destinations observed at `MediaPlayer`, Cronet, ExoPlayer 2, or AndroidX Media3 boundaries. It does not print header values, cookies, tokens, signatures, or request/response bodies. The `fu9.toString()` method on this Likee build does not return the URL; the script therefore falls back to the URL embedded in `l4m.toString()`.

The callback argument to `qjl.h()` is passed through untouched. Do not call `getClass()` on that callback wrapper: the earlier exploratory probe produced `TypeError: not a function` on this Frida runtime.

A request line without a media-request line means only that an HTTP call was observed; it does not prove that the request returned a playable URL. The updated probe also watches `CronetEngine.newUrlRequestBuilder`, ExoPlayer 2 `DefaultHttpDataSource.open(DataSpec)`, and AndroidX Media3 `DefaultHttpDataSource.open(DataSpec)`. If none of these report a media request, the remaining candidates include native networking or a custom Bigo/YY transport.

The key unresolved issue remains the video transport: REST `getUserVideo` returned metadata with `videoUrl: null`, while `getVideoInfo` returned `52010 system busy`. The next useful observation is the actual request path/transport triggered by opening a playable video in the original app, especially whether the internal PCS fallback at `welogapi.bigo.sg/welog_http2yy_ex` or YY/Linkd transport is used.


## Interpreting the latest trace

The observed requests to `bstream.hzmklvdieo.com/y.gif` and `api.news-img.site/Ad/*` are not evidence of video delivery; treat them as unrelated telemetry/advertising traffic unless further response evidence shows otherwise. Reproduce playback after attaching the updated probe and look specifically for `CRONET_REQUEST`, `EXOPLAYER_MEDIA_REQUEST`, or `MEDIA3_MEDIA_REQUEST`. Do not share full signed media URLs publicly.
