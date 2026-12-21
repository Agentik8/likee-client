package app.likeeviewer;

import java.text.SimpleDateFormat;
import java.util.*;

/** Журнал запросов и ошибок в памяти: последние 80 записей. */
public class Diag {
    private static final LinkedList<String> log = new LinkedList<String>();

    public static synchronized void add(String s) {
        s = s.replaceAll("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}", "[почта скрыта]");
        log.add(new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date()) + " " + s);
        while (log.size() > 80) log.removeFirst();
    }

    public static synchronized String text() {
        StringBuilder b = new StringBuilder();
        for (String s : log) b.append(s).append('\n');
        return b.toString();
    }

    static String cut(String s, int n) {
        return s.length() <= n ? s : s.substring(0, n) + "…";
    }
}
