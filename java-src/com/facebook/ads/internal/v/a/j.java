package com.facebook.ads.internal.v.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final j a = null;
    public static final j b = null;
    private static final /* synthetic */ j[] e = null;
    private boolean c;
    private boolean d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/j;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/v/a/j;-><clinit>()V");
        safedk_j_clinit_a0f9ecede519571cafcdab7bc0b7c217();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/a/j;-><clinit>()V");
    }

    private j(String str, int i, boolean z, boolean z2) {
        super(str, i);
        this.c = z;
        this.d = z2;
    }

    static void safedk_j_clinit_a0f9ecede519571cafcdab7bc0b7c217() {
        a = new j(Values.GET, 0, true, false);
        b = new j(Values.POST, 1, true, true);
        e = new j[]{a, b};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) e.clone();
    }

    public boolean a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }

    public String c() {
        return toString();
    }
}
