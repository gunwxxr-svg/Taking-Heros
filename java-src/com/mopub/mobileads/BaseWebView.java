package com.mopub.mobileads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.ads.AudienceNetworkActivity;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.Views;
import com.mopub.mobileads.util.WebViews;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class BaseWebView extends WebView {
    private static boolean sDeadlockCleared;
    protected boolean mIsDestroyed;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;-><clinit>()V");
            safedk_BaseWebView_clinit_d0a43d092bb7026a2e338d61eccae72e();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseWebView(Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;-><init>(Landroid/content/Context;)V");
    }

    private void clearWebViewDeadlock(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->clearWebViewDeadlock(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->clearWebViewDeadlock(Landroid/content/Context;)V");
            safedk_BaseWebView_clearWebViewDeadlock_d83201ffdedfd999db9ac3ba241d2281(context);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->clearWebViewDeadlock(Landroid/content/Context;)V");
        }
    }

    private void restrictDeviceContentAccess() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->restrictDeviceContentAccess()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->restrictDeviceContentAccess()V");
            safedk_BaseWebView_restrictDeviceContentAccess_3bad46a1463f8b25adefdf00bfa9de2b();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->restrictDeviceContentAccess()V");
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->destroy()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->destroy()V");
        safedk_BaseWebView_destroy_039a93520ad887830bce4f1531b9c904();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->destroy()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void enableJavascriptCaching() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->enableJavascriptCaching()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->enableJavascriptCaching()V");
            safedk_BaseWebView_enableJavascriptCaching_b6539aa18aa7df41bd2571c921eec65a();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->enableJavascriptCaching()V");
        }
    }

    protected void enablePlugins(boolean enabled) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->enablePlugins(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->enablePlugins(Z)V");
            safedk_BaseWebView_enablePlugins_7675d0115040c4ec61ae0460506813be(enabled);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->enablePlugins(Z)V");
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @VisibleForTesting
    @Deprecated
    void setIsDestroyed(boolean isDestroyed) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;->setIsDestroyed(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseWebView;->setIsDestroyed(Z)V");
            safedk_BaseWebView_setIsDestroyed_f0630457ce732d828133610e3a8f3350(isDestroyed);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseWebView;->setIsDestroyed(Z)V");
        }
    }

    static void safedk_BaseWebView_clinit_d0a43d092bb7026a2e338d61eccae72e() {
        sDeadlockCleared = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseWebView(Context p1, StartTimeStats p2) {
        super(p1.getApplicationContext());
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseWebView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/BaseWebView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1.getApplicationContext());
        enablePlugins(false);
        restrictDeviceContentAccess();
        WebViews.setDisableJSChromeClient(this);
        if (!sDeadlockCleared) {
            clearWebViewDeadlock(getContext());
            sDeadlockCleared = true;
        }
    }

    public void safedk_BaseWebView_destroy_039a93520ad887830bce4f1531b9c904() {
        this.mIsDestroyed = true;
        Views.removeFromParent(this);
        removeAllViews();
        super.destroy();
    }

    protected void safedk_BaseWebView_enablePlugins_7675d0115040c4ec61ae0460506813be(boolean p0) {
        if (Build.VERSION.SDK_INT < 18) {
            if (p0) {
                getSettings().setPluginState(WebSettings.PluginState.ON);
            } else {
                getSettings().setPluginState(WebSettings.PluginState.OFF);
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void safedk_BaseWebView_enableJavascriptCaching_b6539aa18aa7df41bd2571c921eec65a() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAppCacheEnabled(true);
        getSettings().setAppCachePath(getContext().getCacheDir().getAbsolutePath());
    }

    private void safedk_BaseWebView_restrictDeviceContentAccess_3bad46a1463f8b25adefdf00bfa9de2b() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    private void safedk_BaseWebView_clearWebViewDeadlock_d83201ffdedfd999db9ac3ba241d2281(Context p0) {
        if (Build.VERSION.SDK_INT == 19) {
            WebView webView = new WebView(p0.getApplicationContext());
            webView.setBackgroundColor(0);
            MoPubNetworkBridge.webviewLoadDataWithBaseURL(webView, null, "", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
            WindowManager.LayoutParams params = new WindowManager.LayoutParams();
            params.width = 1;
            params.height = 1;
            params.type = 2005;
            params.flags = 16777240;
            params.format = -2;
            params.gravity = 8388659;
            WindowManager windowManager = (WindowManager) p0.getSystemService("window");
            windowManager.addView(webView, params);
        }
    }

    @VisibleForTesting
    @Deprecated
    void safedk_BaseWebView_setIsDestroyed_f0630457ce732d828133610e3a8f3350(boolean p0) {
        this.mIsDestroyed = p0;
    }
}
