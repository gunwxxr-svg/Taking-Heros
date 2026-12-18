package com.applovin.impl.sdk;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class at {
    public static final at a = null;
    public static final at b = null;
    public static final at c = null;
    private static final /* synthetic */ at[] d = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/at;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/at;-><clinit>()V");
        safedk_at_clinit_cca67acdc03c27d8faec6dc5e8b57585();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/at;-><clinit>()V");
    }

    private at(String str, int i) {
        super(str, i);
    }

    static void safedk_at_clinit_cca67acdc03c27d8faec6dc5e8b57585() {
        a = new at(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        b = new at("ACTIVITY_PORTRAIT", 1);
        c = new at("ACTIVITY_LANDSCAPE", 2);
        d = new at[]{a, b, c};
    }
}
