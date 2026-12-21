package app.likeeviewer;
import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.regex.*;
/** Read-only index of MP4 URLs stored by Likee in nerv-cache. Requires granted root. */
public final class RootVideoCache {
 private static final String ROOT="/storage/emulated/0/Android/data/video.like/cache/nerv-cache";
 private static final Pattern MP4=Pattern.compile("(?i)^https?://[^\\s]+?\\.mp4(?:\\?[^\\s]*)?$");
 public static final class Entry {
  public final String url,path; public final long modified,bytes;
  Entry(String u,String p,long m,long b){url=u;path=p;modified=m;bytes=b;}
  public String label(){return path.substring(path.lastIndexOf('/')+1)+"  ·  "+humanSize(bytes)+"\n"+new Date(modified*1000L)+"\n"+path+"\n"+url;}
 }
 private RootVideoCache(){}
 private static String humanSize(long n){if(n<1024)return n+" B";if(n<1024L*1024)return String.format(Locale.US,"%.1f KB",n/1024.0);if(n<1024L*1024*1024)return String.format(Locale.US,"%.1f MB",n/(1024.0*1024));return String.format(Locale.US,"%.2f GB",n/(1024.0*1024*1024));}
 public static List<Entry> scan() throws IOException {
  String command="D='"+ROOT+"'; [ -d \"$D\" ] || { echo CACHE_NOT_FOUND; exit 0; }; "+
   "find \"$D\" -type f 2>/dev/null | head -n 1200 | while IFS= read -r f; do "+
   "u=$(grep -aEo 'https?://[^[:space:][:cntrl:]\\\"<>]+' \"$f\" 2>/dev/null | head -n 4 | tr '\\n' ' '); "+
   "if [ -n \"$u\" ]; then mt=$(stat -c %Y \"$f\" 2>/dev/null); sz=$(wc -c < \"$f\" 2>/dev/null); "+
   "printf '%s\\t%s\\t%s\\t%s\\n' \"$mt\" \"$sz\" \"$f\" \"$u\"; fi; done";
  Process p=new ProcessBuilder("su","-c",command).redirectErrorStream(true).start();
  ByteArrayOutputStream out=new ByteArrayOutputStream(); InputStream in=p.getInputStream(); byte[] buf=new byte[4096];
  for(int n;(n=in.read(buf))>0;){int keep=Math.min(n,Math.max(0,2*1024*1024-out.size()));if(keep>0)out.write(buf,0,keep);}
  try{p.waitFor();}
  catch(InterruptedException e){p.destroy();Thread.currentThread().interrupt();throw new IOException("Чтение кэша прервано");}
  String text=out.toString("UTF-8");
  if(text.contains("CACHE_NOT_FOUND"))throw new IOException("Каталог кэша Likee не найден: "+ROOT);
  Map<String,Entry> unique=new LinkedHashMap<String,Entry>();
  for(String line:text.split("\\r?\\n")){
   String[] f=line.split("\\t",4);if(f.length<4)continue;
   long modified=number(f[0]),bytes=number(f[1]);String path=f[2];
   for(String raw:f[3].trim().split("\\s+")){String url=clean(raw);if(url!=null)unique.put(url,new Entry(url,path,modified,bytes));}
  }
  List<Entry> result=new ArrayList<Entry>(unique.values());
  Collections.sort(result,new Comparator<Entry>(){public int compare(Entry a,Entry b){return Long.compare(b.modified,a.modified);}});
  return result;
 }
 private static long number(String s){try{return Long.parseLong(s.trim());}catch(Exception e){return 0L;}}
 private static String clean(String value){
  while(value.endsWith(")")||value.endsWith(",")||value.endsWith(";"))value=value.substring(0,value.length()-1);
  if(!MP4.matcher(value).matches())return null;
  try{URL u=new URL(value);String host=u.getHost().toLowerCase(Locale.US);
   if(!(host.equals("video.like.video")||host.endsWith(".likee.video")))return null;
   return Api.https(value);
  }catch(Exception e){return null;}
 }
}
