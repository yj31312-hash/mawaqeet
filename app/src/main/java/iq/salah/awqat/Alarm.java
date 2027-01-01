package iq.salah.awqat;
import android.app.*;import android.content.*;import android.os.*;
public class Alarm extends BroadcastReceiver{
 public void onReceive(Context c,Intent i){
  if(System.currentTimeMillis()-i.getLongExtra("at",0)<600000){
   try{c.startForegroundService(new Intent(c,Player.class).putExtra("name",i.getStringExtra("name")));}catch(Exception e){android.util.Log.e("awqat","play",e);}}
  Sched.next(c);}
}
