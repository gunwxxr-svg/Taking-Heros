package com.unity3d.ads.webview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.misc.ViewUtilities;
import com.unity3d.ads.webview.bridge.WebViewBridgeInterface;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class WebView extends android.webkit.WebView {
    private static Method _evaluateJavascript;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebView;-><clinit>()V");
            safedk_WebView_clinit_ee1276f119731bffdcc032005fdb9a64();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebView(Context context) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ Method access$000() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;->access$000()Ljava/lang/reflect/Method;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Method) DexBridge.generateEmptyObject("Ljava/lang/reflect/Method;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebView;->access$000()Ljava/lang/reflect/Method;");
        Method method = _evaluateJavascript;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebView;->access$000()Ljava/lang/reflect/Method;");
        return method;
    }

    private void safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("UnityAdsNetwork|SafeDK: Partial-Network> Lcom/unity3d/ads/webview/WebView;->safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.unity3d.ads")) {
            NetworkBridge.logWebviewLoadURLRequest(this, p1);
            super.loadUrl(p1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void invokeJavascript(String data) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;->invokeJavascript(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebView;->invokeJavascript(Ljava/lang/String;)V");
            safedk_WebView_invokeJavascript_069f9009b53a0305ae8c164dbec2f85b(data);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebView;->invokeJavascript(Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebView;->loadUrl(Ljava/lang/String;)V");
            safedk_WebView_loadUrl_d1b17c94a08a2f9e8c8df53374e4beb7(url);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_WebView_clinit_ee1276f119731bffdcc032005fdb9a64() {
        _evaluateJavascript = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WebView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/webview/WebView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        WebSettings settings = getSettings();
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                _evaluateJavascript = android.webkit.WebView.class.getMethod("evaluateJavascript", String.class, ValueCallback.class);
            } catch (NoSuchMethodException e) {
                DeviceLog.exception("Method evaluateJavascript not found", e);
                _evaluateJavascript = null;
            }
        }
        settings.setAppCacheEnabled(false);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setBuiltInZoomControls(false);
        settings.setCacheMode(2);
        settings.setDatabaseEnabled(false);
        if (Build.VERSION.SDK_INT >= 11) {
            settings.setDisplayZoomControls(false);
        }
        settings.setDomStorageEnabled(false);
        if (Build.VERSION.SDK_INT >= 11) {
            settings.setEnableSmoothTransition(false);
        }
        settings.setGeolocationEnabled(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setJavaScriptEnabled(true);
        settings.setLightTouchEnabled(false);
        settings.setLoadWithOverviewMode(false);
        settings.setLoadsImagesAutomatically(true);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(1);
        }
        settings.setNeedInitialFocus(true);
        settings.setPluginState(WebSettings.PluginState.OFF);
        settings.setRenderPriority(WebSettings.RenderPriority.NORMAL);
        settings.setSaveFormData(false);
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(false);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setInitialScale(0);
        setBackgroundColor(0);
        ViewUtilities.setBackground(this, new ColorDrawable(0));
        setBackgroundResource(0);
        addJavascriptInterface(new WebViewBridgeInterface(), "webviewbridge");
    }

    public void safedk_WebView_invokeJavascript_069f9009b53a0305ae8c164dbec2f85b(String p0) {
        Utilities.runOnUiThread(new JavaScriptInvocation(p0, this));
    }

    public void safedk_WebView_loadUrl_d1b17c94a08a2f9e8c8df53374e4beb7(String p0) {
        DeviceLog.debug("Loading url: " + p0);
        safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(p0);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class JavaScriptInvocation implements Runnable {
        private String _jsString;
        private android.webkit.WebView _webView;

        public JavaScriptInvocation(String jsString, android.webkit.WebView webView) {
            this._jsString = null;
            this._webView = null;
            this._jsString = jsString;
            this._webView = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this._jsString != null) {
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        WebView.access$000().invoke(this._webView, this._jsString, null);
                    } else {
                        WebView.this.loadUrl(this._jsString);
                    }
                    return;
                } catch (Exception e) {
                    DeviceLog.exception("Error while processing JavaScriptString", e);
                    return;
                }
            }
            DeviceLog.error("Could not process JavaScript, the string is NULL");
        }
    }
}
