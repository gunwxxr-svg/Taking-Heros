package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class q {
    public static final q a = null;
    public static final q b = null;
    public static final q c = null;
    public static final q d = null;
    private static final /* synthetic */ q[] e = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/q;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/q;-><clinit>()V");
        safedk_q_clinit_df2619af0e6d01ba79e7e5405628f7ef();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/q;-><clinit>()V");
    }

    private q(String str, int i) {
        super(str, i);
    }

    public static q[] a() {
        return (q[]) e.clone();
    }

    static void safedk_q_clinit_df2619af0e6d01ba79e7e5405628f7ef() {
        a = new q("UNSPECIFIED", 0);
        b = new q("LOW", 1);
        c = new q("MEDIUM", 2);
        d = new q("HIGH", 3);
        e = new q[]{a, b, c, d};
    }
}
