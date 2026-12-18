package com.hyprmx.android.sdk.activity;

import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXWebViewClient extends WebViewClient {
    HyprMXWebViewClientListener a;

    /* JADX INFO: loaded from: classes2.dex */
    public interface HyprMXWebViewClientListener {
        void onPageStarted(WebView webView, String str, Bitmap bitmap);

        void onWebViewClientPageFinished(WebView webView, String str);

        void onWebViewClientReceivedError(WebView webView, int i, String str, String str2);

        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.hyprmx", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        HyprMXNetworkBridge.webViewOnPageFinished(view, url);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_HyprMXWebViewClient_onPageFinished_b7ccef9967a157c50640b86446519cd7(view, url);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.hyprmx", url, super.shouldInterceptRequest(view, url));
    }

    public void setHyprMXWebViewClientListener(HyprMXWebViewClientListener hyprMXWebViewClientListener) {
        this.a = hyprMXWebViewClientListener;
    }

    public void safedk_HyprMXWebViewClient_onPageFinished_b7ccef9967a157c50640b86446519cd7(WebView p0, String p1) {
        this.a.onWebViewClientPageFinished(p0, p1);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        this.a.onWebViewClientReceivedError(view, errorCode, "deprecated onReceivedError - " + description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        return this.a.shouldOverrideUrlLoading(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        this.a.onPageStarted(view, url, favicon);
    }
}
