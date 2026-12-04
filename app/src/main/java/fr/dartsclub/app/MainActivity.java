package fr.dartsclub.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.webkit.*;
import android.speech.tts.TextToSpeech;
import android.view.WindowManager;
import android.os.Vibrator;
import android.os.VibrationEffect;
import java.util.Locale;
import java.io.*;
import org.json.JSONObject;
public class MainActivity extends Activity {
 private WebView web; private TextToSpeech tts; private boolean ready; private String pending;
 @Override public void onCreate(Bundle state){super.onCreate(state);tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS){ready=tts.setLanguage(Locale.UK)>=0;}});web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(false);web.getSettings().setAllowContentAccess(false);web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});web.setWebChromeClient(new WebChromeClient());web.addJavascriptInterface(new Bridge(),"DartsNative");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 public class Bridge {
 @JavascriptInterface public void stopVoice(){runOnUiThread(()->{if(tts!=null)tts.stop();});}
 @JavascriptInterface public void speak(String text,float volume,float speed,boolean flush){runOnUiThread(()->{if(!ready){web.evaluateJavascript("notice('Voix anglaise indisponible : vérifier les réglages Android')",null);return;}Bundle b=new Bundle();b.putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME,Math.max(0,Math.min(1,volume)));tts.setSpeechRate(speed);tts.speak(text,flush?TextToSpeech.QUEUE_FLUSH:TextToSpeech.QUEUE_ADD,b,"darts-"+System.nanoTime());});}
 @JavascriptInterface public void keepAwake(boolean on){runOnUiThread(()->{if(on)getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);});}
 @JavascriptInterface public void vibrate(){runOnUiThread(()->{Vibrator v=(Vibrator)getSystemService(VIBRATOR_SERVICE);if(v!=null&&v.hasVibrator()){if(android.os.Build.VERSION.SDK_INT>=26)v.vibrate(VibrationEffect.createOneShot(35,VibrationEffect.DEFAULT_AMPLITUDE));else v.vibrate(35);}});}
 @JavascriptInterface public void exportFile(String name,String data){runOnUiThread(()->{pending=data;Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType(name.endsWith("csv")?"text/csv":"application/json");i.addCategory(Intent.CATEGORY_OPENABLE);i.putExtra(Intent.EXTRA_TITLE,name);startActivityForResult(i,1);});}
 @JavascriptInterface public void importBackup(){runOnUiThread(()->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,2);});}
 }
 @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);if(result!=RESULT_OK||data==null)return;try{if(req==1){try(OutputStream out=getContentResolver().openOutputStream(data.getData())){out.write(pending.getBytes("UTF-8"));}web.evaluateJavascript("notice('Sauvegarde exportée')",null);}else if(req==2){try(InputStream in=getContentResolver().openInputStream(data.getData());ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] buf=new byte[8192];int n;while((n=in.read(buf))!=-1){out.write(buf,0,n);if(out.size()>20000000)throw new IOException();}web.evaluateJavascript("importBackup("+JSONObject.quote(out.toString("UTF-8"))+")",null);}}}catch(Exception e){web.evaluateJavascript("notice('Erreur de fichier')",null);}}
 @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
}
