package com.facebook.ads.internal.m;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e a = null;
    public static final e b = null;
    public static final e c = null;
    private static final /* synthetic */ e[] d = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/m/e;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/m/e;-><clinit>()V");
        safedk_e_clinit_c8ba2df3b554661f19ab0a87f33dc643();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/m/e;-><clinit>()V");
    }

    private e(String str, int i) {
        super(str, i);
    }

    static void safedk_e_clinit_c8ba2df3b554661f19ab0a87f33dc643() {
        a = new e("REQUEST", 0);
        b = new e("IMPRESSION", 1);
        c = new e("CLICK", 2);
        d = new e[]{a, b, c};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) d.clone();
    }
}
