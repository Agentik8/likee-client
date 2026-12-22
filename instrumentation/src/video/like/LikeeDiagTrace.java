package video.like;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.net.URI;
import java.util.Iterator;
import java.util.Locale;

public final class LikeeDiagTrace {
    private static final String TAG = "LikeeDiag";
    private static final int MAX_ITEMS = 40;
    private LikeeDiagTrace() {}

    public static void response(String body) {
        try {
            if (body == null) {
                Log.i(TAG, "http_response body=null");
                return;
            }
            JSONObject root = new JSONObject(body);
            StringBuilder keys = new StringBuilder();
            Iterator<String> it = root.keys();
            while (it.hasNext()) {
                if (keys.length() > 0) keys.append(',');
                keys.append(it.next());
            }
            Log.i(TAG, "http_response bytes=" + body.length()
                    + " code=" + root.optInt("code", Integer.MIN_VALUE)
                    + " top_keys=" + keys);
            int[] count = new int[] {0};
            scan(root, "$", 0, count);
            Log.i(TAG, "http_media_scan entries=" + count[0]);
        } catch (Throwable t) {
            Log.i(TAG, "http_response bytes=" + (body == null ? 0 : body.length())
                    + " parse_error=" + t.getClass().getSimpleName());
        }
    }

    private static void scan(Object value, String path, int depth, int[] count) {
        if (value == null || depth > 8 || count[0] >= MAX_ITEMS) return;
        try {
            if (value instanceof JSONObject) {
                JSONObject object = (JSONObject) value;
                Iterator<String> it = object.keys();
                while (it.hasNext() && count[0] < MAX_ITEMS) {
                    String key = it.next();
                    Object child = object.opt(key);
                    String lower = key.toLowerCase(Locale.ROOT);
                    if (lower.equals("video_url") || lower.equals("video_water_url")
                            || lower.equals("video_no_water_url") || lower.equals("videourl")
                            || lower.equals("play_url") || lower.equals("playurl")
                            || lower.equals("download_url") || lower.equals("downloadurl")
                            || lower.equals("urls")) {
                        count[0]++;
                        if (child == null || child == JSONObject.NULL) {
                            Log.i(TAG, "media_field path=" + path + "." + key + " value=null");
                        } else if (child instanceof String) {
                            logUrl(path + "." + key, (String) child);
                        } else if (child instanceof JSONArray) {
                            scan(child, path + "." + key, depth + 1, count);
                        } else {
                            Log.i(TAG, "media_field path=" + path + "." + key
                                    + " type=" + child.getClass().getSimpleName());
                            scan(child, path + "." + key, depth + 1, count);
                        }
                    } else {
                        scan(child, path + "." + key, depth + 1, count);
                    }
                }
            } else if (value instanceof JSONArray) {
                JSONArray array = (JSONArray) value;
                for (int i = 0; i < array.length() && count[0] < MAX_ITEMS; i++) {
                    scan(array.opt(i), path + "[" + i + "]", depth + 1, count);
                }
            }
        } catch (Throwable ignored) {
            Log.i(TAG, "media_scan_error path=" + path);
        }
    }

    private static void logUrl(String path, String value) {
        if (value == null || value.length() == 0) {
            Log.i(TAG, "media_field path=" + path + " value=empty");
            return;
        }
        try {
            URI uri = URI.create(value);
            String scheme = uri.getScheme() == null ? "" : uri.getScheme();
            String host = uri.getHost() == null ? "" : uri.getHost();
            String p = uri.getRawPath() == null ? "" : uri.getRawPath();
            Log.i(TAG, "media_field path=" + path + " scheme=" + scheme
                    + " host=" + host + " path=" + p + " query=[REDACTED]"
                    + " chars=" + value.length());
        } catch (Throwable t) {
            Log.i(TAG, "media_field path=" + path + " non_uri=true chars=" + value.length());
        }
    }
}
