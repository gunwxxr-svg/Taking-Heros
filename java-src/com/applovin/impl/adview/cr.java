package com.applovin.impl.adview;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class cr extends WebViewClient {
    private final AppLovinSdk a;
    private final AppLovinLogger b;
    private WeakReference<cs> c;

    public cr(AppLovinSdk appLovinSdk) {
        this.a = appLovinSdk;
        this.b = appLovinSdk.getLogger();
    }

    void a(WebView webView, String str) {
        this.b.i("WebViewButtonClient", "Processing click on ad URL \"" + str + "\"");
        if (str == null || !(webView instanceof cq)) {
            return;
        }
        cq cqVar = (cq) webView;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        cs csVar = this.c.get();
        if (AppLovinSdk.URI_SCHEME.equalsIgnoreCase(scheme) && AppLovinSdk.URI_HOST.equalsIgnoreCase(host) && csVar != null) {
            if ("/track_click".equals(path)) {
                csVar.a(cqVar);
                return;
            }
            if ("/close_ad".equals(path)) {
                csVar.b(cqVar);
            } else if ("/skip_ad".equals(path)) {
                csVar.c(cqVar);
            } else {
                this.b.w("WebViewButtonClient", "Unknown URL: " + str);
                this.b.w("WebViewButtonClient", "Path: " + path);
            }
        }
    }

    public void a(WeakReference<cs> weakReference) {
        this.c = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.g, view, url);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.g, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        a(webView, str);
        return true;
    }
}
