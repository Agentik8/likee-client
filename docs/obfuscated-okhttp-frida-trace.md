# Obfuscated OkHttp trace

The original Likee 5.52.1 runtime inspected on a rooted Android device exposes an obfuscated OkHttp-compatible stack:

- `video.like.t2i` — client configuration / client instance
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

## Run

Start the original Likee app, open one video, then attach:

```cmd
frida -U -p <LIKEE_PID> -l tools/frida/trace-obfuscated-okhttp.js
```

For the Windows setup used in the investigation:

```cmd
for /f %p in ('adb shell pidof video.like') do "C:\\Users\\Admin1\\AppData\\Local\\Python\\pythoncore-3.15-64\\Scripts\\frida.exe" -U -p %p -l trace-obfuscated-okhttp.js
```

Run the command from the directory containing the script, or provide its full path.

## Output and privacy

The probe logs method, host, path, query-key names, header names, request-body class, response class, and the URL host/path handed to Android MediaPlayer. It does not print query values, header values, cookies, tokens, signatures, or request/response bodies.

The callback argument to `qjl.h()` is passed through untouched. The earlier exploratory probe's `callback.getClass()` call caused `TypeError: not a function` on this Frida runtime; this probe deliberately avoids inspecting the callback wrapper.

A request line without a media-source line means only that an HTTP call was observed; it does not prove that the request returned a playable URL. If the original app uses Cronet, native networking, or a different media player path, this probe may not see the final media URL. The broader `tools/likee-runtime-inspector.js` covers common Cronet and player entry points.

For the known profile API failure (REST `getUserVideo` with `videoUrl: null`, and `getVideoInfo` returning 52010), the most useful next observation is whether opening a video in the original app triggers the internal PCS HTTP fallback at `welogapi.bigo.sg/welog_http2yy_ex` or uses the YY/Linkd transport. This probe records the fallback endpoint path without exposing the signed request envelope.
