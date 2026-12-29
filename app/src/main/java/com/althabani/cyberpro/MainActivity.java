package com.althabani.cyberpro;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.content.Context;
import android.os.Build;
import android.webkit.JavascriptInterface;

public class MainActivity extends Activity {
    private WebView web;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        web.addJavascriptInterface(new DeviceInfo(), "AndroidBridge");
        web.setWebViewClient(new WebViewClient());
        web.loadUrl("file:///android_asset/index.html");
    }
    public class DeviceInfo {
        @JavascriptInterface public String androidVersion() { return "Android " + Build.VERSION.RELEASE; }
        @JavascriptInterface public String deviceModel() { return Build.MANUFACTURER + " " + Build.MODEL; }
        @JavascriptInterface public String networkStatus() {
            try {
                ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
                NetworkCapabilities c = cm.getNetworkCapabilities(cm.getActiveNetwork());
                if (c == null) return "غير متصل";
                if (c.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) return "متصل عبر Wi-Fi";
                if (c.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) return "متصل عبر بيانات الهاتف";
                return "متصل بالإنترنت";
            } catch (Exception e) { return "تعذر تحديد الحالة"; }
        }
    }
    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
