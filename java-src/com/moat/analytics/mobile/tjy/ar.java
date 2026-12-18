package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ar {
    public static final ar a = null;
    public static final ar b = null;
    private static final /* synthetic */ ar[] c = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/ar;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ar;-><clinit>()V");
        safedk_ar_clinit_d9a109fffef95daf7a5834d10bcc8f52();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ar;-><clinit>()V");
    }

    private ar(String str, int i) {
        super(str, i);
    }

    static void safedk_ar_clinit_d9a109fffef95daf7a5834d10bcc8f52() {
        a = new ar("OFF", 0);
        b = new ar("ON", 1);
        c = new ar[]{a, b};
    }

    public static ar valueOf(String str) {
        return (ar) Enum.valueOf(ar.class, str);
    }

    public static ar[] values() {
        return (ar[]) c.clone();
    }
}
