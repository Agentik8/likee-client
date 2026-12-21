package app.likeediag;
import android.app.Activity; import android.os.Bundle; import android.widget.*; import java.io.*; import java.text.SimpleDateFormat; import java.util.*; import java.util.regex.*;
public class MainActivity extends Activity {
 EditText pkg; TextView status; Button start,stop,export; volatile boolean running=false; File dir;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,24,24,24);
 TextView h=new TextView(this);h.setText("Likee Diagnostic Collector");h.setTextSize(22);l.addView(h);
 TextView n=new TextView(this);n.setText("Video URL Trace: PID/UID, socket→remote endpoint, TCP/UDP endpoints и состояние сокетов из системных таблиц и релевантные Logcat-события Likee. Секреты маскируются. Без чтения TLS payload, PCAP или изменения Likee.");l.addView(n);
 pkg=new EditText(this);pkg.setSingleLine(true);pkg.setText("video.like");pkg.setHint("Package name");l.addView(pkg);
 status=new TextView(this);status.setText("Проверка root…");l.addView(status);
 start=new Button(this);start.setText("Начать сбор");l.addView(start);stop=new Button(this);stop.setText("Остановить");stop.setEnabled(false);l.addView(stop);export=new Button(this);export.setText("Экспорт ZIP");export.setEnabled(false);l.addView(export);setContentView(l);
 new Thread(new Runnable(){public void run(){final String s=su("id; command -v logcat");runOnUiThread(new Runnable(){public void run(){status.setText(s.contains("uid=0")?"Root доступен":"Root не подтверждён: "+s);}});}}).start();
 start.setOnClickListener(new android.view.View.OnClickListener(){public void onClick(android.view.View v){begin();}});stop.setOnClickListener(new android.view.View.OnClickListener(){public void onClick(android.view.View v){running=false;}});export.setOnClickListener(new android.view.View.OnClickListener(){public void onClick(android.view.View v){zip();}});}
 void begin(){if(running)return;String p=pkg.getText().toString().trim();if(!p.matches("[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+")){status.setText("Некорректное имя пакета");return;}
 dir=new File(getExternalFilesDir(null),"capture_"+new SimpleDateFormat("yyyyMMdd_HHmmss",Locale.US).format(new Date()));if(!dir.mkdirs()){status.setText("Не удалось создать каталог");return;}
 running=true;start.setEnabled(false);stop.setEnabled(true);export.setEnabled(false);status.setText("Сбор активен. Выполните действия в Likee и нажмите Остановить.");
 new Thread(new Runnable(){public void run(){collect(p);}}).start();}
 void collect(String p){try{File f=new File(dir,"diagnostics.txt");BufferedWriter w=new BufferedWriter(new FileWriter(f));long end=System.currentTimeMillis()+900000;int i=0;
 while(running&&System.currentTimeMillis()<end){String pid=su("pidof "+p).trim().replaceAll("[^0-9 ]","");String id=pid.isEmpty()?"":pid.split(" ")[0];String ts=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ",Locale.US).format(new Date());
 StringBuilder s=new StringBuilder("\n===== "+ts+" =====\npackage="+p+" pid="+id+"\n");s.append(su("date; id; getprop ro.build.version.release; getprop ro.build.version.sdk"));
 s.append("\n-- process status --\n");if(!id.isEmpty()){
 s.append(su("cat /proc/"+id+"/status 2>/dev/null"));
 s.append("\n-- process cmdline --\n").append(su("tr '\\000' ' ' < /proc/"+id+"/cmdline 2>/dev/null"));
 s.append("\n-- loaded library paths --\n").append(su("cat /proc/"+id+"/maps 2>/dev/null | awk '{print $NF}' | grep '^/' | sort -u"));
 s.append("\n-- socket fd links --\n").append(su("ls -l /proc/"+id+"/fd 2>/dev/null | grep 'socket:'"));
 s.append("\n-- process network counters --\n").append(su("cat /proc/uid_stat/$(awk '/^Uid:/{print $2}' /proc/"+id+"/status)/tcp_snd 2>/dev/null; cat /proc/uid_stat/$(awk '/^Uid:/{print $2}' /proc/"+id+"/status)/tcp_rcv 2>/dev/null"));
 }
 s.append("\n-- kernel socket tables (map fd inode to remote endpoint) --\n").append(su("cat /proc/net/tcp /proc/net/tcp6 /proc/net/udp /proc/net/udp6 2>/dev/null"));
 if(i++%2==0&&!id.isEmpty())s.append("\n-- Likee video/network Logcat (PID-filtered) --\n").append(su("logcat -d --pid="+id+" -t 1500 -v threadtime 2>/dev/null | grep -Ei 'video|play|url|feed|http|https|cdn|media|mp4|hls|dash|exoplayer|mediaplayer|okhttp|cronet|gonet|request|response|error|fail|download|stream' | tail -n 500"));
 w.write(redact(s.toString()));w.flush();Thread.sleep(2500);}
 w.close();}catch(Exception e){try{FileWriter w=new FileWriter(new File(dir,"error.txt"));w.write(e.toString());w.close();}catch(Exception ignored){}}
 running=false;runOnUiThread(new Runnable(){public void run(){start.setEnabled(true);stop.setEnabled(false);export.setEnabled(true);status.setText("Сбор завершён: "+dir.getAbsolutePath());}});}
 String redact(String s){String[] ps={"(?i)(authorization\\s*[:=]\\s*)[^\\s,;]+","(?i)((?:cookie|set-cookie|service[-_]?token|access[-_]?token|refresh[-_]?token|auth[-_]?token|password|passwd|pinCode|pin_code|pincodeCookie|salt)\\s*[:=]\\s*)[^\\r\\n,;]+","(?i)(bearer\\s+)[A-Za-z0-9._~+/-]+=*","(?i)([?&](?:token|access_token|auth|sign|signature|session|key|sid)=)[^&\\s]+","(?i)([?&](?:cookie|password|passwd|pin)=)[^&\\s]+"};for(String p:ps)s=Pattern.compile(p).matcher(s).replaceAll("$1[REDACTED]");return s;}
 String su(String c){StringBuilder b=new StringBuilder();try{Process x=new ProcessBuilder("su","-c",c).redirectErrorStream(true).start();BufferedReader r=new BufferedReader(new InputStreamReader(x.getInputStream()));String q;while((q=r.readLine())!=null)b.append(q).append('\n');x.waitFor();}catch(Exception e){b.append("ERROR ").append(e).append('\n');}return b.toString();}
 void zip(){try{File zf=new File(getExternalFilesDir(null),dir.getName()+".zip");java.util.zip.ZipOutputStream z=new java.util.zip.ZipOutputStream(new FileOutputStream(zf));File[] fs=dir.listFiles();if(fs!=null)for(File f:fs){z.putNextEntry(new java.util.zip.ZipEntry(f.getName()));FileInputStream in=new FileInputStream(f);byte[] a=new byte[8192];int n;while((n=in.read(a))>0)z.write(a,0,n);in.close();z.closeEntry();}z.close();status.setText("ZIP: "+zf.getAbsolutePath());}catch(Exception e){status.setText("Ошибка ZIP: "+e);}}
}