package com.unity3d.ads.webview;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class WebViewEventCategory {
    private static final /* synthetic */ WebViewEventCategory[] $VALUES = null;
    public static final WebViewEventCategory ADUNIT = null;
    public static final WebViewEventCategory BROADCAST = null;
    public static final WebViewEventCategory CACHE = null;
    public static final WebViewEventCategory CONNECTIVITY = null;
    public static final WebViewEventCategory DEVICEINFO = null;
    public static final WebViewEventCategory LIFECYCLE = null;
    public static final WebViewEventCategory PURCHASING = null;
    public static final WebViewEventCategory REQUEST = null;
    public static final WebViewEventCategory RESOLVE = null;
    public static final WebViewEventCategory STORAGE = null;
    public static final WebViewEventCategory VIDEOPLAYER = null;
    public static final WebViewEventCategory WEBPLAYER = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/WebViewEventCategory;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/WebViewEventCategory;-><clinit>()V");
        safedk_WebViewEventCategory_clinit_0ec13c89a7116581d4022eb4acc0ea5a();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/WebViewEventCategory;-><clinit>()V");
    }

    private WebViewEventCategory(String str, int i) {
        super(str, i);
    }

    public static WebViewEventCategory valueOf(String name) {
        return (WebViewEventCategory) Enum.valueOf(WebViewEventCategory.class, name);
    }

    public static WebViewEventCategory[] values() {
        return (WebViewEventCategory[]) $VALUES.clone();
    }

    static void safedk_WebViewEventCategory_clinit_0ec13c89a7116581d4022eb4acc0ea5a() {
        ADUNIT = new WebViewEventCategory("ADUNIT", 0);
        VIDEOPLAYER = new WebViewEventCategory("VIDEOPLAYER", 1);
        REQUEST = new WebViewEventCategory("REQUEST", 2);
        RESOLVE = new WebViewEventCategory("RESOLVE", 3);
        CACHE = new WebViewEventCategory("CACHE", 4);
        CONNECTIVITY = new WebViewEventCategory("CONNECTIVITY", 5);
        STORAGE = new WebViewEventCategory("STORAGE", 6);
        BROADCAST = new WebViewEventCategory("BROADCAST", 7);
        LIFECYCLE = new WebViewEventCategory("LIFECYCLE", 8);
        DEVICEINFO = new WebViewEventCategory("DEVICEINFO", 9);
        WEBPLAYER = new WebViewEventCategory("WEBPLAYER", 10);
        PURCHASING = new WebViewEventCategory("PURCHASING", 11);
        $VALUES = new WebViewEventCategory[]{ADUNIT, VIDEOPLAYER, REQUEST, RESOLVE, CACHE, CONNECTIVITY, STORAGE, BROADCAST, LIFECYCLE, DEVICEINFO, WEBPLAYER, PURCHASING};
    }
}
