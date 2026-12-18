package com.soomla.traceback.integrations.unityads;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.unity3d.ads.configuration.Configuration;
import com.unity3d.ads.request.WebRequestEvent;
import com.unity3d.ads.webview.WebView;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import com.unity3d.ads.webview.bridge.Invocation;
import com.unity3d.ads.webview.bridge.NativeCallback;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class d extends WebViewApp {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f2500;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2501;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2502;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private WebViewApp f2503;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private WeakReference<f> f2504;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/d;-><clinit>()V");
            safedk_d_clinit_734f7c080bf7a22ed76822f834059704();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/d;-><clinit>()V");
        }
    }

    public static void safedk_WebViewApp_addCallback_f876326151f1e8e34969a9d0044c1431(WebViewApp p0, NativeCallback p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->addCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->addCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
            p0.addCallback(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->addCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
        }
    }

    public static NativeCallback safedk_WebViewApp_getCallback_ed7986e4ed1d90cb904c86d71a24c91d(WebViewApp p0, String p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->getCallback(Ljava/lang/String;)Lcom/unity3d/ads/webview/bridge/NativeCallback;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->getCallback(Ljava/lang/String;)Lcom/unity3d/ads/webview/bridge/NativeCallback;");
        NativeCallback callback = p0.getCallback(p1);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->getCallback(Ljava/lang/String;)Lcom/unity3d/ads/webview/bridge/NativeCallback;");
        return callback;
    }

    public static Configuration safedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f(WebViewApp p0) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->getConfiguration()Lcom/unity3d/ads/configuration/Configuration;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->getConfiguration()Lcom/unity3d/ads/configuration/Configuration;");
        Configuration configuration = p0.getConfiguration();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->getConfiguration()Lcom/unity3d/ads/configuration/Configuration;");
        return configuration;
    }

    public static WebView safedk_WebViewApp_getWebView_c70b400f9c97cb67a717f2556d63a2f6(WebViewApp p0) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->getWebView()Lcom/unity3d/ads/webview/WebView;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (WebView) DexBridge.generateEmptyObject("Lcom/unity3d/ads/webview/WebView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->getWebView()Lcom/unity3d/ads/webview/WebView;");
        WebView webView = p0.getWebView();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->getWebView()Lcom/unity3d/ads/webview/WebView;");
        return webView;
    }

    public static boolean safedk_WebViewApp_invokeCallback_23905584d3c4df22a15fdeb3ab10a1a3(WebViewApp p0, Invocation p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->invokeCallback(Lcom/unity3d/ads/webview/bridge/Invocation;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->invokeCallback(Lcom/unity3d/ads/webview/bridge/Invocation;)Z");
        boolean zInvokeCallback = p0.invokeCallback(p1);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->invokeCallback(Lcom/unity3d/ads/webview/bridge/Invocation;)Z");
        return zInvokeCallback;
    }

    public static boolean safedk_WebViewApp_invokeMethod_fa3dc81b6e5ae17637fde9c150f5a605(WebViewApp p0, String p1, String p2, Method p3, Object[] p4) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->invokeMethod(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->invokeMethod(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Z");
        boolean zInvokeMethod = p0.invokeMethod(p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->invokeMethod(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Z");
        return zInvokeMethod;
    }

    public static boolean safedk_WebViewApp_isWebAppInitialized_16297dd8d063c2448ec3b0e01f5ecee9(WebViewApp p0) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->isWebAppInitialized()Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->isWebAppInitialized()Z");
        boolean zIsWebAppInitialized = p0.isWebAppInitialized();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->isWebAppInitialized()Z");
        return zIsWebAppInitialized;
    }

    public static boolean safedk_WebViewApp_isWebAppLoaded_5d6d00d4d8567a42f54c6f805823b35f(WebViewApp p0) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->isWebAppLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->isWebAppLoaded()Z");
        boolean zIsWebAppLoaded = p0.isWebAppLoaded();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->isWebAppLoaded()Z");
        return zIsWebAppLoaded;
    }

    public static void safedk_WebViewApp_removeCallback_32e60f8eaeb93ca27544888717f888de(WebViewApp p0, NativeCallback p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->removeCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->removeCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
            p0.removeCallback(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->removeCallback(Lcom/unity3d/ads/webview/bridge/NativeCallback;)V");
        }
    }

    public static boolean safedk_WebViewApp_sendEvent_9c6856903c8d985fb172605e85c86b62(WebViewApp p0, Enum p1, Enum p2, Object[] p3) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->sendEvent(Ljava/lang/Enum;Ljava/lang/Enum;[Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->sendEvent(Ljava/lang/Enum;Ljava/lang/Enum;[Ljava/lang/Object;)Z");
        boolean zSendEvent = p0.sendEvent(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->sendEvent(Ljava/lang/Enum;Ljava/lang/Enum;[Ljava/lang/Object;)Z");
        return zSendEvent;
    }

    public static void safedk_WebViewApp_setConfiguration_9d962167853f0e7741430a62a4daa848(WebViewApp p0, Configuration p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->setConfiguration(Lcom/unity3d/ads/configuration/Configuration;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->setConfiguration(Lcom/unity3d/ads/configuration/Configuration;)V");
            p0.setConfiguration(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->setConfiguration(Lcom/unity3d/ads/configuration/Configuration;)V");
        }
    }

    public static void safedk_WebViewApp_setWebAppInitialized_98ebc66af65342441cbe08a474274b8f(WebViewApp p0, boolean p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->setWebAppInitialized(Z)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->setWebAppInitialized(Z)V");
            p0.setWebAppInitialized(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->setWebAppInitialized(Z)V");
        }
    }

    public static void safedk_WebViewApp_setWebAppLoaded_13ea8645afeb947f87c6eea9872c6a21(WebViewApp p0, boolean p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->setWebAppLoaded(Z)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->setWebAppLoaded(Z)V");
            p0.setWebAppLoaded(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->setWebAppLoaded(Z)V");
        }
    }

    public static void safedk_WebViewApp_setWebView_fbe02d7cb0eb275c8788f11102e89a30(WebViewApp p0, WebView p1) {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/webview/WebViewApp;->setWebView(Lcom/unity3d/ads/webview/WebView;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewApp;->setWebView(Lcom/unity3d/ads/webview/WebView;)V");
            p0.setWebView(p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewApp;->setWebView(Lcom/unity3d/ads/webview/WebView;)V");
        }
    }

    static void safedk_d_clinit_734f7c080bf7a22ed76822f834059704() {
        f2502 = 0;
        f2501 = 1;
        f2500 = -4302311734959319351L;
    }

    public static WebRequestEvent safedk_getSField_WebRequestEvent_COMPLETE_bf662f134c1c5a430c2a200497e4136a() {
        Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/request/WebRequestEvent;->COMPLETE:Lcom/unity3d/ads/request/WebRequestEvent;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (WebRequestEvent) DexBridge.generateEmptyObject("Lcom/unity3d/ads/request/WebRequestEvent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/WebRequestEvent;->COMPLETE:Lcom/unity3d/ads/request/WebRequestEvent;");
        WebRequestEvent webRequestEvent = WebRequestEvent.COMPLETE;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/WebRequestEvent;->COMPLETE:Lcom/unity3d/ads/request/WebRequestEvent;");
        return webRequestEvent;
    }

    public static WebViewEventCategory safedk_getSField_WebViewEventCategory_REQUEST_4f06f24d1fd14f9df60f2e8fb6d2ffba() {
        Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/webview/WebViewEventCategory;->REQUEST:Lcom/unity3d/ads/webview/WebViewEventCategory;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (WebViewEventCategory) DexBridge.generateEmptyObject("Lcom/unity3d/ads/webview/WebViewEventCategory;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewEventCategory;->REQUEST:Lcom/unity3d/ads/webview/WebViewEventCategory;");
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.REQUEST;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewEventCategory;->REQUEST:Lcom/unity3d/ads/webview/WebViewEventCategory;");
        return webViewEventCategory;
    }

    @Override // com.unity3d.ads.webview.WebViewApp, android.webkit.WebViewClient
    public void onLoadResource(android.webkit.WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.soomla", view, url);
    }

    @Override // com.unity3d.ads.webview.WebViewApp, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(android.webkit.WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.soomla", url, super.shouldInterceptRequest(view, url));
    }

    d(f fVar, WebViewApp webViewApp) {
        this.f2504 = new WeakReference<>(fVar);
        this.f2503 = webViewApp;
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void setWebAppLoaded(boolean z) {
        int i = f2501 + 11;
        f2502 = i % 128;
        if (i % 2 != 0) {
        }
        safedk_WebViewApp_setWebAppLoaded_13ea8645afeb947f87c6eea9872c6a21(this.f2503, z);
        int i2 = f2502 + 3;
        f2501 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final boolean isWebAppLoaded() {
        int i = f2502 + 55;
        f2501 = i % 128;
        switch (i % 2 == 0 ? 'W' : '*') {
            case 'W':
                int i2 = 80 / 0;
                break;
        }
        return safedk_WebViewApp_isWebAppLoaded_5d6d00d4d8567a42f54c6f805823b35f(this.f2503);
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void setWebAppInitialized(boolean z) {
        int i = f2502 + 67;
        f2501 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                safedk_WebViewApp_setWebAppInitialized_98ebc66af65342441cbe08a474274b8f(this.f2503, z);
                int i2 = 56 / 0;
                break;
            default:
                safedk_WebViewApp_setWebAppInitialized_98ebc66af65342441cbe08a474274b8f(this.f2503, z);
                break;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final boolean isWebAppInitialized() {
        int i = f2502 + 11;
        f2501 = i % 128;
        switch (i % 2 == 0 ? 'Y' : ':') {
            case ':':
                return safedk_WebViewApp_isWebAppInitialized_16297dd8d063c2448ec3b0e01f5ecee9(this.f2503);
            default:
                boolean zSafedk_WebViewApp_isWebAppInitialized_16297dd8d063c2448ec3b0e01f5ecee9 = safedk_WebViewApp_isWebAppInitialized_16297dd8d063c2448ec3b0e01f5ecee9(this.f2503);
                Object[] objArr = null;
                int length = objArr.length;
                return zSafedk_WebViewApp_isWebAppInitialized_16297dd8d063c2448ec3b0e01f5ecee9;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final WebView getWebView() {
        int i = f2501 + 113;
        f2502 = i % 128;
        if (i % 2 != 0) {
        }
        WebView webViewSafedk_WebViewApp_getWebView_c70b400f9c97cb67a717f2556d63a2f6 = safedk_WebViewApp_getWebView_c70b400f9c97cb67a717f2556d63a2f6(this.f2503);
        int i2 = f2502 + 115;
        f2501 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 11 : (char) 22) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 22:
                return webViewSafedk_WebViewApp_getWebView_c70b400f9c97cb67a717f2556d63a2f6;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void setWebView(WebView webView) {
        int i = f2501 + 21;
        f2502 = i % 128;
        switch (i % 2 != 0 ? '\\' : '\t') {
            case '\t':
                safedk_WebViewApp_setWebView_fbe02d7cb0eb275c8788f11102e89a30(this.f2503, webView);
                break;
            default:
                safedk_WebViewApp_setWebView_fbe02d7cb0eb275c8788f11102e89a30(this.f2503, webView);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final Configuration getConfiguration() {
        Configuration configurationSafedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f;
        int i = f2502 + 75;
        f2501 = i % 128;
        switch (i % 2 == 0 ? 'E' : (char) 31) {
            case 31:
                configurationSafedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f = safedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f(this.f2503);
                break;
            default:
                configurationSafedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f = safedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f(this.f2503);
                int i2 = 53 / 0;
                break;
        }
        int i3 = f2501 + 11;
        f2502 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
            default:
                return configurationSafedk_WebViewApp_getConfiguration_5a8449f05ecbf252e1818f9aba7ca96f;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void setConfiguration(Configuration configuration) {
        int i = f2502 + 21;
        f2501 = i % 128;
        switch (i % 2 == 0 ? 'P' : ')') {
            case ')':
                safedk_WebViewApp_setConfiguration_9d962167853f0e7741430a62a4daa848(this.f2503, configuration);
                break;
            default:
                safedk_WebViewApp_setConfiguration_9d962167853f0e7741430a62a4daa848(this.f2503, configuration);
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f2502 + 71;
        f2501 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final boolean sendEvent(Enum r5, Enum r6, Object... objArr) {
        final f fVar = this.f2504.get();
        switch (fVar != null ? '.' : ']') {
            case '.':
                int i = f2501 + 99;
                f2502 = i % 128;
                if (i % 2 != 0) {
                }
                if (r5 == safedk_getSField_WebViewEventCategory_REQUEST_4f06f24d1fd14f9df60f2e8fb6d2ffba()) {
                    switch (r6 == safedk_getSField_WebRequestEvent_COMPLETE_bf662f134c1c5a430c2a200497e4136a() ? '+' : (char) 19) {
                        case 19:
                            break;
                        default:
                            if (objArr != null) {
                                int i2 = f2502 + 107;
                                f2501 = i2 % 128;
                                if (i2 % 2 != 0 ? objArr.length > 2 : objArr.length > 2) {
                                    Object obj = objArr[2];
                                    if (obj instanceof String) {
                                        try {
                                            final JSONObject jSONObject = new JSONObject((String) obj);
                                            fVar.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.unityads.f.10

                                                /* JADX INFO: renamed from: ʻ */
                                                private static int f2524;

                                                /* JADX INFO: renamed from: ˊ */
                                                private static char[] f2525;

                                                /* JADX INFO: renamed from: ˋ */
                                                private static int f2526;

                                                /* JADX INFO: renamed from: ˎ */
                                                private static long f2527;

                                                /* JADX INFO: renamed from: ॱ */
                                                private /* synthetic */ JSONObject f2529;

                                                static {
                                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/f$10;-><clinit>()V");
                                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/f$10;-><clinit>()V");
                                                        safedk_f$10_clinit_1bcddeea33a27fae02a047dc7c126824();
                                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/f$10;-><clinit>()V");
                                                    }
                                                }

                                                static void safedk_f$10_clinit_1bcddeea33a27fae02a047dc7c126824() {
                                                    f2526 = 0;
                                                    f2524 = 1;
                                                    f2527 = -7738525599713444188L;
                                                    f2525 = new char[]{1418, 15154, 30931, 48757, 65295, 15523, 29255, 46056, 61614, 13901, 16036, '\r', 18226, 31131, 14967, 64720, 48564, 32308, 12512, 61766, 45571, 'c', 16069, 32037, 48028, 64241, 14685, 30655, 46610, 18513, 30436, 13576, 62351, 45780, 29035, 16282, 65065, 48473, 31632, 'm', 16065, 32044, 48005, 64241, 'b', 16081, 32038, 48008, 64252, 14673, 30609, 46616, 'a', 16064, 32062, 48040, 64255, 14681, 30649, 46613, 62798, 13115, 3475, 20094, 35008, 51629, 2562, 17652, 10090, 6610, 23102, 40088, 56805, 7756, 20673, 37137, 53867, 5276, 21810, 38480, 51435, 2316, 19362, 36046, 52524, 4019, 16600, 33121, 50064, 1036, 17733, 34806, 31548, 17839, 1603, 49402, 33179, 17005, 3270, 52576, 36397, 18633, 2424, 51739, 38062, 21773, 6129, 53385, 37208, 21502, 7316, 56632, 40908, 22627, 6421, 56298, 42106, 25884, 10172, 57413, 41704, 25476, 11302, 61131, 45017, 26676, 10975, 60275, 46086, 30445, 14151, 61943, 45750, 29520, 15793, 65183, 48954, 31170, 14959, 64351, 50585};
                                                }

                                                AnonymousClass10() {
                                                    jSONObject = jSONObject;
                                                }

                                                @Override // com.soomla.traceback.i.w
                                                public final void safeRun() {
                                                    Advertising.AdType adType;
                                                    int i3 = f2524 + 105;
                                                    f2526 = i3 % 128;
                                                    if (i3 % 2 != 0) {
                                                    }
                                                    String strIntern = m1928((char) 1530, 0, 10).intern();
                                                    try {
                                                        if (jSONObject.has(strIntern)) {
                                                            int i4 = f2524 + 107;
                                                            f2526 = i4 % 128;
                                                            if (i4 % 2 != 0) {
                                                            }
                                                            if (jSONObject.get(strIntern) instanceof JSONArray) {
                                                                int i5 = f2524 + 75;
                                                                f2526 = i5 % 128;
                                                                JSONArray jSONArray = i5 % 2 != 0 ? jSONObject.getJSONArray(strIntern) : jSONObject.getJSONArray(strIntern);
                                                                for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                                                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                                                                    Map mapM1916 = f.m1916(f.this);
                                                                    String string = jSONObject2.getString(m1928((char) 16077, 10, 2).intern());
                                                                    if (jSONObject2.optBoolean(m1928((char) 18259, 12, 9).intern())) {
                                                                        int i7 = f2526 + 97;
                                                                        f2524 = i7 % 128;
                                                                        if (i7 % 2 == 0) {
                                                                        }
                                                                        adType = Advertising.AdType.VIDEO;
                                                                    } else {
                                                                        adType = Advertising.AdType.REWARDED_VIDEO;
                                                                    }
                                                                    mapM1916.put(string, adType);
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        switch (jSONObject.has(m1928((char) 0, 21, 8).intern()) ? (char) 1 : (char) 0) {
                                                            case 0:
                                                                if (jSONObject.has(m1928((char) 0, 39, 5).intern()) && jSONObject.has(strIntern)) {
                                                                    f.m1913(f.this, (String) null);
                                                                    JSONObject jSONObject3 = jSONObject.getJSONObject(strIntern);
                                                                    JSONObject jSONObject4 = jSONObject.getJSONObject(m1928((char) 0, 39, 5).intern());
                                                                    Iterator<String> itKeys = jSONObject3.keys();
                                                                    while (itKeys.hasNext()) {
                                                                        String next = itKeys.next();
                                                                        String string2 = jSONObject3.getString(next);
                                                                        if (TextUtils.isEmpty(string2)) {
                                                                            f.m1914(f.this).put(next, null);
                                                                        } else {
                                                                            JSONObject jSONObject5 = jSONObject4.getJSONObject(string2);
                                                                            JSONObject jSONObject6 = new JSONObject();
                                                                            if (!jSONObject5.has(m1928((char) 0, 44, 8).intern())) {
                                                                                if (jSONObject5.has(m1928((char) 0, 52, 9).intern())) {
                                                                                    int i8 = f2524 + 111;
                                                                                    f2526 = i8 % 128;
                                                                                    if (i8 % 2 != 0) {
                                                                                    }
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1928((char) 0, 52, 9).intern()));
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                                                                                } else if (jSONObject5.has(m1928((char) 13144, 61, 7).intern())) {
                                                                                    JSONObject jSONObject7 = new JSONObject(jSONObject5.getString(m1928((char) 13144, 61, 7).intern()));
                                                                                    switch (jSONObject7.has(m1928((char) 18480, 29, 10).intern()) ? 'Z' : ' ') {
                                                                                        case 'Z':
                                                                                            jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID, jSONObject7.getString(m1928((char) 18480, 29, 10).intern()));
                                                                                            jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                    }
                                                                                }
                                                                                break;
                                                                            } else {
                                                                                int i9 = f2526 + 97;
                                                                                f2524 = i9 % 128;
                                                                                if (i9 % 2 == 0) {
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1928((char) 0, 0, 74).intern()));
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                } else {
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID, jSONObject5.getString(m1928((char) 0, 44, 8).intern()));
                                                                                    jSONObject6.put(f.this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                                                                }
                                                                            }
                                                                            f.m1914(f.this).put(next, jSONObject6);
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                f.m1913(f.this, jSONObject.getJSONObject(m1928((char) 0, 21, 8).intern()).getString(m1928((char) 18480, 29, 10).intern()));
                                                                break;
                                                        }
                                                    } catch (Exception e) {
                                                        f.this.getAgent().sendErrorForIntegration(m1928((char) 10041, 68, 24).intern(), new StringBuilder().append(m1928((char) 31609, 92, 49).intern()).append(e.getLocalizedMessage()).toString(), f.this.getConnector().getConnectorDisplayName(), e);
                                                    }
                                                }

                                                /* JADX WARN: Switch 'out' block B:3:0x0004 for B:5:0x0008 already processed. Defaulting to fallback option. */
                                                /* JADX INFO: renamed from: ॱ */
                                                private static String m1928(char c, int i3, int i4) {
                                                    char[] cArr = new char[i4];
                                                    int i5 = 0;
                                                    while (true) {
                                                        switch (i5 < i4 ? ' ' : (char) 19) {
                                                            case 19:
                                                                break;
                                                            default:
                                                                int i6 = f2524 + 85;
                                                                f2526 = i6 % 128;
                                                                if (i6 % 2 != 0) {
                                                                }
                                                                cArr[i5] = (char) ((((long) f2525[i3 + i5]) ^ (((long) i5) * f2527)) ^ ((long) c));
                                                                i5++;
                                                                break;
                                                        }
                                                        String str = new String(cArr);
                                                        int i7 = f2526 + 81;
                                                        f2524 = i7 % 128;
                                                        if (i7 % 2 == 0) {
                                                        }
                                                        return str;
                                                    }
                                                }
                                            });
                                        } catch (JSONException e) {
                                            LogUtils.LogDebug(m1910("엯鍵\udd58\u074b䄸謮\uf512㽠秥ꏬ\uedc8ퟩᆟ宼薲쾭ࡎ牗뱷\ue604").intern(), new StringBuilder().append(m1910("줟龓쒅෦狚묠\ue053⥠Ṑ䒬趌\uf2f5㯓怽\ua95b鹨읕ට犄믡\ue0c8⤧ḍ䝴谁\uf2a4㮜惣꧃鹰읋").intern()).append(e.getLocalizedMessage()).toString());
                                        }
                                    }
                                }
                            }
                            break;
                    }
                }
                break;
        }
        boolean zSafedk_WebViewApp_sendEvent_9c6856903c8d985fb172605e85c86b62 = safedk_WebViewApp_sendEvent_9c6856903c8d985fb172605e85c86b62(this.f2503, r5, r6, objArr);
        int i3 = f2502 + 75;
        f2501 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return zSafedk_WebViewApp_sendEvent_9c6856903c8d985fb172605e85c86b62;
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final boolean invokeMethod(String str, String str2, Method method, Object... objArr) {
        int i = f2501 + 69;
        f2502 = i % 128;
        if (i % 2 != 0) {
        }
        boolean zSafedk_WebViewApp_invokeMethod_fa3dc81b6e5ae17637fde9c150f5a605 = safedk_WebViewApp_invokeMethod_fa3dc81b6e5ae17637fde9c150f5a605(this.f2503, str, str2, method, objArr);
        int i2 = f2501 + 73;
        f2502 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 18 : (char) 25) {
            default:
                Object[] objArr2 = null;
                int length = objArr2.length;
            case 25:
                return zSafedk_WebViewApp_invokeMethod_fa3dc81b6e5ae17637fde9c150f5a605;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final boolean invokeCallback(Invocation invocation) {
        int i = f2502 + 45;
        f2501 = i % 128;
        if (i % 2 == 0) {
        }
        boolean zSafedk_WebViewApp_invokeCallback_23905584d3c4df22a15fdeb3ab10a1a3 = safedk_WebViewApp_invokeCallback_23905584d3c4df22a15fdeb3ab10a1a3(this.f2503, invocation);
        int i2 = f2501 + 21;
        f2502 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return zSafedk_WebViewApp_invokeCallback_23905584d3c4df22a15fdeb3ab10a1a3;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void addCallback(NativeCallback nativeCallback) {
        int i = f2502 + 77;
        f2501 = i % 128;
        if (i % 2 == 0) {
        }
        safedk_WebViewApp_addCallback_f876326151f1e8e34969a9d0044c1431(this.f2503, nativeCallback);
        int i2 = f2502 + 83;
        f2501 = i2 % 128;
        switch (i2 % 2 == 0 ? '^' : 'J') {
            case 'J':
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final void removeCallback(NativeCallback nativeCallback) {
        int i = f2502 + 35;
        f2501 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                safedk_WebViewApp_removeCallback_32e60f8eaeb93ca27544888717f888de(this.f2503, nativeCallback);
                int i2 = 85 / 0;
                break;
            default:
                safedk_WebViewApp_removeCallback_32e60f8eaeb93ca27544888717f888de(this.f2503, nativeCallback);
                break;
        }
    }

    @Override // com.unity3d.ads.webview.WebViewApp
    public final NativeCallback getCallback(String str) {
        int i = f2501 + 95;
        f2502 = i % 128;
        if (i % 2 != 0) {
        }
        NativeCallback nativeCallbackSafedk_WebViewApp_getCallback_ed7986e4ed1d90cb904c86d71a24c91d = safedk_WebViewApp_getCallback_ed7986e4ed1d90cb904c86d71a24c91d(this.f2503, str);
        int i2 = f2502 + 3;
        f2501 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return nativeCallbackSafedk_WebViewApp_getCallback_ed7986e4ed1d90cb904c86d71a24c91d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0010. Please report as an issue. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static java.lang.String m1910(java.lang.String r10) {
        /*
            r1 = 1
            r2 = 0
            int r0 = com.soomla.traceback.integrations.unityads.d.f2502
            int r0 = r0 + 43
            int r3 = r0 % 128
            com.soomla.traceback.integrations.unityads.d.f2501 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L69
            r0 = 41
        L10:
            switch(r0) {
                case 41: goto L5c;
                default: goto L13;
            }
        L13:
            if (r10 == 0) goto L67
            r0 = r1
        L16:
            switch(r0) {
                case 1: goto L50;
                default: goto L19;
            }
        L19:
            r0 = r10
        L1a:
            char[] r0 = (char[]) r0
            char r2 = r0[r2]
            int r3 = r0.length
            int r3 = r3 + (-1)
            char[] r3 = new char[r3]
        L23:
            int r4 = r0.length
            if (r1 >= r4) goto L56
            int r4 = com.soomla.traceback.integrations.unityads.d.f2502
            int r4 = r4 + 115
            int r5 = r4 % 128
            com.soomla.traceback.integrations.unityads.d.f2501 = r5
            int r4 = r4 % 2
            if (r4 != 0) goto L32
        L32:
            int r4 = r1 + (-1)
            char r5 = r0[r1]
            int r6 = r1 * r2
            r5 = r5 ^ r6
            long r6 = (long) r5
            long r8 = com.soomla.traceback.integrations.unityads.d.f2500
            long r6 = r6 ^ r8
            int r5 = (int) r6
            char r5 = (char) r5
            r3[r4] = r5
            int r1 = r1 + 1
            int r4 = com.soomla.traceback.integrations.unityads.d.f2501
            int r4 = r4 + 99
            int r5 = r4 % 128
            com.soomla.traceback.integrations.unityads.d.f2502 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L23
            goto L23
        L50:
            char[] r10 = r10.toCharArray()
            r0 = r10
            goto L1a
        L56:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            return r0
        L5c:
            r0 = 0
            super.hashCode()
            if (r10 == 0) goto L6c
            r0 = r1
        L63:
            switch(r0) {
                case 1: goto L50;
                default: goto L66;
            }
        L66:
            goto L19
        L67:
            r0 = r2
            goto L16
        L69:
            r0 = 86
            goto L10
        L6c:
            r0 = r2
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.unityads.d.m1910(java.lang.String):java.lang.String");
    }
}
