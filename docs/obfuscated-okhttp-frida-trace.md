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

The current probe prints a startup line containing `probe revision=0e2cf43` (or a later revision). If output still contains the old fields `headerNames=` and `bodyClass=`, the old script is running; download it again and verify the revision line.

## Output and privacy

The probe logs HTTP method, host, path, query-key names, a redacted URL-object string, response class/method signatures, and URLs passed to `MediaPlayer.setDataSource(String)`. It does not print header values, cookies, tokens, signatures, or request/response bodies.

The callback argument to `qjl.h()` is passed through untouched. Do not call `getClass()` on that callback wrapper: the earlier exploratory probe produced `TypeError: not a function` on this Frida runtime.

A request line without a media-source line means only that an HTTP call was observed; it does not prove that the request returned a playable URL. If the original app uses Cronet, native networking, or a different media-player path, this probe may not see the final media URL. The broader `tools/likee-runtime-inspector.js` covers common Cronet and player entry points.

The key unresolved issue remains the video transport: REST `getUserVideo` returned metadata with `videoUrl: null`, while `getVideoInfo` returned `52010 system busy`. The next useful observation is the actual request path/transport triggered by opening a playable video in the original app, especially whether the internal PCS fallback at `welogapi.bigo.sg/welog_http2yy_ex` or YY/Linkd transport is used.
