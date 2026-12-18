package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class be extends WebView {
    private bd a;
    private boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public be(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;-><init>(Landroid/content/Context;)V");
    }

    private void a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->a()V");
            safedk_be_a_144f513c5a3836894efaf8a47737e337();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->a()V");
        }
    }

    private void safedk_webview_be_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(String p1, String p2, String p3, String p4, String p5) {
        Logger.d("ChartboostNetwork|SafeDK: Partial-Network> Lcom/chartboost/sdk/impl/be;->safedk_webview_be_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.a)) {
            CreativeInfoManager.a(p2, toString(), com.safedk.android.utils.b.a);
            super.loadDataWithBaseURL(p1, p2, p3, p4, p5);
        }
    }

    private void safedk_webview_be_webviewLoadData_172d49d32092f6f80826f3dca3960029(String p1, String p2, String p3) {
        Logger.d("ChartboostNetwork|SafeDK: Partial-Network> Lcom/chartboost/sdk/impl/be;->safedk_webview_be_webviewLoadData_172d49d32092f6f80826f3dca3960029(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.a)) {
            super.loadData(p1, p2, p3);
        }
    }

    private void safedk_webview_be_webviewLoadUrl_9734b466488e157cba9b069557de2b55(String p1, Map p2) {
        Logger.d("ChartboostNetwork|SafeDK: Partial-Network> Lcom/chartboost/sdk/impl/be;->safedk_webview_be_webviewLoadUrl_9734b466488e157cba9b069557de2b55(Ljava/lang/String;Ljava/util/Map;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.a)) {
            NetworkBridge.logWebviewLoadURLRequest(this, p1);
            super.loadUrl(p1, p2);
        }
    }

    private void safedk_webview_be_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("ChartboostNetwork|SafeDK: Partial-Network> Lcom/chartboost/sdk/impl/be;->safedk_webview_be_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.a)) {
            NetworkBridge.logWebviewLoadURLRequest(this, p1);
            super.loadUrl(p1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.a);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView
    public void loadData(String data, String mimeType, String encoding) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_be_loadData_24f4cfe9b2c593acd23c9019389a7c9f(data, mimeType, encoding);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_be_loadDataWithBaseURL_b6f704af92edbca64908a0a990a1ed45(baseUrl, data, mimeType, encoding, historyUrl);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;)V");
            safedk_be_loadUrl_faa0698af27a1d0f59924302b7b1a552(url);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url, Map<String, String> map) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V");
            safedk_be_loadUrl_ea4bf82679bc518980cd4e9df8e9dd45(url, map);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView
    @SuppressLint({"SetJavaScriptEnabled"})
    public void setWebChromeClient(WebChromeClient client) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.setWebChromeClient(client);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/be;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V");
        safedk_be_setWebChromeClient_f5b864ae0149d1909533acf6896f0bc7(client);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/be;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private be(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/be;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/be;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.b = false;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void safedk_be_setWebChromeClient_f5b864ae0149d1909533acf6896f0bc7(WebChromeClient p0) {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowContentAccess(true);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        if (p0 instanceof bd) {
            this.a = (bd) p0;
        }
        super.setWebChromeClient(p0);
    }

    public void safedk_be_loadData_24f4cfe9b2c593acd23c9019389a7c9f(String p0, String p1, String p2) {
        a();
        safedk_webview_be_webviewLoadData_172d49d32092f6f80826f3dca3960029(p0, p1, p2);
    }

    public void safedk_be_loadDataWithBaseURL_b6f704af92edbca64908a0a990a1ed45(String p0, String p1, String p2, String p3, String p4) {
        a();
        safedk_webview_be_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(p0, p1, p2, p3, p4);
    }

    public void safedk_be_loadUrl_faa0698af27a1d0f59924302b7b1a552(String p0) {
        a();
        safedk_webview_be_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(p0);
    }

    public void safedk_be_loadUrl_ea4bf82679bc518980cd4e9df8e9dd45(String p0, Map<String, String> additionalHttpHeaders) {
        a();
        safedk_webview_be_webviewLoadUrl_9734b466488e157cba9b069557de2b55(p0, additionalHttpHeaders);
    }

    private void safedk_be_a_144f513c5a3836894efaf8a47737e337() {
        if (!this.b) {
            this.b = true;
        }
    }
}
