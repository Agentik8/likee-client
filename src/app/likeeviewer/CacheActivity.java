package app.likeeviewer;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;
import java.util.concurrent.*;
public class CacheActivity extends Activity {
 private final ExecutorService worker=Executors.newSingleThreadExecutor();
 private TextView status; private ListView list;
 private ArrayList<RootVideoCache.Entry> entries=new ArrayList<RootVideoCache.Entry>();
 @Override protected void onCreate(Bundle b){
  super.onCreate(b);LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(16,16,16,16);
  TextView title=new TextView(this);title.setText("Каталог видео из кэша Likee");title.setTextSize(20);root.addView(title);
  TextView note=new TextView(this);note.setText("Чтение nerv-cache только через root. Файлы Likee не изменяются. Выберите найденную MP4-ссылку для воспроизведения.");root.addView(note);
  Button refresh=new Button(this);refresh.setText("Сканировать кэш");refresh.setOnClickListener(new View.OnClickListener(){public void onClick(View v){scan();}});root.addView(refresh);
  status=new TextView(this);status.setText("Нажмите «Сканировать кэш» и разрешите root-доступ.");root.addView(status);
  list=new ListView(this);root.addView(list,new LinearLayout.LayoutParams(-1,0,1));
  list.setOnItemClickListener(new AdapterView.OnItemClickListener(){public void onItemClick(AdapterView<?> p,View v,int pos,long id){
   if(pos<entries.size()){RootVideoCache.Entry e=entries.get(pos);startActivity(new Intent(CacheActivity.this,PlayerActivity.class).putExtra("url",e.url));}
  }});
  setContentView(root);scan();
 }
 private void scan(){
  status.setText("Сканирование /Android/data/video.like/cache/nerv-cache…");
  worker.execute(new Runnable(){public void run(){
   List<RootVideoCache.Entry> found=null;String error=null;try{found=RootVideoCache.scan();}catch(Exception e){error=e.getMessage();}
   final List<RootVideoCache.Entry> result=found;final String problem=error;
   runOnUiThread(new Runnable(){public void run(){if(isFinishing())return;
    if(problem!=null){status.setText("Не удалось прочитать кэш: "+problem);entries.clear();list.setAdapter(new ArrayAdapter<String>(CacheActivity.this,android.R.layout.simple_list_item_1,new String[0]));return;}
    entries=new ArrayList<RootVideoCache.Entry>(result);Set<String> files=new HashSet<String>();for(RootVideoCache.Entry e:entries)files.add(e.path);status.setText("Найдено MP4-ссылок: "+entries.size()+" в "+files.size()+" файлах. Сканируется до 1200 файлов кэша; сначала новые записи.");
    ArrayList<String> labels=new ArrayList<String>();for(RootVideoCache.Entry e:entries)labels.add(e.label());
    list.setAdapter(new ArrayAdapter<String>(CacheActivity.this,android.R.layout.simple_list_item_1,labels));
   }});
  }});
 }
 @Override protected void onDestroy(){worker.shutdownNow();super.onDestroy();}
}
