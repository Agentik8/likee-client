package app.likeeviewer;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

/** Запросы к серверу Likee. Без зависимостей от Android, чтобы проверять на обычной Java. */
public class Api {
    public static String apiBase = "https://api.like-video.com";
    public static String siteBase = "https://likee.video";
    /** Public Likee resolver fallback; free tier is rate-limited by the provider. */
    public static String interApiBase = "https://api.interapi.dev/api/v1/likee";
    private static volatile String interApiKey = "";
    public static void setInterApiKey(String value) { interApiKey = value == null ? "" : value.trim(); }
    static final String UA = "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120.0 Mobile Safari/537.36";
    // Likee отдаёт данные отдельного ролика в window.data при iOS-представлении страницы.
    static final String VIDEO_PAGE_UA = "Mozilla/5.0 (iPhone; CPU iPhone OS 14_4 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.0 Mobile/15E148";

    public static class Video {
        public String postId, caption, coverUrl, videoUrl, nickname, likeeId, ownerUid;
        public long views, likes, comments;
    }

    /** Только для тестов на локальной имитации сервера. */
    public static boolean allowHttpForTests;
    private static volatile String token, uid, device;

    public static void session(String newUid, String newToken, String deviceId) {
        uid = newUid; token = newToken; device = deviceId;
    }

    public static String https(String url) {
        return url.startsWith("http://") && !allowHttpForTests ? "https://" + url.substring(7) : url;
    }

    static String http(String url, String body) throws IOException {
        return http(url, body, false, UA);
    }

    /** secret: запрос с паролем, в журнал не попадает ничего, кроме адреса и кода ответа. */
    private static String http(String url, String body, boolean secret) throws IOException {
        return http(url, body, secret, UA);
    }

    private static String http(String url, String body, boolean secret, String userAgent) throws IOException {
        url = https(url);
        if (!url.startsWith("https://") && !allowHttpForTests) throw new IOException("Разрешён только HTTPS");
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setConnectTimeout(10000);
        c.setReadTimeout(15000);
        // Ключ сессии уходит только на сервер API, при входе и с ключом переадресации запрещены.
        String t = token;
        boolean signed = !secret && t != null && url.startsWith(apiBase + "/");
        if (secret || signed) c.setInstanceFollowRedirects(false);
        if (signed) {
            c.setRequestProperty("X-Auth-Token", t);
            c.setRequestProperty("X-Channel", "normal");
            c.setRequestProperty("X-Client-Deviceid", device);
            c.setRequestProperty("X-Uid", uid);
        }
        boolean quiet = secret || token != null;
        c.setRequestProperty("User-Agent", userAgent);
        c.setRequestProperty("Origin", "https://likee.video");
        c.setRequestProperty("Referer", "https://likee.video/");
        try {
            if (body != null) {
                c.setDoOutput(true);
                c.setRequestProperty("Content-Type", "application/json");
                c.setRequestProperty("Accept", "application/json");
                OutputStream o = c.getOutputStream();
                o.write(body.getBytes("UTF-8"));
                o.close();
            }
            int code = c.getResponseCode();
            if (code != 200) {
                String detail = errorSummary(c.getErrorStream(), quiet);
                Diag.add((body == null ? "GET " : "POST ") + url
                        + (body == null || quiet ? "" : "\n  запрос: " + body)
                        + "\n  HTTP " + code + detail);
                throw new IOException("Сервер ответил кодом " + code + detail);
            }
            Diag.add((body == null ? "GET " : "POST ") + url + (body == null || quiet ? "" : "\n  запрос: " + body) + "\n  HTTP " + code);
            InputStream in = c.getInputStream();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            for (int n; (n = in.read(buf)) > 0; ) {
                out.write(buf, 0, n);
                if (out.size() > 8000000) throw new IOException("Слишком большой ответ");
            }
            in.close();
            String text = out.toString("UTF-8");
            Diag.add("  ответ (" + text.length() + " симв.): " + (quiet ? "скрыт, вы вошли в аккаунт" : url.startsWith(apiBase) ? Diag.cut(text, 700) : "страница получена"));
            return text;
        } catch (IOException e) {
            Diag.add("СБОЙ " + url + ": " + e);
            throw e;
        } finally {
            c.disconnect();
        }
    }

    /** Читает только диагностические поля ошибки; полное тело ответа в журнал не попадает. */
    private static String errorSummary(InputStream stream, boolean quiet) {
        if (stream == null) return "";
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            for (int n; (n = stream.read(buf)) > 0 && out.size() < 4096; )
                out.write(buf, 0, Math.min(n, 4096 - out.size()));
            stream.close();
            String raw = out.toString("UTF-8");
            try {
                JSONObject json = new JSONObject(raw);
                int apiCode = json.optInt("code", Integer.MIN_VALUE);
                String message = json.optString("message", "");
                StringBuilder detail = new StringBuilder();
                if (apiCode != Integer.MIN_VALUE) detail.append("; API code ").append(apiCode);
                if (!quiet && message.length() > 0)
                    detail.append("; message: ").append(Diag.cut(message.replaceAll("[\\r\\n]+", " "), 160));
                if (quiet && raw.length() > 0) detail.append("; тело скрыто (авторизованный запрос)");
                return detail.toString();
            } catch (JSONException ignored) {
                return raw.length() == 0 ? "" : "; тело ошибки не-JSON, байт прочитано: " + out.size();
            }
        } catch (IOException ignored) {
            return "; тело ошибки прочитать не удалось";
        }
    }

    /** Разрешает короткую Share-ссылку Likee до конечного MP4 URL. */
    public static String resolveShareUrl(String shareUrl) throws IOException {
        if (shareUrl == null) throw new IOException("Пустая ссылка");
        String current = https(shareUrl.trim());
        URL first = new URL(current);
        String host = first.getHost().toLowerCase(Locale.US);
        if (!host.equals("l.likee.video") && !host.equals("likee.video")
                && !host.equals("www.likee.video") && !host.equals("video.like.video"))
            throw new IOException("Это не поддерживаемая ссылка Likee");
        for (int hop = 0; hop < 8; hop++) {
            URL u = new URL(current);
            if (!"https".equalsIgnoreCase(u.getProtocol())) throw new IOException("Разрешены только HTTPS-ссылки");
            HttpURLConnection c = (HttpURLConnection) u.openConnection();
            c.setInstanceFollowRedirects(false);
            c.setConnectTimeout(10000);
            c.setReadTimeout(15000);
            c.setRequestProperty("User-Agent", VIDEO_PAGE_UA);
            c.setRequestProperty("Accept", "text/html,video/*,*/*");
            c.setRequestProperty("Referer", "https://likee.video/");
            try {
                int code = c.getResponseCode();
                String location = c.getHeaderField("Location");
                if (code == 301 || code == 302 || code == 303 || code == 307 || code == 308) {
                    if (location == null || location.length() == 0) throw new IOException("Likee вернул пустое перенаправление");
                    current = https(new URL(u, location).toString());
                    URL next = new URL(current);
                    String nextHost = next.getHost().toLowerCase(Locale.US);
                    if (!"https".equalsIgnoreCase(next.getProtocol())
                            || !(nextHost.equals("l.likee.video") || nextHost.equals("likee.video")
                            || nextHost.equals("www.likee.video") || nextHost.equals("video.like.video")
                            || nextHost.endsWith(".video.like.video")))
                        throw new IOException("Перенаправление ведёт на неподдерживаемый домен");
                    continue;
                }
                if (code != 200) throw new IOException("Ссылка Likee ответила HTTP " + code);
                String type = c.getContentType();
                if ((type != null && type.toLowerCase(Locale.US).contains("video"))
                        || u.getPath().toLowerCase(Locale.US).endsWith(".mp4")) return current;
                InputStream in = c.getInputStream();
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                for (int n; (n = in.read(buf)) > 0;) {
                    out.write(buf, 0, n);
                    if (out.size() > 3000000) throw new IOException("Страница Share слишком большая");
                }
                in.close();
                String html = out.toString("UTF-8");
                String media = parseVideoUrl(html);
                if (media == null) {
                    Matcher m = Pattern.compile("https?://[^\\s\"'<>]+?\\.mp4[^\\s\"'<>]*", Pattern.CASE_INSENSITIVE).matcher(html);
                    if (m.find()) media = m.group().replace("\\/", "/").replace("&amp;", "&");
                }
                if (media != null) return https(media);
                throw new IOException("В ответе Share-ссылки не найдена ссылка MP4");
            } finally {
                c.disconnect();
            }
        }
        throw new IOException("Слишком много перенаправлений Likee");
    }

    /** Разрешает как прямой MP4, так и короткую Share-ссылку. */
    public static String resolveInputUrl(String value) throws IOException {
        String url = https(value == null ? "" : value.trim());
        if (url.matches("(?i)^https://[^\\s]+\\.mp4(?:\\?[^\\s]*)?$")) {
            if (!validLikeeMediaUrl(url)) throw new IOException("MP4-ссылка ведёт на неподдерживаемый домен");
            return url;
        }
        try {
            return resolveShareUrl(url);
        } catch (IOException directError) {
            try {
                return resolveShareUrlWithInterApi(url);
            } catch (IOException providerError) {
                throw new IOException("Не удалось получить MP4 напрямую (" + directError.getMessage()
                        + "); резервный сервис: " + providerError.getMessage());
            }
        }
    }

    /**
     * Получает серверный MP4 по публичной Share-ссылке через независимый InterAPI.
     * Без ключа действует ограниченный бесплатный лимит; ключи аккаунта Likee сюда не передаются.
     */
    public static String resolveShareUrlWithInterApi(String shareUrl) throws IOException {
        if (shareUrl == null || shareUrl.trim().length() == 0) throw new IOException("Пустая Share-ссылка");
        URL input;
        try { input = new URL(shareUrl.trim()); }
        catch (Exception e) { throw new IOException("Некорректная Share-ссылка"); }
        String host = input.getHost().toLowerCase(Locale.US);
        if (!"https".equalsIgnoreCase(input.getProtocol())
                || !(host.equals("likee.video") || host.equals("www.likee.video") || host.equals("l.likee.video")))
            throw new IOException("Разрешены только HTTPS-ссылки Likee");
        HttpURLConnection c = (HttpURLConnection) new URL(interApiBase + "?url="
                + URLEncoder.encode(shareUrl.trim(), "UTF-8")).openConnection();
        c.setRequestMethod("GET");
        c.setConnectTimeout(15000);
        c.setReadTimeout(60000);
        c.setInstanceFollowRedirects(false);
        c.setRequestProperty("User-Agent", UA);
        c.setRequestProperty("Accept", "application/json");
        String providerKey = interApiKey;
        if (providerKey != null && providerKey.length() > 0) c.setRequestProperty("X-API-Key", providerKey);
        try {
            int status = c.getResponseCode();
            if (status != 200) {
                Diag.add("InterAPI resolver: HTTP " + status + (providerKey.length() > 0 ? " (API key скрыт)" : ""));
                if (status == 401 || status == 403) throw new IOException(providerKey.length() == 0 ? "InterAPI отклонил запрос без ключа; добавьте API-ключ в настройках аккаунта" : "InterAPI отклонил API-ключ (HTTP " + status + ")");
                if (status == 404) throw new IOException("InterAPI: публикация не найдена (HTTP 404). Ключ передан; проверьте Share-ссылку и доступность ролика.");
                if (status == 429) throw new IOException("Исчерпан лимит запросов InterAPI (HTTP 429)");
                throw new IOException("InterAPI ответил HTTP " + status);
            }
            InputStream in = c.getInputStream();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            for (int n; (n = in.read(buf)) > 0;) {
                out.write(buf, 0, n);
                if (out.size() > 1000000) throw new IOException("Ответ InterAPI слишком большой");
            }
            in.close();
            JSONObject json = new JSONObject(out.toString("UTF-8"));
            String candidate = json.optString("video_hd_url", "");
            if (!validLikeeMediaUrl(candidate)) candidate = json.optString("video_url", "");
            if (!validLikeeMediaUrl(candidate)) {
                JSONArray media = json.optJSONArray("media");
                for (int i = 0; media != null && i < media.length(); i++) {
                    JSONObject item = media.optJSONObject(i);
                    if (item == null || !"video".equalsIgnoreCase(item.optString("type", "video"))) continue;
                    candidate = item.optString("url", "");
                    if (!validLikeeMediaUrl(candidate)) candidate = item.optString("download_url", "");
                    if (validLikeeMediaUrl(candidate)) break;
                }
            }
            if (!validLikeeMediaUrl(candidate)) {
                String message = json.optString("message", "");
                throw new IOException(message.length() == 0
                        ? "Сервис не вернул прямой MP4 для этого ролика" : Diag.cut(message, 160));
            }
            Diag.add("InterAPI resolver: получен серверный MP4 URL");
            return candidate;
        } catch (JSONException e) {
            throw new IOException("InterAPI вернул некорректный JSON");
        } finally {
            c.disconnect();
        }
    }

    private static boolean validLikeeMediaUrl(String value) {
        try {
            URL u = new URL(value);
            String h = u.getHost().toLowerCase(Locale.US);
            return "https".equalsIgnoreCase(u.getProtocol())
                    && (h.equals("video.like.video") || h.endsWith(".video.like.video"))
                    && u.getPath().toLowerCase(Locale.US).endsWith(".mp4");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Резервный resolver через Apify. API token передаётся только в Authorization header,
     * не сохраняется и не попадает в диагностический журнал.
     */
    public static String resolveShareUrlWithApify(String shareUrl, String apiToken) throws IOException {
        if (shareUrl == null || apiToken == null || apiToken.trim().length() == 0)
            throw new IOException("Для резервного поиска нужны Share-ссылка и Apify API token");
        URL inputUrl = new URL(shareUrl.trim());
        String host = inputUrl.getHost().toLowerCase(Locale.US);
        if (!"https".equalsIgnoreCase(inputUrl.getProtocol())
                || !(host.equals("likee.video") || host.equals("www.likee.video") || host.equals("l.likee.video")))
            throw new IOException("Apify принимает только HTTPS-ссылки Likee");
        JSONObject input = new JSONObject();
        JSONArray starts = new JSONArray();
        JSONObject item = new JSONObject();
        try {
            item.put("url", shareUrl.trim());
            starts.put(item);
            input.put("startUrls", starts);
            input.put("maxItems", 1);
        } catch (JSONException e) {
            throw new IOException("Не удалось подготовить запрос Apify");
        }
        HttpURLConnection c = (HttpURLConnection) new URL(
                "https://api.apify.com/v2/acts/lagenuina_agency~likee-scraper/run-sync-get-dataset-items").openConnection();
        c.setRequestMethod("POST");
        c.setConnectTimeout(15000);
        c.setReadTimeout(120000);
        c.setInstanceFollowRedirects(false);
        c.setRequestProperty("Authorization", "Bearer " + apiToken.trim());
        c.setRequestProperty("Content-Type", "application/json");
        c.setRequestProperty("Accept", "application/json");
        c.setDoOutput(true);
        try {
            OutputStream out = c.getOutputStream();
            out.write(input.toString().getBytes("UTF-8"));
            out.close();
            int status = c.getResponseCode();
            if (status != 200) {
                Diag.add("Apify resolver: HTTP " + status + " (токен и тело ответа скрыты)");
                throw new IOException(status == 401 || status == 403
                        ? "Apify отклонил API token (HTTP " + status + ")"
                        : "Apify вернул HTTP " + status);
            }
            InputStream in = c.getInputStream();
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            for (int n; (n = in.read(buffer)) > 0;) {
                bytes.write(buffer, 0, n);
                if (bytes.size() > 2000000) throw new IOException("Ответ Apify слишком большой");
            }
            in.close();
            JSONArray rows = new JSONArray(bytes.toString("UTF-8"));
            for (int i = 0; i < rows.length(); i++) {
                JSONObject row = rows.optJSONObject(i);
                if (row == null) continue;
                String candidate = row.optString("videoUrl", "");
                if (candidate.length() == 0) candidate = row.optString("downloadUrl", "");
                if (!validApifyMediaUrl(candidate)) continue;
                Diag.add("Apify resolver: прямой MP4 URL получен");
                return candidate;
            }
            Diag.add("Apify resolver: Actor не вернул прямой MP4 URL");
            throw new IOException("Apify не вернул MP4. Для этого ролика Likee может не публиковать прямую ссылку.");
        } catch (JSONException e) {
            throw new IOException("Apify вернул некорректный JSON");
        } finally {
            c.disconnect();
        }
    }

    private static boolean validApifyMediaUrl(String value) {
        try {
            URL u = new URL(value);
            String h = u.getHost().toLowerCase(Locale.US);
            return "https".equalsIgnoreCase(u.getProtocol())
                    && (h.equals("video.like.video") || h.endsWith(".video.like.video"))
                    && u.getPath().toLowerCase(Locale.US).endsWith(".mp4");
        } catch (Exception e) {
            return false;
        }
    }

    /** uid из HTML страницы профиля или null. */
    public static String parseUid(String html) {
        Matcher m = Pattern.compile("window\\.data\\s*=\\s*\\{").matcher(html);
        if (!m.find()) return null;
        int u = html.indexOf("userinfo", m.end());
        if (u < 0) return null;
        Matcher id = Pattern.compile("[\"']?\\buid[\"']?\\s*:\\s*[\"']?(\\d+)").matcher(html);
        return id.find(u) ? id.group(1) : null;
    }

    public static String profileUrl(String name) throws IOException {
        if (name.startsWith("@")) name = name.substring(1);
        return siteBase + "/@" + URLEncoder.encode(name, "UTF-8").replace("+", "%20");
    }

    public static String findUid(String name) throws IOException {
        return parseUid(http(profileUrl(name), null));
    }

    public static List<Video> videos(String uid, String lastPostId) throws IOException, JSONException {
        JSONObject req = new JSONObject();
        req.put("uid", uid);
        req.put("count", 30);
        req.put("lastPostId", lastPostId);
        req.put("tabType", 0);
        List<Video> result = videoList("getUserVideo", req);
        for (Video video : result) video.ownerUid = uid;
        return result;
    }

    /** Лента рекомендаций для гостя. */
    public static List<Video> recommended(String country, String language, String lastPostId) throws IOException, JSONException {
        JSONObject req = new JSONObject();
        req.put("language", language);
        req.put("country", country);
        req.put("startNum", 200);
        req.put("fetchNum", 10);
        req.put("lastPostId", lastPostId);
        String requestUid = uid;
        if (requestUid == null || requestUid.length() == 0) requestUid = "1"; // гостевой UID API
        req.put("uid", requestUid);
        String requestDevice = device;
        if (requestDevice != null && requestDevice.length() > 0) req.put("deviceId", requestDevice);
        req.put("scene", "WELOG_POPULAR");
        return videoList("getSquareVideos", req);
    }

    public static long retryDelay = 1500;

    public static class LikeeException extends IOException {
        public final int code;
        LikeeException(int code, String method, String message) {
            super("Ошибка Likee " + code + " в " + method + ": " + message);
            this.code = code;
        }
    }

    /** Запрос к API. При 52010 (system busy) повторяем ещё два раза с паузой. body == null означает GET. */
    static JSONObject call(String method, String path, String body) throws IOException, JSONException {
        JSONObject r = new JSONObject(http(apiBase + "/likee-activity-flow-micro/" + path, body));
        int code = r.optInt("code", -1);
        if (code == 0) return r;
        if (code == 52010) Diag.add("  52010: повтор отключён — Likee стабильно возвращает system busy");
        throw new LikeeException(code, method, r.optString("message"));
    }

    private static List<Video> videoList(String method, JSONObject req) throws IOException, JSONException {
        JSONObject data = call(method, "videoApi/" + method, req.toString()).optJSONObject("data");
        List<Video> list = new ArrayList<Video>();
        JSONArray a = data == null ? null : data.optJSONArray("videoList");
        for (int i = 0; a != null && i < a.length(); i++) {
            JSONObject j = a.getJSONObject(i);
            Video v = new Video();
            v.postId = text(j, "postId");
            v.likeeId = text(j, "likeeId");
            v.ownerUid = firstText(j, "uid", "userId", "user_id", "authorUid", "author_uid");
            v.caption = text(j, "msgText");
            v.coverUrl = https(text(j, "coverUrl"));
            v.videoUrl = https(firstText(j, "videoUrl", "video_url", "videoWaterUrl", "video_water_url",
                    "videoNoWaterUrl", "video_no_water_url", "playUrl", "play_url", "downloadUrl", "download_url"));
            // Some Likee responses wrap media fields inside nested video/originVideoInfo objects.
            if (v.videoUrl.length() == 0) {
                String nestedUrl = findVideoInfoUrl(j, v.postId, 0);
                if (nestedUrl != null) v.videoUrl = https(nestedUrl);
            }
            v.nickname = text(j, "nickname");
            v.views = j.optLong("playCount");
            v.likes = j.optLong("likeCount");
            v.comments = j.optLong("commentCount");
            list.add(v);
        }
        if (list.isEmpty()) {
            Diag.add("  видео в ответе: 0; data.videoList отсутствует или пуст");
        } else {
            Diag.add("  видео в ответе: " + list.size() + ", у первого videoUrl="
                    + (list.get(0).videoUrl.length() > 0 ? "есть" : "пуст"));
            JSONObject first = a.optJSONObject(0);
            if (first != null) {
                StringBuilder fields = new StringBuilder();
                java.util.Iterator<String> it = first.keys();
                while (it.hasNext()) {
                    if (fields.length() > 0) fields.append(", ");
                    fields.append(it.next());
                }
                Object rawUrl = first.opt("videoUrl");
                Diag.add("  поля первого ролика: " + fields);
                Diag.add("  тип videoUrl: " + (rawUrl == null ? "отсутствует" :
                        rawUrl == JSONObject.NULL ? "JSON null" : rawUrl.getClass().getSimpleName()));
            }
        }
        return list;
    }

    private static String text(JSONObject j, String key) {
        return j.isNull(key) ? "" : j.optString(key);
    }

    /** Разные версии Likee используют разные имена поля прямого MP4. */
    private static String firstText(JSONObject j, String... keys) {
        for (String key : keys) {
            String value = decodeMediaUrl(text(j, key));
            if (value != null && value.startsWith("http") && value.toLowerCase(Locale.US).contains(".mp4"))
                return value;
        }
        return "";
    }

    /** uid популярных авторов страны. */
    public static List<String> producers(String country) throws IOException, JSONException {
        JSONObject data = call("getProducerList", "RecommendApi/getProducerList?type=0&country=" + URLEncoder.encode(country, "UTF-8"), null).optJSONObject("data");
        JSONArray a = data == null ? null : data.optJSONArray("items");
        List<String> uids = new ArrayList<String>();
        for (int i = 0; a != null && i < a.length(); i++) {
            JSONObject j = a.getJSONObject(i);
            for (String key : new String[] {"uid", "posterUid", "userUid", "userId"}) {
                String id = text(j, key);
                if (id.matches("\\d+")) { uids.add(id); break; }
            }
        }
        if (uids.isEmpty() && a != null && a.length() > 0) Diag.add("  не нашёл uid; поля автора: " + a.getJSONObject(0).names());
        return uids;
    }

    public static boolean playable(Video v) {
        if (v.videoUrl.length() > 0) return v.videoUrl.contains(".mp4");
        return v.likeeId.length() > 0 && v.postId.length() > 0;
    }

    /** Возвращает позицию закрывающей скобки объекта, учитывая строки и экранирование. */
    private static int objectEnd(String source, int open) {
        int depth = 0;
        char quote = 0;
        boolean escaped = false;
        for (int i = open; i < source.length(); i++) {
            char c = source.charAt(i);
            if (quote != 0) {
                if (escaped) escaped = false;
                else if (c == '\\') escaped = true;
                else if (c == quote) quote = 0;
            } else if (c == '"' || c == '\'') {
                quote = c;
            } else if (c == '{') {
                depth++;
            } else if (c == '}' && --depth == 0) {
                return i;
            }
        }
        return source.length() - 1;
    }

    private static String videoUrlField(String source, int start, int end) {
        Matcher u = Pattern.compile("[\"']?\\bvideo_url[\"']?\\s*:\\s*[\"']((?:\\\\.|[^\"'\\\\])*)[\"']").matcher(source);
        u.region(start, Math.max(start, end));
        if (!u.find()) return null;
        String value = u.group(1).replace("\\/", "/").replace("\\u0026", "&");
        return value.startsWith("http://") || value.startsWith("https://") ? value : null;
    }

    private static String decodeMediaUrl(String value) {
        if (value == null) return null;
        return value.replace("\\/", "/")
                .replace("\\u0026", "&").replace("\\u003d", "=")
                .replace("\\u003D", "=").replace("&amp;", "&")
                .replace("\\u002F", "/").replace("\\u002f", "/")
                .trim();
    }

    /** Ищет MP4 в старом window.data и в новых вариантах HTML/JS-разметки Likee. */
    public static String parseVideoUrl(String html) {
        if (html == null || html.length() == 0) return null;
        Matcher m = Pattern.compile("window\\.data\\s*=\\s*\\{").matcher(html);
        if (m.find()) {
            int open = html.indexOf('{', m.start());
            int end = objectEnd(html, open);
            Matcher nested = Pattern.compile("[\"']?originVideoInfo[\"']?\\s*:\\s*\\{").matcher(html);
            nested.region(open + 1, end);
            if (nested.find()) {
                int nestedOpen = html.indexOf('{', nested.start());
                String value = videoUrlField(html, nestedOpen, objectEnd(html, nestedOpen));
                if (value != null) return decodeMediaUrl(value);
            }
            String value = videoUrlField(html, open + 1, end);
            if (value != null) return decodeMediaUrl(value);
        }

        // Разметка страницы меняется: videoUrl/playUrl могут находиться вне window.data.
        Matcher fields = Pattern.compile("[\"']?(?:video_url|videoUrl|play_url|playUrl)[\"']?\\s*:\\s*[\"']((?:\\\\.|[^\"'\\\\])*)[\"']", Pattern.CASE_INSENSITIVE).matcher(html);
        while (fields.find()) {
            String value = decodeMediaUrl(fields.group(1));
            if (value.startsWith("http://") || value.startsWith("https://")) return value;
        }

        // Последний резерв: абсолютный MP4 URL в script, video source или meta-теге.
        String normalized = decodeMediaUrl(html);
        Matcher mp4 = Pattern.compile("https?://[^\\s\"'<>]+?\\.mp4(?:\\?[^\\s\"'<>]*)?", Pattern.CASE_INSENSITIVE).matcher(normalized);
        if (mp4.find()) return decodeMediaUrl(mp4.group());
        return null;
    }

    /** Извлекает URL нужного ролика из getVideoInfo, включая вложенные массивы API. */
    private static String findVideoInfoUrl(Object node, String postId, int depth) {
        if (node == null || depth > 12) return null;
        if (node instanceof JSONObject) {
            JSONObject obj = (JSONObject) node;
            String id = text(obj, "postId");
            String url = firstText(obj, "videoUrl", "video_url", "videoWaterUrl", "video_water_url",
                    "videoNoWaterUrl", "video_no_water_url", "playUrl", "play_url", "downloadUrl", "download_url");
            if (url.length() > 0 && (id.length() == 0 || id.equals(postId))) return url;
            java.util.Iterator<String> keys = obj.keys();
            while (keys.hasNext()) {
                String found = findVideoInfoUrl(obj.opt(keys.next()), postId, depth + 1);
                if (found != null) return found;
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                String found = findVideoInfoUrl(array.opt(i), postId, depth + 1);
                if (found != null) return found;
            }
        }
        return null;
    }

    /** Запрашивает URL конкретного поста через videoApi/getVideoInfo. */
    private static String resolveByPostId(Video v) throws IOException {
        try {
            JSONObject request = new JSONObject();
            request.put("postIds", v.postId);
            JSONObject response = call("getVideoInfo", "videoApi/getVideoInfo", request.toString());
            String url = findVideoInfoUrl(response.opt("data"), v.postId, 0);
            if (url != null) {
                Diag.add("  getVideoInfo: ссылка на MP4 получена");
                return https(url);
            }
            Diag.add("  getVideoInfo: сервер не вернул videoUrl для " + v.postId);
        } catch (JSONException e) {
            Diag.add("  getVideoInfo: ошибка разбора ответа");
        } catch (LikeeException e) {
            Diag.add("  getVideoInfo недоступен: код " + e.code);
        }
        return null;
    }

    /** Краткая диагностика HTML без записи всей страницы в журнал. */
    private static void diagnoseVideoPage(String html, Video v) {
        String title = "";
        Matcher t = Pattern.compile("(?is)<title[^>]*>(.*?)</title>").matcher(html);
        if (t.find()) title = t.group(1).replaceAll("\\s+", " ").trim();
        if (title.length() > 120) title = title.substring(0, 120);
        String[] markers = new String[] {"window.data", "originVideoInfo", "video_url",
                "videoUrl", "play_url", "playUrl", ".mp4", "og:video", "__NEXT_DATA__",
                "captcha", "cloudflare", "login"};
        StringBuilder found = new StringBuilder();
        for (String marker : markers) {
            if (html.toLowerCase(Locale.US).contains(marker.toLowerCase(Locale.US))) {
                if (found.length() > 0) found.append(", ");
                found.append(marker);
            }
        }
        Matcher scripts = Pattern.compile("(?is)<script\\b").matcher(html);
        int scriptCount = 0;
        while (scripts.find()) scriptCount++;
        String excerpt = html.replaceAll("(?is)<(script|style)\\b.*?</\\1>", " ")
                .replaceAll("(?s)<[^>]+>", " ").replaceAll("\\s+", " ").trim();
        if (excerpt.length() > 260) excerpt = excerpt.substring(0, 260);
        Diag.add("  HTML диагностика postId=" + v.postId + ": длина=" + html.length()
                + ", title=«" + title + "», script=" + scriptCount
                + ", маркеры=[" + found + "]");
        if (excerpt.length() > 0) Diag.add("  HTML текст: " + excerpt);
    }

    /** Если список не содержит MP4, пробуем API детализации поста, затем HTML-страницу. */
    public static String resolve(Video v) throws IOException {
        if (v.videoUrl.length() > 0) return v.videoUrl;
        IOException providerError = null;
        if (v.postId != null && v.postId.matches("\\d+") && v.likeeId != null && v.likeeId.length() > 0) {
            try {
                String share = profileUrl(v.likeeId) + "/video/" + v.postId;
                String fromProvider = resolveShareUrlWithInterApi(share);
                v.videoUrl = fromProvider;
                return fromProvider;
            } catch (IOException e) {
                providerError = e;
                Diag.add("InterAPI resolver не сработал: " + e.getMessage());
            }
        }
        if (v.postId != null && v.postId.length() > 0) {
            String fromApi = resolveByPostId(v);
            if (fromApi != null) { v.videoUrl = fromApi; return fromApi; }
        }
        String pageUrl = profileUrl(v.likeeId) + "/video/" + v.postId;
        String page = http(pageUrl, null, false, VIDEO_PAGE_UA);
        String url = parseVideoUrl(page);
        if (url == null) {
            Diag.add("  iPhone-представление страницы не содержит MP4; пробую Android Chrome");
            String androidPage = http(pageUrl, null, false, UA);
            url = parseVideoUrl(androidPage);
            if (url == null) {
                diagnoseVideoPage(page, v);
                diagnoseVideoPage(androidPage, v);
                Diag.add("  Итог: getVideoInfo и два варианта HTML не содержат извлекаемого MP4");
                throw new IOException("Likee не выдал MP4; диагностика двух вариантов HTML сохранена" + (providerError == null ? "" : ". InterAPI: " + providerError.getMessage()));
            }
            Diag.add("  MP4 извлечён из HTML в Android-представлении страницы");
        }
        Diag.add("  MP4 извлечён из HTML страницы ролика");
        v.videoUrl = https(url);
        return v.videoUrl;
    }

    /** Вход по почте или телефону. Возвращает {uid, ключ сессии}. */
    public static String[] login(String account, String password, String country, String language, String deviceId)
            throws IOException, JSONException {
        JSONObject req = new JSONObject();
        req.put("deviceId", deviceId);
        req.put("countryCode", country);
        req.put("account", account);
        req.put("lang", language);
        req.put("password", md5(password));
        String method = account.contains("@") ? "loginByEmailAndPwd" : "loginByTelAndPwd";
        JSONObject r;
        try {
            r = new JSONObject(http(apiBase + "/likee-activity-flow-micro/accountApi/" + method, req.toString(), true));
        } catch (JSONException e) {
            // Текст ошибки разбора может содержать часть ответа, поэтому не передаём его дальше.
            throw new IOException("Непонятный ответ сервера");
        }
        int code = r.optInt("code", -1);
        Diag.add("  вход: код " + code);
        if (code != 0) throw new LikeeException(code, method, code == 52010 ? "system busy" : "вход отклонён");
        JSONObject data = r.optJSONObject("data");
        String id = data == null ? "" : text(data, "uid");
        String key = data == null ? "" : text(data, "cookie");
        if (!id.matches("\\d+") || key.length() == 0) throw new IOException("Сервер не выдал ключ сессии");
        return new String[] {id, key};
    }

    public static void checkSession() throws IOException, JSONException {
        call("checkCookie", "accountApi/checkCookie", new JSONObject().put("uid", uid).toString());
    }

    private static String md5(String s) throws IOException {
        try {
            StringBuilder b = new StringBuilder();
            for (byte x : java.security.MessageDigest.getInstance("MD5").digest(s.getBytes("UTF-8")))
                b.append(String.format(Locale.US, "%02x", x & 255));
            return b.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IOException("MD5 недоступен");
        }
    }
}
