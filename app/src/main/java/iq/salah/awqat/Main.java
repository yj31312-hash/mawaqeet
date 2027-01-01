package iq.salah.awqat;
import android.app.*;import android.content.*;import android.os.*;
import android.webkit.*;import android.net.Uri;
public class Main extends Activity{
 ValueCallback<Uri[]> files;
 protected void onCreate(Bundle b){super.onCreate(b);
  WebView v=new WebView(this);v.getSettings().setJavaScriptEnabled(true);v.getSettings().setDomStorageEnabled(true);
  v.addJavascriptInterface(new Bridge(),"Android");
  v.setWebChromeClient(new WebChromeClient(){public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> c,FileChooserParams p){
   if(files!=null)files.onReceiveValue(null);files=c;startActivityForResult(p.createIntent(),1);return true;}});
  v.loadUrl("file:///android_asset/index.html");setContentView(v);}
 protected void onActivityResult(int q,int r,Intent d){if(q==1&&files!=null){files.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r,d));files=null;}}
 class Bridge{
  @JavascriptInterface public void schedule(String json,boolean k20){Sched.prefs(Main.this).edit().putString("t",json).putBoolean("k",k20).apply();Sched.next(Main.this);}
  @JavascriptInterface public void stop(){stopService(new Intent(Main.this,Player.class));}
  @JavascriptInterface public void permissions(){if(Build.VERSION.SDK_INT>=33)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},2);}
 }
}
