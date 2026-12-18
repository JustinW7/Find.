package com.find.finance;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.widget.Toast;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.view.WindowInsets;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private WebView web;
    private ValueCallback<Uri[]> upload;
    private String pendingExport;
    private static final int EXPORT=700, IMPORT=701;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        FrameLayout root=new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(27,27,27));
        web=new WebView(this);
        web.setBackgroundColor(Color.rgb(27,27,27));
        root.addView(web,new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.MATCH_PARENT));
        setContentView(root);
        if(android.os.Build.VERSION.SDK_INT>=35){
            root.setOnApplyWindowInsetsListener((v,insets)->{
                android.graphics.Insets i=insets.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());
                android.graphics.Insets k=insets.getInsets(WindowInsets.Type.ime());
                v.setPadding(i.left,i.top,i.right,Math.max(i.bottom,k.bottom));return insets;
            });
        }
        WebSettings s=web.getSettings();
        s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setBlockNetworkLoads(true);
        s.setAllowFileAccessFromFileURLs(false);s.setAllowUniversalAccessFromFileURLs(false);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest req){return true;}
        });
        web.setWebChromeClient(new WebChromeClient(){
            @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){
                if(upload!=null)upload.onReceiveValue(null);upload=cb;
                Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");
                try{startActivityForResult(i,IMPORT);}catch(Exception e){upload.onReceiveValue(null);upload=null;}
                return true;
            }
        });
        web.addJavascriptInterface(new Object(){
            @JavascriptInterface public void saveFile(String name,String content,String mime){runOnUiThread(()->{
                pendingExport=content;Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType(mime);i.putExtra(Intent.EXTRA_TITLE,name);
                try{startActivityForResult(i,EXPORT);}catch(Exception e){pendingExport=null;Toast.makeText(MainActivity.this,"Unable to open file picker",Toast.LENGTH_SHORT).show();}
            });}
        },"Android");
        web.loadUrl("file:///android_asset/index.html");
    }
    @Override protected void onActivityResult(int request,int result,Intent intent){
        super.onActivityResult(request,result,intent);
        if(request==IMPORT&&upload!=null){upload.onReceiveValue(result==RESULT_OK&&intent!=null&&intent.getData()!=null?new Uri[]{intent.getData()}:null);upload=null;}
        if(request==EXPORT){
            if(result==RESULT_OK&&intent!=null&&pendingExport!=null){try(OutputStream out=getContentResolver().openOutputStream(intent.getData())){if(out==null)throw new Exception();out.write(pendingExport.getBytes(StandardCharsets.UTF_8));Toast.makeText(this,"Backup exported",Toast.LENGTH_SHORT).show();}catch(Exception e){Toast.makeText(this,"Export failed",Toast.LENGTH_LONG).show();}}
            pendingExport=null;
        }
    }
    @Override public void onBackPressed(){web.evaluateJavascript("window.findBack && window.findBack()",r->{if(!"true".equals(r))finish();});}
}
