package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final e a = null;
    public static final e b = null;
    public static final e c = null;
    public static final e d = null;
    public static final e e = null;
    public static final e f = null;
    private static final /* synthetic */ e[] g = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/e;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/e;-><clinit>()V");
        safedk_e_clinit_9b44e5850382bbd5ffe417c5a00f1058();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/e;-><clinit>()V");
    }

    private e(String str, int i) {
        super(str, i);
    }

    static void safedk_e_clinit_9b44e5850382bbd5ffe417c5a00f1058() {
        a = new e("IMPRESSION", 0);
        b = new e("VIDEO_CLICK", 1);
        c = new e("COMPANION_CLICK", 2);
        d = new e("VIDEO", 3);
        e = new e("COMPANION", 4);
        f = new e("ERROR", 5);
        g = new e[]{a, b, c, d, e, f};
    }
}
