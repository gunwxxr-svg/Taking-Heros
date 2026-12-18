package com.integralads.avid.library.adcolony.session.internal.trackingwebview;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AvidWebViewClient extends WebViewClient {
    private AvidWebViewClientListener a;

    public interface AvidWebViewClientListener {
        void webViewDidLoadData();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.integralads", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        IntegralAdScienceNetworkBridge.webViewOnPageFinished(view, url);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_AvidWebViewClient_onPageFinished_883446cca64a05f5e0dfb7d13b40d37f(view, url);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.integralads", url, super.shouldInterceptRequest(view, url));
    }

    public AvidWebViewClientListener getListener() {
        return this.a;
    }

    public void setListener(AvidWebViewClientListener listener) {
        this.a = listener;
    }

    public void safedk_AvidWebViewClient_onPageFinished_883446cca64a05f5e0dfb7d13b40d37f(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        if (this.a != null) {
            this.a.webViewDidLoadData();
        }
    }
}
