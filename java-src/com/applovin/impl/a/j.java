package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public static final j a = null;
    public static final j b = null;
    public static final j c = null;
    public static final j d = null;
    private static final /* synthetic */ j[] e = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/j;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/j;-><clinit>()V");
        safedk_j_clinit_dc6a5f524490f4010e7947e6709c1a70();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/j;-><clinit>()V");
    }

    private j(String str, int i) {
        super(str, i);
    }

    static void safedk_j_clinit_dc6a5f524490f4010e7947e6709c1a70() {
        a = new j("UNSPECIFIED", 0);
        b = new j("STATIC", 1);
        c = new j("IFRAME", 2);
        d = new j("HTML", 3);
        e = new j[]{a, b, c, d};
    }
}
