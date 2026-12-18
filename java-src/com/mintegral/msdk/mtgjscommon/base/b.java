package com.mintegral.msdk.mtgjscommon.base;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mintegral.msdk.mtgjscommon.windvane.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: BaseWebViewClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends WebViewClient {
    private a a;
    private c b;

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        MintegralNetworkBridge.webViewOnPageFinished(webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_b_onPageFinished_373d592256b0b9c44b9f8a8d2d89d634(webView, str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", url, super.shouldInterceptRequest(view, url));
    }

    public final void a(a aVar) {
        this.a = aVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.a != null && this.a.a(str)) {
            return true;
        }
        if (this.b != null) {
            this.b.a();
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (this.b != null) {
            this.b.a(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        if (this.b != null) {
            this.b.b();
        }
    }

    public void safedk_b_onPageFinished_373d592256b0b9c44b9f8a8d2d89d634(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        if (this.b != null) {
            this.b.a(p0, p1);
        }
    }

    public final void a(c cVar) {
        this.b = cVar;
    }
}
