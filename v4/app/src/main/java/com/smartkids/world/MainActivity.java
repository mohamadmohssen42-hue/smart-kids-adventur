package com.smartkids.world;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.JavascriptInterface;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
public class MainActivity extends Activity {
private TextToSpeech speech;
private boolean ready=false;
@Override public void onCreate(Bundle state) {
super.onCreate(state);
speech=new TextToSpeech(this,status -> ready=status==TextToSpeech.SUCCESS);
WebView view=new WebView(this);
view.getSettings().setJavaScriptEnabled(true);
view.getSettings().setDomStorageEnabled(true);
view.getSettings().setAllowFileAccess(false);
view.addJavascriptInterface(new Object(){
@JavascriptInterface public void speak(String word,String language){runOnUiThread(()->{if(ready){speech.setLanguage(Locale.forLanguageTag(language));speech.speak(word,TextToSpeech.QUEUE_FLUSH,null,"animal");}});}
},"AnimalVoice");
setContentView(view);view.loadUrl("file:///android_asset/index.html");
}
@Override protected void onDestroy(){if(speech!=null)speech.shutdown();super.onDestroy();}
}