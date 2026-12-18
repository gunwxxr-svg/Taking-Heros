package com.moat.analytics.mobile.tjy;

import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class ae extends WebViewClient {
    final /* synthetic */ ad a;

    ae(ad adVar) {
        this.a = adVar;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/ae;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ae;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_ae_onPageFinished_f5fbf338e64861128c8846988be2ebfa(webView, str);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ae;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    public void safedk_ae_onPageFinished_f5fbf338e64861128c8846988be2ebfa(WebView p0, String p1) {
        if (this.a.i) {
            return;
        }
        try {
            this.a.i = true;
            this.a.c = new bi((View) this.a.g.get(), this.a.h, true, this.a.a, this.a.b);
            this.a.c.c();
            this.a.a();
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
    }
}
