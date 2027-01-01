package iq.salah.awqat;
import android.app.*;import android.content.*;import android.os.*;
import org.json.JSONArray;import java.util.Calendar;
class Sched{
 static SharedPreferences prefs(Context c){return c.getSharedPreferences("s",0);}
 static void next(Context c){try{
  JSONArray a=new JSONArray(prefs(c).getString("t","[]"));long now=System.currentTimeMillis()+1000,at=0;String name=null;
  for(int i=0;i<a.length();i++){JSONArray x=a.getJSONArray(i);if(x.getLong(0)>now){at=x.getLong(0);name=x.getString(1);break;}}
  if(prefs(c).getBoolean("k",false)){Calendar r=Calendar.getInstance();r.set(Calendar.SECOND,0);r.set(Calendar.MILLISECOND,0);
   r.add(Calendar.MINUTE,20-r.get(Calendar.MINUTE)%20);if(at==0||r.getTimeInMillis()<at){at=r.getTimeInMillis();name=null;}}
  if(at==0)return;
  Intent i=new Intent(c,Alarm.class).putExtra("name",name).putExtra("at",at);
  PendingIntent p=PendingIntent.getBroadcast(c,1,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  AlarmManager m=c.getSystemService(AlarmManager.class);
  if(Build.VERSION.SDK_INT<31||m.canScheduleExactAlarms()){
   PendingIntent open=PendingIntent.getActivity(c,0,new Intent(c,Main.class),PendingIntent.FLAG_IMMUTABLE);
   m.setAlarmClock(new AlarmManager.AlarmClockInfo(at,open),p);
  }else m.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,p);
 }catch(Exception e){android.util.Log.e("awqat","schedule",e);}}
}
