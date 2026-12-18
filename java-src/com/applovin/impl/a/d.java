package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
final class d {
    public static final d a = null;
    public static final d b = null;
    private static final /* synthetic */ d[] c = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/d;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/d;-><clinit>()V");
        safedk_d_clinit_5524dc90c319a90de8ed10844e6d2a90();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/d;-><clinit>()V");
    }

    private d(String str, int i) {
        super(str, i);
    }

    static void safedk_d_clinit_5524dc90c319a90de8ed10844e6d2a90() {
        a = new d("VIDEO", 0);
        b = new d("COMPANION_AD", 1);
        c = new d[]{a, b};
    }
}
