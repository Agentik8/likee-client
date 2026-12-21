import app.likeeviewer.Api;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.*;

public class ApiTest {
    static void check(boolean ok, String what) { if (!ok) throw new AssertionError(what); System.out.println("OK " + what); }
    public static void main(String[] args) throws Exception {
        final byte[] good = Files.readAllBytes(Paths.get(args[0]));
        final byte[] bad = Files.readAllBytes(Paths.get(args[1]));
        final String[] seen = new String[1];
        final String[] videoPageAgent = new String[1];
        HttpServer s = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        s.createContext("/", x -> {
            seen[0] = new String(x.getRequestBody().readAllBytes(), "UTF-8");
            videoPageAgent[0] = x.getRequestHeaders().getFirst("User-Agent");
            byte[] r = x.getRequestURI().getPath().contains("/video/") && videoPageAgent[0] != null && videoPageAgent[0].contains("iPhone")
                ? "window.data = {\"originVideoInfo\":{\"video_url\":\"https:\\/\\/v.x/integration.mp4\"}};".getBytes("UTF-8")
                : x.getRequestURI().getPath().contains("/loginBy") ? "{\"code\":0,\"data\":{\"uid\":\"42\",\"cookie\":\"SECRET-TOKEN\"}}".getBytes("UTF-8")
                : x.getRequestURI().getPath().endsWith("getProducerList") ? "{\"code\":0,\"data\":{\"items\":[{\"uid\":\"30007\"},{\"uid\":55}]}}".getBytes("UTF-8")
                : seen[0].contains("\"country\":\"XX\"") ? "{\"code\":52010,\"message\":\"system busy\"}".getBytes("UTF-8")
                : seen[0].contains("\"uid\":\"404\"") ? bad : good;
            x.sendResponseHeaders(200, r.length); x.getResponseBody().write(r); x.close();
        });
        s.start();
        Api.allowHttpForTests = true;
        Api.apiBase = "http://127.0.0.1:" + s.getAddress().getPort();
        java.util.List<Api.Video> v = Api.videos("30007", "");
        check(!v.isEmpty() && v.get(0).videoUrl.contains(".mp4") && v.get(0).likes == 3961, "разбор списка видео: " + v.size());
        check(seen[0].contains("\"tabType\":0") && seen[0].contains("\"lastPostId\":\"\""), "тело запроса");
        java.util.List<Api.Video> f = Api.recommended("RU", "ru", "abc");
        check(!f.isEmpty() && seen[0].contains("WELOG_POPULAR") && seen[0].contains("\"lastPostId\":\"abc\""), "запрос и разбор рекомендаций");
        try { Api.videos("404", ""); check(false, "ошибка сервера"); }
        catch (java.io.IOException e) { check(e.getMessage().contains("41001"), "ошибка сервера"); }
        check("925".equals(Api.parseUid("<script>window.data = {userinfo:{user_name:'a',uid:'925'}};</script>")), "uid из JS-объекта");
        check("77".equals(Api.parseUid("window.data = {\"userinfo\":{\"uid\":77}};")), "uid из JSON");
        check(Api.parseUid("<html></html>") == null, "страница без данных");
        Api.retryDelay = 1;
        app.likeeviewer.Source src = new app.likeeviewer.Source();
        java.util.List<Api.Video> mix = src.next("XX", "ru", "");
        check(!mix.isEmpty() && app.likeeviewer.Diag.text().contains("52010, повтор 2"), "52010: повторы и переход на ленту авторов");
        check("http://v.x/a_4.mp4?a=1&b=2".equals(Api.parseVideoUrl("window.data = {\"video_url\":\"http:\\/\\/v.x\\/a_4.mp4?a=1\\u0026b=2\"};")), "ссылка на файл со страницы видео");
        check("https://v.x/nested.mp4?a=1&b=2".equals(Api.parseVideoUrl("window.data = {\"originVideoInfo\":{\"video_url\":\"https:\\/\\/v.x/nested.mp4?a=1\\u0026b=2\"}};")), "ссылка из originVideoInfo");
        check("https://v.x/root.mp4".equals(Api.parseVideoUrl("window.data = {\"video_url\":\"https://v.x/root.mp4\"};")), "корневая ссылка на файл");
        check("https://cdn.x/new.mp4?a=1&b=2".equals(Api.parseVideoUrl("<script>window.__INITIAL_STATE__={\\\"videoUrl\\\":\\\"https:\\\\/\\\\/cdn.x/new.mp4?a=1\\u0026b=2\\\"}</script>")), "ссылка из нового JS state вне window.data");
        check("https://cdn.x/tag.mp4?token=abc&x=1".equals(Api.parseVideoUrl("<video src=\\\"https://cdn.x/tag.mp4?token=abc&amp;x=1\\\"></video>")), "ссылка из HTML video src");
        Api.siteBase = Api.apiBase;
        Api.Video resolved = new Api.Video();
        resolved.likeeId = "creator";
        resolved.postId = "123";
        check("https://v.x/integration.mp4".equals(Api.resolve(resolved)), "получение URL с iOS User-Agent");
        check(videoPageAgent[0] != null && videoPageAgent[0].contains("iPhone"), "iOS User-Agent для страницы видео");
        Api.siteBase = "https://likee.video";
        String[] k = Api.login("me@example.com", "hunter2pass", "RU", "ru", "dev1");
        check(k[0].equals("42") && seen[0].contains("2ab96390c7dbe3439de74d0c9b0b1767") == false && !seen[0].contains("hunter2pass"), "вход: пароль не уходит открытым текстом");
        Api.session(k[0], k[1], "dev1");
        Api.videos("42", "");
        String log = app.likeeviewer.Diag.text();
        check(!log.contains("me@example.com") && !log.contains("hunter2pass") && !log.contains("SECRET-TOKEN") && !log.contains("\"uid\":\"42\""), "в журнале нет данных аккаунта");
        Api.allowHttpForTests = false;
        check(Api.https("http://video.like.video/a.mp4").equals("https://video.like.video/a.mp4"), "http заменяется на https");
        s.stop(0);
    }
}
