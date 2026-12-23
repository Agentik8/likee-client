/*
 * Likee obfuscated OkHttp probe — Frida JavaScript
 * Read-only diagnostics for the original Likee app.
 *
 * Uses the obfuscated classes confirmed on Likee 5.52.1:
 *   video.like.l4m = Request
 *   video.like.qjl = Call
 *   video.like.m8m = Response
 *
 * Logs HTTP method, host, path, query parameter NAMES, header NAMES,
 * request-body class, and response class. Never logs header values,
 * cookies, tokens, signatures, or request/response bodies.
 */
'use strict';

Java.perform(function () {
    var TAG = '[LikeeObfuscatedHTTP] ';
    var seen = Object.create(null);

    function log(s) { console.log(TAG + s); }

    function safeUrl(raw) {
        var s = String(raw || '');
        var m = s.match(/^([a-z][a-z0-9+.-]*:\/\/[^/?#]+)([^?#]*)(?:\?([^#]*))?/i);
        if (!m) return { host: '(unknown)', path: '(unknown)', queryKeys: [] };
        var keys = [];
        if (m[3]) {
            m[3].split('&').forEach(function (part) {
                if (!part) return;
                var key = part.split('=')[0];
                try { key = decodeURIComponent(key.replace(/\+/g, ' ')); } catch (_) {}
                if (keys.indexOf(key) < 0) keys.push(key);
            });
        }
        return { host: m[1], path: m[2] || '/', queryKeys: keys };
    }

    function inspectRequest(call, source) {
        try {
            var req = call.request();
            if (req === null) { log(source + ' request=(null)'); return; }

            var method = String(req.b());
            var urlObject = req.u();
            var rawUrl = urlObject === null ? '' : String(urlObject.toString());
            var parsed = safeUrl(rawUrl);

            var headerNames = [];
            try {
                var headers = req.x();
                if (headers !== null) {
                    var it = headers.keySet().iterator();
                    while (it.hasNext()) {
                        var name = String(it.next());
                        if (headerNames.indexOf(name) < 0) headerNames.push(name);
                    }
                }
            } catch (_) {}

            var bodyClass = '(none)';
            try {
                var body = req.d();
                if (body !== null) bodyClass = String(body.getClass().getName());
            } catch (_) {}

            var key = source + '|' + method + '|' + parsed.host + parsed.path;
            if (seen[key]) return;
            seen[key] = true;

            log('REQUEST source=' + source +
                ' method=' + method +
                ' host=' + parsed.host +
                ' path=' + parsed.path +
                ' queryKeys=' + JSON.stringify(parsed.queryKeys) +
                ' headerNames=' + JSON.stringify(headerNames) +
                ' bodyClass=' + bodyClass);
        } catch (e) {
            log('REQUEST_INSPECTION_ERROR source=' + source + ' error=' + e);
        }
    }

    function inspectResponse(response, source) {
        try {
            if (response === null) { log('RESPONSE source=' + source + ' (null)'); return; }
            var cls = response.getClass();
            log('RESPONSE source=' + source + ' class=' + cls.getName());
            // Print method signatures only once; this maps the response wrapper
            // without consuming its body or exposing response data.
            var methods = cls.getDeclaredMethods();
            for (var i = 0; i < methods.length; i++) {
                log('RESPONSE_METHOD ' + methods[i].toString());
            }
        } catch (e) {
            log('RESPONSE_INSPECTION_ERROR source=' + source + ' error=' + e);
        }
    }

    log('initializing; no request/response data will be modified');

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
    } catch (e) {
        log('HOOK_ERROR qjl.execute: ' + e);
    }

    try {
        var CallAsync = Java.use('video.like.qjl');
        var enqueue = CallAsync.h.overload('video.like.ue2');
        enqueue.implementation = function (callback) {
            // Do not call methods on the callback wrapper: Frida may expose
            // the Kotlin/Java callback through a non-standard wrapper.
            inspectRequest(this, 'qjl.h');
            return enqueue.call(this, callback);
        };
        log('HOOKED video.like.qjl.h(video.like.ue2)');
    } catch (e) {
        log('HOOK_ERROR qjl.h: ' + e);
    }

    // Player boundary: confirms the final URL passed to Android MediaPlayer.
    try {
        var MP = Java.use('android.media.MediaPlayer');
        var setDataSource = MP.setDataSource.overload('java.lang.String');
        setDataSource.implementation = function (url) {
            var parsed = safeUrl(String(url));
            log('MEDIA_SOURCE host=' + parsed.host + ' path=' + parsed.path +
                ' queryKeys=' + JSON.stringify(parsed.queryKeys));
            return setDataSource.call(this, url);
        };
        log('HOOKED MediaPlayer.setDataSource(String)');
    } catch (e) {
        log('HOOK_ERROR MediaPlayer: ' + e);
    }

    log('ready; open one video in original Likee and inspect REQUEST / MEDIA_SOURCE lines');
});
