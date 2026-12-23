/*
 * Likee obfuscated OkHttp probe — Frida JavaScript
 * Read-only diagnostics for the original Likee app.
 * Never logs header values, cookies, tokens, signatures, or request bodies.
 */
'use strict';

Java.perform(function () {
    var TAG = '[LikeeObfuscatedHTTP] ';
    var seen = Object.create(null);
    var mapped = Object.create(null);

    function log(s) { console.log(TAG + s); }

    function safeUrl(raw) {
        var s = String(raw || '');
        var m = s.match(/https?:\/\/[^\s}\]]+/i);
        if (!m) return { host: '(unknown)', path: '(unknown)', queryKeys: [] };
        var clean = m[0].replace(/[),;]+$/, '');
        var p = clean.match(/^https?:\/\/([^/?#]+)([^?#]*)(?:\?([^#]*))?/i);
        if (!p) return { host: '(unknown)', path: '(unknown)', queryKeys: [] };
        var keys = [];
        if (p[3]) p[3].split('&').forEach(function (part) {
            if (!part) return;
            var key = part.split('=')[0];
            try { key = decodeURIComponent(key.replace(/\+/g, ' ')); } catch (_) {}
            if (keys.indexOf(key) < 0) keys.push(key);
        });
        return { host: p[1], path: p[2] || '/', queryKeys: keys };
    }

    function inspectRequest(call, source) {
        try {
            var req = call.request();
            if (req === null) { log(source + ' request=(null)'); return; }
            var method = '(unknown)';
            try { method = String(req.b()); } catch (_) {}

            var reqText = '';
            try { reqText = String(req.toString()); } catch (_) {}
            var urlText = '';
            try {
                var u = req.u();
                if (u !== null) {
                    try { urlText = String(u.toString()); } catch (_) {}
                    if (!mapped.urlClass) {
                        mapped.urlClass = true;
                        try {
                            log('URL_OBJECT_CLASS=' + u.getClass().getName());
                            var ms = u.getClass().getDeclaredMethods();
                            for (var j = 0; j < ms.length; j++) log('URL_OBJECT_METHOD ' + ms[j].toString());
                        } catch (e) { log('URL_OBJECT_INSPECT_ERROR=' + e); }
                    }
                }
            } catch (e) { log('URL_ACCESS_ERROR=' + e); }

            var parsed = safeUrl(urlText);
            if (parsed.host === '(unknown)') parsed = safeUrl(reqText);

            if (!mapped.requestClass) {
                mapped.requestClass = true;
                try {
                    log('REQUEST_CLASS=' + req.getClass().getName());
                    var rms = req.getClass().getDeclaredMethods();
                    for (var k = 0; k < rms.length; k++) log('REQUEST_METHOD ' + rms[k].toString());
                    // OkHttp Request.toString() contains method and URL, but no headers/body.
                    log('REQUEST_TOSTRING=' + reqText.replace(/https?:\/\/[^\s}\]]+/ig, function (v) {
                        var z = safeUrl(v); return z.host + z.path;
                    }));
                } catch (e) { log('REQUEST_CLASS_INSPECT_ERROR=' + e); }
            }

            var key = source + '|' + method + '|' + parsed.host + parsed.path;
            if (seen[key]) return;
            seen[key] = true;
            log('REQUEST source=' + source + ' method=' + method +
                ' host=' + parsed.host + ' path=' + parsed.path +
                ' queryKeys=' + JSON.stringify(parsed.queryKeys) +
                ' urlObjectText=' + (urlText ? urlText.substring(0, 180).replace(/[?].*$/, '?[redacted]') : '(empty)'));
        } catch (e) {
            log('REQUEST_INSPECTION_ERROR source=' + source + ' error=' + e);
        }
    }

    function inspectResponse(response, source) {
        try {
            if (response === null) { log('RESPONSE source=' + source + ' (null)'); return; }
            var cls = response.getClass();
            log('RESPONSE source=' + source + ' class=' + cls.getName());
            if (!mapped.responseMethods) {
                mapped.responseMethods = true;
                var methods = cls.getDeclaredMethods();
                for (var i = 0; i < methods.length; i++) log('RESPONSE_METHOD ' + methods[i].toString());
            }
        } catch (e) { log('RESPONSE_INSPECTION_ERROR source=' + source + ' error=' + e); }
    }

    log('probe revision=0e2cf43; initializing; read-only; sensitive values are not logged');

    try {
        var Call = Java.use('video.like.qjl');
        var execute = Call.execute.overload();
        execute.implementation = function () {
            inspectRequest(this, 'qjl.execute');
            var response = execute.call(this);
            inspectResponse(response, 'qjl.execute');
            return response;
        };
        log('HOOKED video.like.qjl.execute()');
    } catch (e) { log('HOOK_ERROR qjl.execute: ' + e); }

    try {
        var CallAsync = Java.use('video.like.qjl');
        var enqueue = CallAsync.h.overload('video.like.ue2');
        enqueue.implementation = function (callback) {
            inspectRequest(this, 'qjl.h');
            return enqueue.call(this, callback);
        };
        log('HOOKED video.like.qjl.h(video.like.ue2)');
    } catch (e) { log('HOOK_ERROR qjl.h: ' + e); }

    try {
        var MP = Java.use('android.media.MediaPlayer');
        var setDataSource = MP.setDataSource.overload('java.lang.String');
        setDataSource.implementation = function (url) {
            var p = safeUrl(String(url));
            log('MEDIA_SOURCE host=' + p.host + ' path=' + p.path +
                ' queryKeys=' + JSON.stringify(p.queryKeys));
            return setDataSource.call(this, url);
        };
        log('HOOKED MediaPlayer.setDataSource(String)');
    } catch (e) { log('HOOK_ERROR MediaPlayer: ' + e); }

    log('ready; open a video in original Likee and wait for REQUEST / MEDIA_SOURCE lines');
});
