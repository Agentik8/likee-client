package app.likeeviewer;

import java.io.IOException;
import java.util.*;
import org.json.*;

/** Откуда берётся лента: общая лента Likee, а если гостю её не дают, видео популярных авторов. */
public class Source {
    private boolean byAuthors;
    private List<String> authors;
    private int turn;
    private final Map<String, String> last = new HashMap<String, String>();

    public synchronized List<Api.Video> next(String country, String language, String lastPostId) throws IOException, JSONException {
        if (!byAuthors) {
            try {
                List<Api.Video> l = Api.recommended(country, language, lastPostId);
                if (!l.isEmpty()) return l;
            } catch (Api.LikeeException e) {
                Diag.add(e.getMessage());
            }
            byAuthors = true;
            Diag.add("Общая лента недоступна, беру видео популярных авторов");
        }
        if (authors == null || authors.isEmpty()) {
            List<String> a = Api.producers(country);
            if (a.isEmpty()) throw new IOException("Likee не вернул популярных авторов для " + country);
            Collections.shuffle(a);
            authors = a;
        }
        List<List<Api.Video>> pages = new ArrayList<List<Api.Video>>();
        IOException failure = null;
        for (int i = 0; i < 3 && i < authors.size(); i++) {
            String uid = authors.get(turn++ % authors.size());
            try {
                List<Api.Video> p = Api.videos(uid, last.containsKey(uid) ? last.get(uid) : "");
                if (!p.isEmpty()) {
                    for (Api.Video video : p) video.profileUid = uid;
                    last.put(uid, p.get(p.size() - 1).postId);
                    pages.add(p);
                }
            } catch (IOException e) {
                failure = e;
            }
        }
        // Чередуем авторов, чтобы подряд не шли ролики одного человека.
        List<Api.Video> mix = new ArrayList<Api.Video>();
        for (int i = 0; i < 30; i++)
            for (List<Api.Video> p : pages)
                if (i < p.size()) mix.add(p.get(i));
        if (mix.isEmpty() && failure != null) throw failure;
        return mix;
    }
}
