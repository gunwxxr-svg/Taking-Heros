package com.facebook.ads.internal.x;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
final class c {
    public static final c a = null;
    public static final c b = null;
    public static final c c = null;
    public static final c d = null;
    public static final c e = null;
    public static final c f = null;
    public static final c g = null;
    public static final c h = null;
    public static final c i = null;
    public static final c j = null;
    public static final c k = null;
    public static final c l = null;
    public static final c m = null;
    public static final c n = null;
    public static final c o = null;
    public static final c p = null;
    public static final c q = null;
    public static final c r = null;
    private static final /* synthetic */ c[] t = null;
    private final int s;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/x/c;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/x/c;-><clinit>()V");
        safedk_c_clinit_c82dba92f252f5301e9c682f82a0bb93();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/x/c;-><clinit>()V");
    }

    private c(String str, int i2, int i3) {
        super(str, i2);
        this.s = i3;
    }

    static void safedk_c_clinit_c82dba92f252f5301e9c682f82a0bb93() {
        a = new c("UNKNOWN", 0, 0);
        b = new c("IS_VIEWABLE", 1, 1);
        c = new c("AD_IS_NULL", 2, 2);
        d = new c("INVALID_PARENT", 3, 3);
        e = new c("INVALID_WINDOW", 4, 4);
        f = new c("AD_IS_NOT_VISIBLE", 5, 5);
        g = new c("INVALID_DIMENSIONS", 6, 6);
        h = new c("AD_IS_TRANSPARENT", 7, 7);
        i = new c("AD_IS_OBSTRUCTED", 8, 8);
        j = new c("AD_OFFSCREEN_HORIZONTALLY", 9, 9);
        k = new c("AD_OFFSCREEN_TOP", 10, 10);
        l = new c("AD_OFFSCREEN_BOTTOM", 11, 11);
        m = new c("SCREEN_NOT_INTERACTIVE", 12, 12);
        n = new c("AD_INSUFFICIENT_VISIBLE_AREA", 13, 13);
        o = new c("AD_VIEWABILITY_TICK_DURATION", 14, 14);
        p = new c("AD_IS_OBSTRUCTED_BY_KEYGUARD", 15, 15);
        q = new c("AD_IN_LOCKSCREEN", 16, 16);
        r = new c("AD_IS_NOT_IN_ACTIVITY", 17, 17);
        t = new c[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) t.clone();
    }

    public int a() {
        return this.s;
    }
}
