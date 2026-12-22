/*
 * Likee Runtime Inspector — Frida JavaScript
 * Read-only diagnostics for an app you own/use. Does not alter requests,
 * responses, TLS, player state, or authentication.
 *
 * Run against the ORIGINAL Likee package while reproducing one video.
 * Output is local to the Frida console. Never publish raw logs: media URLs
 * can contain short-lived signed query parameters.
 */
'use strict';

const CFG = {
  // Set true only when you need the exact signed CDN URL for a local test.
  // Signed URLs may grant temporary access to media.
  FULL_MEDIA_URL: false,
  LOG_ALL_LIKEE_REQUESTS: true
};

const TAG = '[LikeeRuntime] ';
const seen = Object.create(null);

function log(s) { console.log(TAG + s); }

function isRelevant(s) {
  s = String(s || '').toLowerCase();
  return /likee|like-video|like\.video|like\.video|video\.like|likee\.video|like.video/.test(s);
}

function safeUrl(raw, allowFull) {
  const s = String(raw || '');
  if (!s) return '(empty)';
  if (allowFull && CFG.FULL_MEDIA_URL) return s;
  // Preserve endpoint/path and query-key names, redact values.
  return s.replace(/([?&])([^=&#]+)=([^&#]*)/g, function (_, sep, key) {
    return sep + key + '=[redacted]';
  });
}

function emitOnce(key, message) {
  if (seen[key]) return;
  seen[key] = true;
  log(message);
}

function inspectMedia(raw, source) {
  const s = String(raw || '');
  if (!s || !/https?:\/\//i.test(s)) return;
  if (!isRelevant(s) && !/\.m3u8|\.mp4|\.mpd/i.test(s)) return;
  const isMedia = /\.mp4(?:[?#]|$)|\.m3u8(?:[?#]|$)|\.mpd(?:[?#]|$)/i.test(s);
  log('MEDIA source=' + source + ' url=' + safeUrl(s, isMedia));
}

function inspectRequest(raw, source) {
  const s = String(raw || '');
  if (!isRelevant(s)) return;
  log('HTTP source=' + source + ' url=' + safeUrl(s, false));
}

function extractVideoFields(body, source) {
  if (!body || typeof body !== 'string') return;
  if (!/videoUrl|video_url|playUrl|play_url|originVideoInfo|videoInfo|cdnUrl|streamUrl/i.test(body)) return;
  const keys = ['videoUrl','video_url','playUrl','play_url','cdnUrl','streamUrl'];
  let found = 0;
  keys.forEach(function (key) {
    const re = new RegExp('"' + key + '"\\s*:\\s*"([^"]{1,2048})"', 'ig');
    let m;
    while ((m = re.exec(body)) !== null && found < 12) {
      const value = m[1].replace(/\\\\\//g, '/').replace(/\\u0026/gi, '&');
      log('JSON_FIELD source=' + source + ' key=' + key + ' value=' + safeUrl(value, /\.mp4/i.test(value)));
      found++;
    }
  });
  if (!found) log('JSON_RELEVANT source=' + source + ' bodyLength=' + body.length + ' (field names present; values not parsed)');
}

Java.perform(function () {
  log('attached; read-only hooks initializing');

  // OkHttp request URL after the app constructs the request.
  try {
    const Builder = Java.use('okhttp3.Request$Builder');
    const build = Builder.build.overload();
    build.implementation = function () {
      const req = build.call(this);
      try {
        const url = req.url().toString();
        if (CFG.LOG_ALL_LIKEE_REQUESTS) inspectRequest(url, 'OkHttp');
      } catch (_) {}
      return req;
    };
    log('hooked OkHttp Request.Builder.build');
  } catch (e) { log('OkHttp request hook unavailable: ' + e); }

  // Retrofit/OkHttp JSON body. Cover both string() and bytes(): some converters
  // consume bytes directly. The original return value is passed through unchanged.
  try {
    const Body = Java.use('okhttp3.ResponseBody');
    const stringMethod = Body.string.overload();
    stringMethod.implementation = function () {
      const body = stringMethod.call(this);
      try { extractVideoFields(String(body), 'OkHttp.ResponseBody.string'); } catch (_) {}
      return body;
    };
    log('hooked OkHttp ResponseBody.string');
  } catch (e) { log('OkHttp response hook unavailable: ' + e); }

  try {
    const Body = Java.use('okhttp3.ResponseBody');
    const bytesMethod = Body.bytes.overload();
    bytesMethod.implementation = function () {
      const data = bytesMethod.call(this);
      try {
        const JString = Java.use('java.lang.String');
        extractVideoFields(String(JString.$new(data, 'UTF-8')), 'OkHttp.ResponseBody.bytes');
      } catch (_) {}
      return data;
    };
    log('hooked OkHttp ResponseBody.bytes');
  } catch (e) { log('OkHttp bytes hook unavailable: ' + e); }

  // Cronet is a common alternative transport in Chromium-based Android apps.
  // Log the request URL at construction; do not intercept TLS or body buffers.
  try {
    const Engine = Java.use('org.chromium.net.CronetEngine');
    const create = Engine.newUrlRequestBuilder.overload(
      'java.lang.String', 'org.chromium.net.UrlRequest$Callback', 'java.util.concurrent.Executor');
    create.implementation = function (url, callback, executor) {
      inspectRequest(url, 'Cronet.newUrlRequestBuilder');
      return create.call(this, url, callback, executor);
    };
    log('hooked CronetEngine.newUrlRequestBuilder');
  } catch (e) { log('Cronet hook unavailable: ' + e); }

  // WebView embedded pages can issue their own requests outside the app API client.
  try {
    const WebView = Java.use('android.webkit.WebView');
    const loadUrl = WebView.loadUrl.overload('java.lang.String');
    loadUrl.implementation = function (url) {
      inspectRequest(url, 'WebView.loadUrl');
      return loadUrl.call(this, url);
    };
    log('hooked WebView.loadUrl');
  } catch (e) { log('WebView hook unavailable: ' + e); }

  // Android MediaPlayer final source URI.
  try {
    const MP = Java.use('android.media.MediaPlayer');
    const setString = MP.setDataSource.overload('java.lang.String');
    setString.implementation = function (url) {
      inspectMedia(url, 'MediaPlayer.setDataSource');
      return setString.call(this, url);
    };
    log('hooked MediaPlayer.setDataSource(String)');
  } catch (e) { log('MediaPlayer hook unavailable: ' + e); }

  // ExoPlayer / Media3 HTTP data source. DataSpec.uri is the URL actually
  // passed to the media transport, often after manifest resolution.
  try {
    const C = Java.use('com.google.android.exoplayer2.upstream.DefaultHttpDataSource');
    const open = C.open.overload('com.google.android.exoplayer2.upstream.DataSpec');
    open.implementation = function (spec) {
      try { inspectMedia(spec.uri.toString(), 'ExoPlayer.DefaultHttpDataSource.open'); } catch (_) {}
      return open.call(this, spec);
    };
    log('hooked ExoPlayer DefaultHttpDataSource');
  } catch (e) { log('ExoPlayer hook unavailable: ' + e); }

  // Media3 DataSpec overload.
  try {
    const C = Java.use('androidx.media3.datasource.DefaultHttpDataSource');
    const open = C.open.overload('androidx.media3.datasource.DataSpec');
    open.implementation = function (spec) {
      try { inspectMedia(spec.uri.toString(), 'Media3.DefaultHttpDataSource.open'); } catch (_) {}
      return open.call(this, spec);
    };
    log('hooked Media3 DataSpec');
  } catch (e) { log('Media3 hook unavailable: ' + e); }

  // Generic URLConnection visibility for apps not using OkHttp.
  try {
    const URL = Java.use('java.net.URL');
    const open = URL.openConnection.overload();
    open.implementation = function () {
      try { inspectRequest(this.toString(), 'URL.openConnection'); } catch (_) {}
      return open.call(this);
    };
    log('hooked URL.openConnection');
  } catch (e) { log('URLConnection hook unavailable: ' + e); }

  log('ready; reproduce a single video in the original app');
});
