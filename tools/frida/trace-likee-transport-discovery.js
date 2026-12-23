/*
 * Likee transport discovery probe — Frida JavaScript
 * Read-only diagnostics. Logs class/method names and URL host/path only.
 * Does not log headers, cookies, tokens, signatures, or request bodies.
 */
'use strict';

Java.perform(function () {
    var TAG = '[LikeeTransportProbe] ';
    var hooked = Object.create(null);
    function log(s) { console.log(TAG + s); }

    function safeUrl(value) {
        var s = '';
        try { s = String(value); } catch (_) {}
        var m = s.match(/https?:\\/\\/[^\\s"'<>\\]]+/i);
        if (!m) return null;
        var u = m[0].replace(/[),;]+$/, '');
        var p = u.match(/^https?:\\/\\/([^/?#]+)([^?#]*)(?:\\?([^#]*))?/i);
        if (!p) return null;
        var keys = [];
        if (p[3]) p[3].split('&').forEach(function (part) {
            var k = part.split('=')[0];
            try { k = decodeURIComponent(k.replace(/\\+/g, ' ')); } catch (_) {}
            if (k && keys.indexOf(k) < 0) keys.push(k);
        });
        return { host: p[1], path: p[2] || '/', keys: keys };
    }

    function describeArg(arg, index) {
        if (arg === null || arg === undefined) return 'arg' + index + '=null';
        var cls = '?';
        try { cls = arg.getClass().getName().toString(); } catch (_) {
            try { cls = typeof arg; } catch (_) {}
        }
        var u = safeUrl(arg);
        if (!u) {
            try {
                var text = String(arg);
                u = safeUrl(text);
            } catch (_) {}
        }
        if (u) return 'arg' + index + '<' + cls + '>=' + u.host + u.path +
            ' queryKeys=' + JSON.stringify(u.keys);
        return 'arg' + index + '<' + cls + '>';
    }

    function hookNamedMethods(className, methodNames) {
        try {
            var C = Java.use(className);
            log('CLASS_FOUND ' + className);
            try {
                var ms = C.class.getDeclaredMethods();
                for (var i = 0; i < ms.length; i++) log('METHOD ' + ms[i].toString());
            } catch (_) {}
            methodNames.forEach(function (name) {
                try {
                    if (!C[name]) return;
                    C[name].overloads.forEach(function (ov, oi) {
                        var key = className + '.' + name + '#' + oi;
                        if (hooked[key]) return;
                        hooked[key] = true;
                        ov.implementation = function () {
                            var args = Array.prototype.slice.call(arguments);
                            var parts = [];
                            for (var a = 0; a < args.length; a++) parts.push(describeArg(args[a], a));
                            log('CALL ' + key + ' ' + parts.join(' | '));
                            return ov.call.apply(ov, [this].concat(args));
                        };
                        log('HOOKED ' + key + ' argc=' + ov.argumentTypes.length);
                    });
                } catch (e) { log('METHOD_HOOK_ERROR ' + className + '.' + name + ' ' + e); }
            });
        } catch (e) { log('CLASS_UNAVAILABLE ' + className + ' ' + e); }
    }

    log('revision=transport-discovery-v1; read-only');
    hookNamedMethods('sg.bigo.webcache.download.delegate.OkHttpNetAccess',
        ['download', 'post', 'y']);
    hookNamedMethods('sg.bigo.proxy.HttpCallback',
        ['onResponse', 'onFailure', 'success', 'failure']);

    try {
        var loaded = Java.enumerateLoadedClassesSync();
        var prefixes = ['video.like.', 'sg.bigo.', 'com.yy.', 'com.bigo.',
            'org.chromium.', 'androidx.media3.', 'com.google.android.exoplayer2.',
            'tv.danmaku.ijk.', 'com.ss.'];
        var count = 0;
        loaded.forEach(function (name) {
            for (var i = 0; i < prefixes.length; i++) {
                if (name.indexOf(prefixes[i]) === 0) {
                    log('LOADED_CLASS ' + name);
                    count++;
                    break;
                }
            }
        });
        log('LOADED_CLASS_COUNT=' + count);
    } catch (e) { log('LOADED_CLASS_ENUM_ERROR=' + e); }

    try {
        var mods = Process.enumerateModules();
        mods.forEach(function (m) {
            var n = m.name.toLowerCase();
            if (/gonet|cronet|ttnet|ijk|bigo|webcache|player|media|avcodec|ffmpeg/.test(n))
                log('NATIVE_MODULE ' + m.name + ' base=' + m.base + ' size=' + m.size);
        });
    } catch (e) { log('NATIVE_MODULE_ENUM_ERROR=' + e); }

    log('ready; reproduce video playback in original Likee');
});
