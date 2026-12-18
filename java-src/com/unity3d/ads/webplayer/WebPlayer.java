package com.unity3d.ads.webplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.misc.ViewUtilities;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class WebPlayer extends WebView {
    private Map<String, String> _erroredSettings;
    private Method _evaluateJavascript;
    private JSONObject _eventSettings;

    /* JADX WARN: Illegal instructions before constructor call */
    public WebPlayer(Context context) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebPlayer(Context context, JSONObject webSettings, JSONObject webPlayerSettings) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, webSettings, webPlayerSettings, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
    }

    static /* synthetic */ Method access$300(WebPlayer x0) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->access$300(Lcom/unity3d/ads/webplayer/WebPlayer;)Ljava/lang/reflect/Method;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Method) DexBridge.generateEmptyObject("Ljava/lang/reflect/Method;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->access$300(Lcom/unity3d/ads/webplayer/WebPlayer;)Ljava/lang/reflect/Method;");
        Method method = x0._evaluateJavascript;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->access$300(Lcom/unity3d/ads/webplayer/WebPlayer;)Ljava/lang/reflect/Method;");
        return method;
    }

    static /* synthetic */ boolean access$400(WebPlayer x0, String x1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->access$400(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->access$400(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        boolean zShouldCallSuper = x0.shouldCallSuper(x1);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->access$400(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        return zShouldCallSuper;
    }

    static /* synthetic */ boolean access$500(WebPlayer x0, String x1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->access$500(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->access$500(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        boolean zShouldSendEvent = x0.shouldSendEvent(x1);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->access$500(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        return zShouldSendEvent;
    }

    static /* synthetic */ boolean access$600(WebPlayer x0, String x1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->access$600(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->access$600(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        boolean zHasReturnValue = x0.hasReturnValue(x1);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->access$600(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;)Z");
        return zHasReturnValue;
    }

    static /* synthetic */ Object access$700(WebPlayer x0, String x1, Class x2, Object x3) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->access$700(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->access$700(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        Object returnValue = x0.getReturnValue(x1, x2, x3);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->access$700(Lcom/unity3d/ads/webplayer/WebPlayer;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        return returnValue;
    }

    private void addErroredSetting(String key, String error) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->addErroredSetting(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->addErroredSetting(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_WebPlayer_addErroredSetting_aecf01adb3e65c14ca44e7aed69e1cf1(key, error);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->addErroredSetting(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T getReturnValue(String str, Class<T> cls, T t) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->getReturnValue(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (T) DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->getReturnValue(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        T t2 = (T) safedk_WebPlayer_getReturnValue_cb9c2ff14fbe3afa8ed53c0ef4f3b438(str, cls, t);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->getReturnValue(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;");
        return t2;
    }

    private Class<?>[] getTypes(JSONArray parameters) throws JSONException, ClassNotFoundException {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->getTypes(Lorg/json/JSONArray;)[Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Class[]) DexBridge.generateEmptyObject("[Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->getTypes(Lorg/json/JSONArray;)[Ljava/lang/Class;");
        Class<?>[] clsArrSafedk_WebPlayer_getTypes_a621b15c646098c780f57ce633b8ad01 = safedk_WebPlayer_getTypes_a621b15c646098c780f57ce633b8ad01(parameters);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->getTypes(Lorg/json/JSONArray;)[Ljava/lang/Class;");
        return clsArrSafedk_WebPlayer_getTypes_a621b15c646098c780f57ce633b8ad01;
    }

    private Object[] getValues(JSONArray parameters) throws JSONException, NoSuchMethodException, ClassNotFoundException {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->getValues(Lorg/json/JSONArray;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->getValues(Lorg/json/JSONArray;)[Ljava/lang/Object;");
        Object[] objArrSafedk_WebPlayer_getValues_ca406c7a7f7669cd709062b1c73699bd = safedk_WebPlayer_getValues_ca406c7a7f7669cd709062b1c73699bd(parameters);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->getValues(Lorg/json/JSONArray;)[Ljava/lang/Object;");
        return objArrSafedk_WebPlayer_getValues_ca406c7a7f7669cd709062b1c73699bd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasReturnValue(String event) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->hasReturnValue(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->hasReturnValue(Ljava/lang/String;)Z");
        boolean zSafedk_WebPlayer_hasReturnValue_28ae20843e0f142727d0197c9b2e1d89 = safedk_WebPlayer_hasReturnValue_28ae20843e0f142727d0197c9b2e1d89(event);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->hasReturnValue(Ljava/lang/String;)Z");
        return zSafedk_WebPlayer_hasReturnValue_28ae20843e0f142727d0197c9b2e1d89;
    }

    private Object setTargetSettings(Object targetObj, JSONObject settings) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->setTargetSettings(Ljava/lang/Object;Lorg/json/JSONObject;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->setTargetSettings(Ljava/lang/Object;Lorg/json/JSONObject;)Ljava/lang/Object;");
        Object objSafedk_WebPlayer_setTargetSettings_9e8348f4614b5cbadfc5a4c537c5f65d = safedk_WebPlayer_setTargetSettings_9e8348f4614b5cbadfc5a4c537c5f65d(targetObj, settings);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->setTargetSettings(Ljava/lang/Object;Lorg/json/JSONObject;)Ljava/lang/Object;");
        return objSafedk_WebPlayer_setTargetSettings_9e8348f4614b5cbadfc5a4c537c5f65d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldCallSuper(String event) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->shouldCallSuper(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->shouldCallSuper(Ljava/lang/String;)Z");
        boolean zSafedk_WebPlayer_shouldCallSuper_b19ac4669590d5b4153eab01b7aecd1e = safedk_WebPlayer_shouldCallSuper_b19ac4669590d5b4153eab01b7aecd1e(event);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->shouldCallSuper(Ljava/lang/String;)Z");
        return zSafedk_WebPlayer_shouldCallSuper_b19ac4669590d5b4153eab01b7aecd1e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldSendEvent(String event) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->shouldSendEvent(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->shouldSendEvent(Ljava/lang/String;)Z");
        boolean zSafedk_WebPlayer_shouldSendEvent_bca569d6b6cfb328ea4ded2c2136d867 = safedk_WebPlayer_shouldSendEvent_bca569d6b6cfb328ea4ded2c2136d867(event);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->shouldSendEvent(Ljava/lang/String;)Z");
        return zSafedk_WebPlayer_shouldSendEvent_bca569d6b6cfb328ea4ded2c2136d867;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public Map<String, String> getErroredSettings() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->getErroredSettings()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->getErroredSettings()Ljava/util/Map;");
        Map<String, String> mapSafedk_WebPlayer_getErroredSettings_46b71dec5184bdd534522cc435f08425 = safedk_WebPlayer_getErroredSettings_46b71dec5184bdd534522cc435f08425();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->getErroredSettings()Ljava/util/Map;");
        return mapSafedk_WebPlayer_getErroredSettings_46b71dec5184bdd534522cc435f08425;
    }

    public Class<?> getPrimitiveClass(Class<?> cls) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->getPrimitiveClass(Ljava/lang/Class;)Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->getPrimitiveClass(Ljava/lang/Class;)Ljava/lang/Class;");
        Class<?> clsSafedk_WebPlayer_getPrimitiveClass_3345f075b6218b4e38c7950eb2f7ed86 = safedk_WebPlayer_getPrimitiveClass_3345f075b6218b4e38c7950eb2f7ed86(cls);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->getPrimitiveClass(Ljava/lang/Class;)Ljava/lang/Class;");
        return clsSafedk_WebPlayer_getPrimitiveClass_3345f075b6218b4e38c7950eb2f7ed86;
    }

    public void invokeJavascript(String data) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->invokeJavascript(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->invokeJavascript(Ljava/lang/String;)V");
            safedk_WebPlayer_invokeJavascript_354b22e3418c77163b41d5c5d71fc7cb(data);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->invokeJavascript(Ljava/lang/String;)V");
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

    public void sendEvent(JSONArray params) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->sendEvent(Lorg/json/JSONArray;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->sendEvent(Lorg/json/JSONArray;)V");
            safedk_WebPlayer_sendEvent_5bf52de513d640b349fc343f38e37ebd(params);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->sendEvent(Lorg/json/JSONArray;)V");
        }
    }

    public void setEventSettings(JSONObject eventSettings) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->setEventSettings(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->setEventSettings(Lorg/json/JSONObject;)V");
            safedk_WebPlayer_setEventSettings_e2c320bfeae455f145edb12de66ab2b7(eventSettings);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->setEventSettings(Lorg/json/JSONObject;)V");
        }
    }

    public void setSettings(JSONObject webSettings, JSONObject webPlayerSettings) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;->setSettings(Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer;->setSettings(Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
            safedk_WebPlayer_setSettings_3d25a7bb99a20adff19b027a2831a1f6(webSettings, webPlayerSettings);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer;->setSettings(Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WebPlayer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this._evaluateJavascript = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WebPlayer(Context p1, JSONObject p2, JSONObject p3, StartTimeStats p4) {
        super(p1);
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/webplayer/WebPlayer;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;)V")) {
            return;
        }
        super(p1);
        this._evaluateJavascript = null;
        WebSettings settings = getSettings();
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this._evaluateJavascript = WebView.class.getMethod("evaluateJavascript", String.class, ValueCallback.class);
            } catch (NoSuchMethodException e) {
                DeviceLog.exception("Method evaluateJavascript not found", e);
                this._evaluateJavascript = null;
            }
        }
        settings.setAppCacheEnabled(false);
        settings.setCacheMode(2);
        settings.setDatabaseEnabled(false);
        settings.setDomStorageEnabled(false);
        settings.setGeolocationEnabled(false);
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setPluginState(WebSettings.PluginState.OFF);
        settings.setRenderPriority(WebSettings.RenderPriority.NORMAL);
        settings.setSaveFormData(false);
        settings.setSavePassword(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setInitialScale(0);
        setBackgroundColor(0);
        ViewUtilities.setBackground(this, new ColorDrawable(0));
        setBackgroundResource(0);
        setSettings(p2, p3);
        setWebViewClient(new WebPlayerClient());
        setWebChromeClient(new WebPlayerChromeClient());
        setDownloadListener(new WebPlayerDownloadListener());
        addJavascriptInterface(new WebPlayerBridgeInterface(), "webplayerbridge");
    }

    public void safedk_WebPlayer_setEventSettings_e2c320bfeae455f145edb12de66ab2b7(JSONObject p0) {
        this._eventSettings = p0;
    }

    public void safedk_WebPlayer_setSettings_3d25a7bb99a20adff19b027a2831a1f6(JSONObject p0, JSONObject p1) {
        if (this._erroredSettings != null) {
            this._erroredSettings.clear();
        }
        WebSettings settings = getSettings();
        setTargetSettings(settings, p0);
        setTargetSettings(this, p1);
    }

    public Map<String, String> safedk_WebPlayer_getErroredSettings_46b71dec5184bdd534522cc435f08425() {
        return this._erroredSettings;
    }

    private Object safedk_WebPlayer_setTargetSettings_9e8348f4614b5cbadfc5a4c537c5f65d(Object p0, JSONObject p1) {
        if (p1 != null) {
            Iterator<String> keysIterator = p1.keys();
            while (keysIterator.hasNext()) {
                String key = keysIterator.next();
                try {
                    JSONArray parameters = p1.getJSONArray(key);
                    Class<?>[] types = getTypes(parameters);
                    Method m = p0.getClass().getMethod(key, types);
                    m.invoke(p0, getValues(parameters));
                } catch (Exception e) {
                    addErroredSetting(key, e.getMessage());
                    DeviceLog.exception("Setting errored", e);
                }
            }
        }
        return p0;
    }

    public void safedk_WebPlayer_invokeJavascript_354b22e3418c77163b41d5c5d71fc7cb(String p0) {
        Utilities.runOnUiThread(new JavaScriptInvocation(p0, this));
    }

    public void safedk_WebPlayer_sendEvent_5bf52de513d640b349fc343f38e37ebd(JSONArray p0) {
        invokeJavascript("javascript:window.nativebridge.receiveEvent(" + p0.toString() + ")");
    }

    private class JavaScriptInvocation implements Runnable {
        private String _jsString;
        private WebView _webView;

        public JavaScriptInvocation(String jsString, WebView webView) {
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
                        WebPlayer.access$300(WebPlayer.this).invoke(this._webView, this._jsString, null);
                    } else {
                        UnityAdsNetworkBridge.webviewLoadUrl(WebPlayer.this, this._jsString);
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

    private Class<?>[] safedk_WebPlayer_getTypes_a621b15c646098c780f57ce633b8ad01(JSONArray p0) throws JSONException, ClassNotFoundException {
        if (p0 == null) {
            return null;
        }
        Class<?>[] types = new Class[p0.length()];
        if (p0 != null) {
            for (int i = 0; i < p0.length(); i++) {
                if (p0.get(i) instanceof JSONObject) {
                    JSONObject param = (JSONObject) p0.get(i);
                    String className = param.getString("className");
                    Class<?> theClass = Class.forName(className);
                    if (theClass != null) {
                        types[i] = theClass;
                    }
                } else {
                    Class<?> currentClass = p0.get(i).getClass();
                    types[i] = getPrimitiveClass(currentClass);
                }
            }
            return types;
        }
        return types;
    }

    public Class<?> safedk_WebPlayer_getPrimitiveClass_3345f075b6218b4e38c7950eb2f7ed86(Class<?> className) {
        String typeName = className.getName();
        if (typeName.equals("java.lang.Byte")) {
            return Byte.TYPE;
        }
        if (typeName.equals("java.lang.Short")) {
            return Short.TYPE;
        }
        if (typeName.equals("java.lang.Integer")) {
            return Integer.TYPE;
        }
        if (typeName.equals("java.lang.Long")) {
            return Long.TYPE;
        }
        if (typeName.equals("java.lang.Character")) {
            return Character.TYPE;
        }
        if (typeName.equals("java.lang.Float")) {
            return Float.TYPE;
        }
        if (typeName.equals("java.lang.Double")) {
            return Double.TYPE;
        }
        if (typeName.equals("java.lang.Boolean")) {
            return Boolean.TYPE;
        }
        if (typeName.equals("java.lang.Void")) {
            return Void.TYPE;
        }
        return className;
    }

    private Object[] safedk_WebPlayer_getValues_ca406c7a7f7669cd709062b1c73699bd(JSONArray p0) throws JSONException, NoSuchMethodException, ClassNotFoundException {
        Class<?> enumClass;
        if (p0 == null) {
            return null;
        }
        Object[] values = new Object[p0.length()];
        Object[] params = new Object[p0.length()];
        for (int i = 0; i < p0.length(); i++) {
            if (p0.get(i) instanceof JSONObject) {
                JSONObject param = (JSONObject) p0.get(i);
                Object value = param.get("value");
                String type = param.getString("type");
                String className = null;
                if (param.has("className")) {
                    className = param.getString("className");
                }
                if (className != null && type.equals("Enum") && (enumClass = Class.forName(className)) != null) {
                    params[i] = Enum.valueOf(enumClass, (String) value);
                }
            } else {
                params[i] = p0.get(i);
            }
        }
        if (p0 != null) {
            System.arraycopy(params, 0, values, 0, p0.length());
            return values;
        }
        return values;
    }

    private void safedk_WebPlayer_addErroredSetting_aecf01adb3e65c14ca44e7aed69e1cf1(String p0, String p1) {
        if (this._erroredSettings == null) {
            this._erroredSettings = new HashMap();
        }
        this._erroredSettings.put(p0, p1);
    }

    private boolean safedk_WebPlayer_shouldCallSuper_b19ac4669590d5b4153eab01b7aecd1e(String p0) {
        try {
            if (this._eventSettings != null && this._eventSettings.has(p0) && this._eventSettings.getJSONObject(p0).has("callSuper")) {
                return this._eventSettings.getJSONObject(p0).getBoolean("callSuper");
            }
        } catch (Exception e) {
            DeviceLog.exception("Error getting super call status", e);
        }
        return true;
    }

    private boolean safedk_WebPlayer_shouldSendEvent_bca569d6b6cfb328ea4ded2c2136d867(String p0) {
        try {
            if (this._eventSettings != null && this._eventSettings.has(p0) && this._eventSettings.getJSONObject(p0).has("sendEvent")) {
                return this._eventSettings.getJSONObject(p0).getBoolean("sendEvent");
            }
        } catch (Exception e) {
            DeviceLog.exception("Error getting send event status", e);
        }
        return false;
    }

    private <T> T safedk_WebPlayer_getReturnValue_cb9c2ff14fbe3afa8ed53c0ef4f3b438(String p0, Class<T> type, T defaultValue) {
        try {
            if (this._eventSettings != null && this._eventSettings.has(p0) && this._eventSettings.getJSONObject(p0).has("returnValue")) {
                return type.cast(this._eventSettings.getJSONObject(p0).get("returnValue"));
            }
            return defaultValue;
        } catch (Exception e) {
            DeviceLog.exception("Error getting default return value", e);
            return defaultValue;
        }
    }

    private boolean safedk_WebPlayer_hasReturnValue_28ae20843e0f142727d0197c9b2e1d89(String p0) {
        try {
            if (this._eventSettings != null && this._eventSettings.has(p0) && this._eventSettings.getJSONObject(p0).has("returnValue")) {
                return true;
            }
            return false;
        } catch (Exception e) {
            DeviceLog.exception("Error getting default return value", e);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class WebPlayerClient extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                super.onLoadResource(view, url);
                return;
            }
            CreativeInfoManager.onResourceLoaded("com.unity3d.ads", view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_WebPlayer$WebPlayerClient_onLoadResource_f4d4f930caf5c6b579254831fc47e32d(view, url);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            UnityAdsNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_WebPlayer$WebPlayerClient_onPageFinished_6cfb48aa40607effb1b51af7b1dcf3e1(view, url);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayer$WebPlayerClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.unity3d.ads", url, super.shouldInterceptRequest(view, url));
        }

        private WebPlayerClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            if (WebPlayer.access$400(WebPlayer.this, "onPageStarted")) {
                super.onPageStarted(view, url, favicon);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onPageStarted")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.PAGE_STARTED, url);
            }
        }

        public void safedk_WebPlayer$WebPlayerClient_onPageFinished_6cfb48aa40607effb1b51af7b1dcf3e1(WebView p0, String p1) {
            if (WebPlayer.access$400(WebPlayer.this, "onPageFinished")) {
                super.onPageFinished(p0, p1);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onPageFinished")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.PAGE_FINISHED, p1);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedError")) {
                super.onReceivedError(view, errorCode, description, failingUrl);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedError")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.ERROR, failingUrl, description);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(25)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedError")) {
                super.onReceivedError(view, request, error);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedError")) {
                String description = "";
                if (error != null && error.getDescription() != null) {
                    description = error.getDescription().toString();
                }
                String url = "";
                if (request != null && request.getUrl() != null) {
                    url = request.getUrl().toString();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.ERROR, url, description);
            }
        }

        public void safedk_WebPlayer$WebPlayerClient_onLoadResource_f4d4f930caf5c6b579254831fc47e32d(WebView p0, String p1) {
            if (WebPlayer.access$400(WebPlayer.this, "onLoadResource")) {
                super.onLoadResource(p0, p1);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onLoadResource")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.LOAD_RESOUCE, p1);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(14)
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedSslError")) {
                super.onReceivedSslError(view, handler, error);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedSslError")) {
                String url = "";
                if (error != null) {
                    url = error.getUrl();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SSL_ERROR, url);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedClientCertRequest")) {
                super.onReceivedClientCertRequest(view, request);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedClientCertRequest")) {
                String host = "";
                int port = -1;
                if (request != null) {
                    host = request.getHost();
                    port = request.getPort();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.CLIENT_CERT_REQUEST, host, Integer.valueOf(port));
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedHttpAuthRequest")) {
                super.onReceivedHttpAuthRequest(view, handler, host, realm);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedHttpAuthRequest")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.HTTP_AUTH_REQUEST, host, realm);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView view, float oldScale, float newScale) {
            if (WebPlayer.access$400(WebPlayer.this, "onScaleChanged")) {
                super.onScaleChanged(view, oldScale, newScale);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onScaleChanged")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SCALE_CHANGED, Float.valueOf(oldScale), Float.valueOf(newScale));
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView view, String realm, String account, String args) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedLoginRequest")) {
                super.onReceivedLoginRequest(view, realm, account, args);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedLoginRequest")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.LOGIN_REQUEST, realm, account, args);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedHttpError")) {
                super.onReceivedHttpError(view, request, errorResponse);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedHttpError")) {
                String url = "";
                if (request != null && request.getUrl() != null) {
                    url = request.getUrl().toString();
                }
                int statusCode = -1;
                String reasonPhrase = "";
                if (errorResponse != null) {
                    statusCode = errorResponse.getStatusCode();
                    reasonPhrase = errorResponse.getReasonPhrase();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.HTTP_ERROR, url, reasonPhrase, Integer.valueOf(statusCode));
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "shouldOverrideUrlLoading")) {
                returnValue = Boolean.valueOf(super.shouldOverrideUrlLoading(view, request));
            }
            if (WebPlayer.access$500(WebPlayer.this, "shouldOverrideUrlLoading")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOULD_OVERRIDE_URL_LOADING, request.getUrl().toString(), request.getMethod());
            }
            if (WebPlayer.access$600(WebPlayer.this, "shouldOverrideUrlLoading")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "shouldOverrideUrlLoading", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "shouldOverrideUrlLoading")) {
                returnValue = Boolean.valueOf(super.shouldOverrideUrlLoading(view, url));
            }
            if (WebPlayer.access$500(WebPlayer.this, "shouldOverrideUrlLoading")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOULD_OVERRIDE_URL_LOADING, url);
            }
            if (WebPlayer.access$600(WebPlayer.this, "shouldOverrideUrlLoading")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "shouldOverrideUrlLoading", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView view, String url) {
            if (WebPlayer.access$400(WebPlayer.this, "onPageCommitVisible")) {
                super.onPageCommitVisible(view, url);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onPageCommitVisible")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.PAGE_COMMIT_VISIBLE, url);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            WebResourceResponse returnValue = null;
            if (WebPlayer.access$400(WebPlayer.this, "shouldInterceptRequest")) {
                returnValue = super.shouldInterceptRequest(view, request);
            }
            if (WebPlayer.access$500(WebPlayer.this, "shouldInterceptRequest")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOULD_INTERCEPT_REQUEST, request.getUrl().toString());
            }
            return returnValue;
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView view, Message dontResend, Message resend) {
            if (WebPlayer.access$400(WebPlayer.this, "onFormResubmission")) {
                super.onFormResubmission(view, dontResend, resend);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onFormResubmission")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.FORM_RESUBMISSION, new Object[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView view, KeyEvent event) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "shouldOverrideKeyEvent")) {
                returnValue = Boolean.valueOf(super.shouldOverrideKeyEvent(view, event));
            }
            if (WebPlayer.access$500(WebPlayer.this, "shouldOverrideKeyEvent")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOULD_OVERRIDE_KEY_EVENT, Integer.valueOf(event.getKeyCode()), Integer.valueOf(event.getAction()));
            }
            if (WebPlayer.access$600(WebPlayer.this, "shouldOverrideKeyEvent")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "shouldOverrideKeyEvent", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView view, KeyEvent event) {
            if (WebPlayer.access$400(WebPlayer.this, "onUnhandledKeyEvent")) {
                super.onUnhandledKeyEvent(view, event);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onUnhandledKeyEvent")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.UNHANDLED_KEY_EVENT, Integer.valueOf(event.getKeyCode()), Integer.valueOf(event.getAction()));
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @TargetApi(21)
    private class WebPlayerChromeClient extends WebChromeClient {
        private WebPlayerChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
            if (WebPlayer.access$400(WebPlayer.this, "onGeolocationPermissionsShowPrompt")) {
                super.onGeolocationPermissionsShowPrompt(origin, callback);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onGeolocationPermissionsShowPrompt")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.GEOLOCATION_PERMISSIONS_SHOW, origin);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest request) {
            if (WebPlayer.access$400(WebPlayer.this, "onPermissionRequest")) {
                super.onPermissionRequest(request);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onPermissionRequest")) {
                String url = "";
                if (request != null && request.getOrigin() != null) {
                    url = request.getOrigin().toString();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.PERMISSION_REQUEST, url);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            if (WebPlayer.access$400(WebPlayer.this, "onProgressChanged")) {
                super.onProgressChanged(view, newProgress);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onProgressChanged")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.PROGRESS_CHANGED, Integer.valueOf(newProgress));
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView view, String title) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedTitle")) {
                super.onReceivedTitle(view, title);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedTitle")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.RECEIVED_TITLE, title);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView view, Bitmap icon) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedIcon")) {
                super.onReceivedIcon(view, icon);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedIcon")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.RECEIVED_ICON, new Object[0]);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTouchIconUrl(WebView view, String url, boolean precomposed) {
            if (WebPlayer.access$400(WebPlayer.this, "onReceivedTouchIconUrl")) {
                super.onReceivedTouchIconUrl(view, url, precomposed);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onReceivedTouchIconUrl")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.RECEIVED_TOUCH_ICON_URL, url, Boolean.valueOf(precomposed));
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            if (WebPlayer.access$400(WebPlayer.this, "onShowCustomView")) {
                super.onShowCustomView(view, callback);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onShowCustomView")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOW_CUSTOM_VIEW, new Object[0]);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (WebPlayer.access$400(WebPlayer.this, "onHideCustomView")) {
                super.onHideCustomView();
            }
            if (WebPlayer.access$500(WebPlayer.this, "onHideCustomView")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.HIDE_CUSTOM_VIEW, new Object[0]);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onCreateWindow")) {
                returnValue = Boolean.valueOf(super.onCreateWindow(view, isDialog, isUserGesture, resultMsg));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onCreateWindow")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.CREATE_WINDOW, Boolean.valueOf(isDialog), Boolean.valueOf(isUserGesture), resultMsg);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onCreateWindow")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onCreateWindow", Boolean.class, false);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public void onRequestFocus(WebView view) {
            if (WebPlayer.access$400(WebPlayer.this, "onRequestFocus")) {
                super.onRequestFocus(view);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onRequestFocus")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.REQUEST_FOCUS, new Object[0]);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView window) {
            if (WebPlayer.access$400(WebPlayer.this, "onCloseWindow")) {
                super.onCloseWindow(window);
            }
            if (WebPlayer.access$500(WebPlayer.this, "onCloseWindow")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.CLOSE_WINDOW, new Object[0]);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onJsAlert")) {
                returnValue = Boolean.valueOf(super.onJsAlert(view, url, message, result));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onJsAlert")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.JS_ALERT, url, message, result);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onJsAlert")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onJsAlert", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onJsConfirm")) {
                returnValue = Boolean.valueOf(super.onJsConfirm(view, url, message, result));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onJsConfirm")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.JS_CONFIRM, url, message);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onJsConfirm")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onJsConfirm", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onJsPrompt")) {
                returnValue = Boolean.valueOf(super.onJsPrompt(view, url, message, defaultValue, result));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onJsPrompt")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.JS_PROMPT, url, message, defaultValue);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onJsPrompt")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onJsPrompt", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onConsoleMessage")) {
                returnValue = Boolean.valueOf(super.onConsoleMessage(consoleMessage));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onConsoleMessage")) {
                String message = "";
                if (consoleMessage != null) {
                    message = consoleMessage.message();
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.CONSOLE_MESSAGE, message);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onConsoleMessage")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onConsoleMessage", Boolean.class, true);
            }
            return returnValue.booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            Boolean returnValue = false;
            if (WebPlayer.access$400(WebPlayer.this, "onShowFileChooser")) {
                returnValue = Boolean.valueOf(super.onShowFileChooser(webView, filePathCallback, fileChooserParams));
            }
            if (WebPlayer.access$500(WebPlayer.this, "onShowFileChooser")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.SHOW_FILE_CHOOSER, new Object[0]);
            }
            if (WebPlayer.access$600(WebPlayer.this, "onShowFileChooser")) {
                returnValue = (Boolean) WebPlayer.access$700(WebPlayer.this, "onShowFileChooser", Boolean.class, true);
                if (returnValue.booleanValue()) {
                    filePathCallback.onReceiveValue(null);
                }
            }
            return returnValue.booleanValue();
        }
    }

    private class WebPlayerDownloadListener implements DownloadListener {
        private WebPlayerDownloadListener() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
            if (WebPlayer.access$500(WebPlayer.this, "onDownloadStart")) {
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.WEBPLAYER, WebPlayerEvent.DOWNLOAD_START, url, userAgent, contentDisposition, mimetype, Long.valueOf(contentLength));
            }
        }
    }
}
