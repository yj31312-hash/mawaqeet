package iq.salah.awqat;
import android.app.*;import android.content.*;import android.os.*;
import android.media.*;import android.net.Uri;
public class Player extends Service{
 MediaPlayer mp;boolean adhan;
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int f,int id){
  if(i==null||"stop".equals(i.getAction())){stopSelf();return START_NOT_STICKY;}
  String name=i.getStringExtra("name");
  NotificationManager n=getSystemService(NotificationManager.class);
  NotificationChannel ch=new NotificationChannel("a","تنبيهات الصلاة",NotificationManager.IMPORTANCE_HIGH);ch.setSound(null,null);n.createNotificationChannel(ch);  PendingIntent stop=PendingIntent.getService(this,2,new Intent(this,Player.class).setAction("stop"),PendingIntent.FLAG_IMMUTABLE);
  boolean isAdhan=name!=null||(mp!=null&&adhan);
  startForeground(1,new Notification.Builder(this,"a").setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
   .setContentTitle(name!=null?"حان وقت صلاة "+name:isAdhan?"حان وقت الصلاة":"تذكير")
   .setDeleteIntent(stop).addAction(new Notification.Action.Builder(null,"إيقاف",stop).build()).build());
  if(name==null&&mp!=null)return START_NOT_STICKY;
  if(mp!=null)mp.release();
  adhan=name!=null;
  try{mp=new MediaPlayer();
   mp.setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ALARM).build());
   mp.setWakeMode(this,PowerManager.PARTIAL_WAKE_LOCK);
   mp.setDataSource(this,Uri.parse("android.resource://"+getPackageName()+"/"+(adhan?R.raw.adhan:R.raw.reminder)));
   mp.setOnCompletionListener(x->stopSelf());mp.prepare();mp.start();
  }catch(Exception e){stopSelf();}
  return START_NOT_STICKY;}
 public void onDestroy(){if(mp!=null)mp.release();mp=null;}
}
