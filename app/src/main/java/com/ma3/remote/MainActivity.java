package com.ma3.remote;
import android.app.*; import android.os.*; import android.view.*; import android.webkit.*; import android.widget.*;
public class MainActivity extends Activity {
 WebView web; String url="http://192.168.0.32:8765/";
 void fullscreen(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onCreate(Bundle b){super.onCreate(b); fullscreen(); getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); web=new WebView(this); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(false); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){return !r.getUrl().toString().startsWith(url);} @Override public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e){if(r.isForMainFrame()) new AlertDialog.Builder(MainActivity.this).setMessage("Servidor indisponível. Confira a rede Wi-Fi e INICIAR.bat no PC.").setPositiveButton("Tentar novamente",(d,w)->web.loadUrl(url)).setNegativeButton("Fechar",(d,w)->finish()).show();}}); setContentView(web); web.loadUrl(url); }
 @Override public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)fullscreen();}
}