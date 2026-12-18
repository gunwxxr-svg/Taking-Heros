package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class as {
    public static final as a = null;
    public static final as b = null;
    public static final as c = null;
    private static final /* synthetic */ as[] d = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/as;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/as;-><clinit>()V");
        safedk_as_clinit_f51ba90f5601655a89427e9a1bdcd664();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/as;-><clinit>()V");
    }

    private as(String str, int i) {
        super(str, i);
    }

    static void safedk_as_clinit_f51ba90f5601655a89427e9a1bdcd664() {
        a = new as("UNSPECIFIED", 0);
        b = new as("DISMISS", 1);
        c = new as("DO_NOT_DISMISS", 2);
        d = new as[]{a, b, c};
    }
}
