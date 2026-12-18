package com.facebook.ads.internal.t;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final l a = null;
    public static final l b = null;
    public static final l c = null;
    private static final /* synthetic */ l[] d = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/l;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/l;-><clinit>()V");
        safedk_l_clinit_ae6f6fd350115c796f2756920a1f796d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/l;-><clinit>()V");
    }

    private l(String str, int i) {
        super(str, i);
    }

    static void safedk_l_clinit_ae6f6fd350115c796f2756920a1f796d() {
        a = new l(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        b = new l("ON", 1);
        c = new l("OFF", 2);
        d = new l[]{a, b, c};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) d.clone();
    }
}
