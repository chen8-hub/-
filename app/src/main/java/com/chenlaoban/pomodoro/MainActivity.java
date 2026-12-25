package com.chenlaoban.pomodoro;
import android.app.Activity;import android.content.Intent;import android.net.Uri;import android.os.Bundle;
import android.view.WindowManager;import android.webkit.*;
public class MainActivity extends Activity{
 private WebView web;private ValueCallback<Uri[]> cb;
 protected void onCreate(Bundle b){super.onCreate(b);
  getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
  web=new WebView(this);WebSettings s=web.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
  s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setMediaPlaybackRequiresUserGesture(false);
  web.setWebChromeClient(new WebChromeClient(){
   public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){
    if(cb!=null)cb.onReceiveValue(null);cb=c;
    Intent i=p.createIntent();i.setType("*/*");i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"image/*","video/*"});
    try{startActivityForResult(i,1);}catch(Exception e){cb=null;return false;}return true;}});
  web.loadUrl("file:///android_asset/index.html");setContentView(web);}
 protected void onActivityResult(int r,int res,Intent d){super.onActivityResult(r,res,d);
  if(r==1&&cb!=null){cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(res,d));cb=null;}}
 public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
