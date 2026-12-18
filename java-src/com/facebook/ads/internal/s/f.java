package com.facebook.ads.internal.s;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final f a = null;
    public static final f b = null;
    private static final /* synthetic */ f[] d = null;
    public final int c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/s/f;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/s/f;-><clinit>()V");
        safedk_f_clinit_cea20445b7a3191e6452ca040e094eba();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/s/f;-><clinit>()V");
    }

    private f(String str, int i, int i2) {
        super(str, i);
        this.c = i2;
    }

    static void safedk_f_clinit_cea20445b7a3191e6452ca040e094eba() {
        a = new f("IMMEDIATE", 0, 0);
        b = new f("DEFERRED", 1, 1);
        d = new f[]{a, b};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) d.clone();
    }
}
