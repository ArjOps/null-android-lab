package com.nullx.app.web;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class RewardsWebViewActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        WebView wv = new WebView(this);
        wv.getSettings().setJavaScriptEnabled(true);
        wv.addJavascriptInterface(new Bridge(), "NullBridge");
        wv.setWebViewClient(new WebViewClient());
        String url = getIntent().getStringExtra("url");
        wv.loadUrl(url != null ? url : "https://example.com");
        setContentView(wv);
    }
    public class Bridge {
        @JavascriptInterface public String getToken() { return "user_token_abc123"; }
    }
}
