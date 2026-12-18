package com.unity3d.ads.webview.bridge;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class WebViewBridgeError {
    private static final /* synthetic */ WebViewBridgeError[] $VALUES = null;
    public static final WebViewBridgeError CLASS_NOT_EXPOSED = null;
    public static final WebViewBridgeError CLASS_NOT_FOUND = null;
    public static final WebViewBridgeError DATA_GET_PARAMETER_VALUE_FAILED = null;
    public static final WebViewBridgeError DATA_JSON_PARSE_FAILED = null;
    public static final WebViewBridgeError DATA_PARAMETER_NULL = null;
    public static final WebViewBridgeError GETALLOWEDMETHODS_INVOCATION_FAILED = null;
    public static final WebViewBridgeError GETALLOWEDMETHODS_NOT_FOUND = null;
    public static final WebViewBridgeError INVOCATION_FAILED = null;
    public static final WebViewBridgeError METHOD_NOT_FOUND = null;
    public static final WebViewBridgeError METHOD_UNALLOWED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/bridge/WebViewBridgeError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/bridge/WebViewBridgeError;-><clinit>()V");
        safedk_WebViewBridgeError_clinit_01a12e33048e49228930ca4ad69918a6();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/bridge/WebViewBridgeError;-><clinit>()V");
    }

    private WebViewBridgeError(String str, int i) {
        super(str, i);
    }

    public static WebViewBridgeError valueOf(String name) {
        return (WebViewBridgeError) Enum.valueOf(WebViewBridgeError.class, name);
    }

    public static WebViewBridgeError[] values() {
        return (WebViewBridgeError[]) $VALUES.clone();
    }

    static void safedk_WebViewBridgeError_clinit_01a12e33048e49228930ca4ad69918a6() {
        CLASS_NOT_FOUND = new WebViewBridgeError("CLASS_NOT_FOUND", 0);
        CLASS_NOT_EXPOSED = new WebViewBridgeError("CLASS_NOT_EXPOSED", 1);
        GETALLOWEDMETHODS_NOT_FOUND = new WebViewBridgeError("GETALLOWEDMETHODS_NOT_FOUND", 2);
        GETALLOWEDMETHODS_INVOCATION_FAILED = new WebViewBridgeError("GETALLOWEDMETHODS_INVOCATION_FAILED", 3);
        METHOD_NOT_FOUND = new WebViewBridgeError("METHOD_NOT_FOUND", 4);
        METHOD_UNALLOWED = new WebViewBridgeError("METHOD_UNALLOWED", 5);
        DATA_JSON_PARSE_FAILED = new WebViewBridgeError("DATA_JSON_PARSE_FAILED", 6);
        DATA_GET_PARAMETER_VALUE_FAILED = new WebViewBridgeError("DATA_GET_PARAMETER_VALUE_FAILED", 7);
        DATA_PARAMETER_NULL = new WebViewBridgeError("DATA_PARAMETER_NULL", 8);
        INVOCATION_FAILED = new WebViewBridgeError("INVOCATION_FAILED", 9);
        $VALUES = new WebViewBridgeError[]{CLASS_NOT_FOUND, CLASS_NOT_EXPOSED, GETALLOWEDMETHODS_NOT_FOUND, GETALLOWEDMETHODS_INVOCATION_FAILED, METHOD_NOT_FOUND, METHOD_UNALLOWED, DATA_JSON_PARSE_FAILED, DATA_GET_PARAMETER_VALUE_FAILED, DATA_PARAMETER_NULL, INVOCATION_FAILED};
    }
}
