package com.facebook.ads.internal.protocol;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e a = null;
    public static final e b = null;
    public static final e c = null;
    public static final e d = null;
    public static final e e = null;
    public static final e f = null;
    public static final e g = null;
    public static final e h = null;
    public static final e i = null;
    public static final e j = null;
    public static final e k = null;

    @Deprecated
    public static final e l = null;
    public static final e m = null;
    public static final e n = null;
    private static final /* synthetic */ e[] p = null;
    private final int o;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/e;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/e;-><clinit>()V");
        safedk_e_clinit_07c09ae3813802d8906ba0bcb960bc18();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/e;-><clinit>()V");
    }

    private e(String str, int i2, int i3) {
        super(str, i2);
        this.o = i3;
    }

    static void safedk_e_clinit_07c09ae3813802d8906ba0bcb960bc18() {
        a = new e("UNKNOWN", 0, 0);
        b = new e("WEBVIEW_BANNER_LEGACY", 1, 4);
        c = new e("WEBVIEW_BANNER_50", 2, 5);
        d = new e("WEBVIEW_BANNER_90", 3, 6);
        e = new e("WEBVIEW_BANNER_250", 4, 7);
        f = new e("WEBVIEW_INTERSTITIAL_UNKNOWN", 5, 100);
        g = new e("WEBVIEW_INTERSTITIAL_HORIZONTAL", 6, 101);
        h = new e("WEBVIEW_INTERSTITIAL_VERTICAL", 7, 102);
        i = new e("WEBVIEW_INTERSTITIAL_TABLET", 8, 103);
        j = new e("NATIVE_UNKNOWN", 9, 200);
        k = new e("NATIVE_BANNER", 10, 500);
        l = new e("NATIVE_250", 11, FetchConst.NETWORK_WIFI);
        m = new e("REWARDED_VIDEO", 12, 400);
        n = new e("INSTREAM_VIDEO", 13, com.safedk.android.internal.c.a);
        p = new e[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) p.clone();
    }

    public int a() {
        return this.o;
    }
}
