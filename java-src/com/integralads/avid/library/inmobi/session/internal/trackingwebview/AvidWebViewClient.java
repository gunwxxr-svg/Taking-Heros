package com.integralads.avid.library.inmobi.session.internal.trackingwebview;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AvidWebViewClient extends WebViewClient {
    private AvidWebViewClientListener listener;

    /* JADX INFO: loaded from: classes3.dex */
    public interface AvidWebViewClientListener {
        void webViewDidLoadData();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.integralads", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        IntegralAdScienceNetworkBridge.webViewOnPageFinished(webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_AvidWebViewClient_onPageFinished_c3e4bcdd3c74f2523fb41acc6a57216b(webView, str);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/internal/trackingwebview/AvidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.integralads", url, super.shouldInterceptRequest(view, url));
    }

    public AvidWebViewClientListener getListener() {
        return this.listener;
    }

    public void setListener(AvidWebViewClientListener avidWebViewClientListener) {
        this.listener = avidWebViewClientListener;
    }

    public void safedk_AvidWebViewClient_onPageFinished_c3e4bcdd3c74f2523fb41acc6a57216b(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        if (this.listener != null) {
            this.listener.webViewDidLoadData();
        }
    }
}
