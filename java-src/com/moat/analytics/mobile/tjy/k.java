package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final k a = null;
    public static final k b = null;
    public static final k c = null;
    public static final k d = null;
    public static final k e = null;
    private static final /* synthetic */ k[] f = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/k;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/k;-><clinit>()V");
        safedk_k_clinit_596e9a75a076999423565b6a42284efc();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/k;-><clinit>()V");
    }

    private k(String str, int i) {
        super(str, i);
    }

    static void safedk_k_clinit_596e9a75a076999423565b6a42284efc() {
        a = new k("UNINITIALIZED", 0);
        b = new k("PAUSED", 1);
        c = new k("PLAYING", 2);
        d = new k("STOPPED", 3);
        e = new k("COMPLETED", 4);
        f = new k[]{a, b, c, d, e};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f.clone();
    }
}
