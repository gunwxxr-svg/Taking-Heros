package com.facebook.ads.internal.p;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final b a = null;
    public static final b b = null;
    public static final b c = null;
    public static final b d = null;
    public static final b e = null;
    public static final b f = null;
    private static final /* synthetic */ b[] h = null;
    public final String g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/p/b;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/p/b;-><clinit>()V");
        safedk_b_clinit_742cfd2d55b9a2c081712f82417f27a7();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/p/b;-><clinit>()V");
    }

    private b(String str, int i, String str2) {
        super(str, i);
        this.g = str2;
    }

    static void safedk_b_clinit_742cfd2d55b9a2c081712f82417f27a7() {
        a = new b("ti", 0, "EVENT_ID");
        b = new b("bt", 1, "PRODUCT_TYPE");
        c = new b("sn", 2, "EVENT_TYPE");
        d = new b("ap", 3, "APP_BUNDLE_ID");
        e = new b("r1", 4, "APP_SESSION_ID");
        f = new b("_p", 5, "PADDING");
        h = new b[]{a, b, c, d, e, f};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) h.clone();
    }
}
