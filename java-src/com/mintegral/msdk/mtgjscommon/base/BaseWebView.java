package com.mintegral.msdk.mtgjscommon.base;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class BaseWebView extends WebView {
    protected Context a;
    public b mWebViewClient;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseWebView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseWebView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    protected void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->a()V");
            safedk_BaseWebView_a_52dde202c2a00f0d6b321816be8bc8e5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->a()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->reload()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.reload();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->reload()V");
        safedk_BaseWebView_reload_6b24257ba6f78efcccd92b22963fabcc();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->reload()V");
    }

    public void setFilter(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setFilter(Lcom/mintegral/msdk/mtgjscommon/base/a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setFilter(Lcom/mintegral/msdk/mtgjscommon/base/a;)V");
            safedk_BaseWebView_setFilter_ca1ff31979f7e56bdcb29c4d3d8a72e3(aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setFilter(Lcom/mintegral/msdk/mtgjscommon/base/a;)V");
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.setWebViewClient(webViewClient);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V");
        safedk_BaseWebView_setWebViewClient_cd7539b04278ec2cb6e9fd092d2e02dd(webViewClient);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseWebView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = p1;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseWebView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.a = p1;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseWebView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/base/BaseWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.a = p1;
        a();
    }

    public void safedk_BaseWebView_setFilter_ca1ff31979f7e56bdcb29c4d3d8a72e3(a p0) {
        if (this.mWebViewClient != null) {
            this.mWebViewClient.a(p0);
        }
    }

    protected void safedk_BaseWebView_a_52dde202c2a00f0d6b321816be8bc8e5() {
        if (this.mWebViewClient == null) {
            this.mWebViewClient = new b();
            setWebViewClient(this.mWebViewClient);
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(false);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            settings.setAllowUniversalAccessFromFileURLs(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                settings.setMixedContentMode(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 5) {
            settings.setDatabaseEnabled(true);
            String strFileGetPath = MintegralFilesBridge.fileGetPath(this.a.getDir("database", 0));
            settings.setDatabasePath(strFileGetPath);
            settings.setGeolocationEnabled(true);
            settings.setGeolocationDatabasePath(strFileGetPath);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(settings, false);
            } catch (Exception e2) {
            }
        }
    }

    public void safedk_BaseWebView_reload_6b24257ba6f78efcccd92b22963fabcc() {
        super.reload();
    }

    public void safedk_BaseWebView_setWebViewClient_cd7539b04278ec2cb6e9fd092d2e02dd(WebViewClient p0) {
        super.setWebViewClient(p0);
        if (p0 instanceof b) {
            this.mWebViewClient = (b) p0;
        }
    }
}
