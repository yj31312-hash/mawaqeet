package iq.salah.awqat;
import android.app.*;import android.content.*;import android.os.*;
public class Boot extends BroadcastReceiver{
 public void onReceive(Context c,Intent i){Sched.next(c);}
}
