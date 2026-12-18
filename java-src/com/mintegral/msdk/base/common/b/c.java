package com.mintegral.msdk.base.common.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MIntegralDir.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c a = null;
    public static final c b = null;
    public static final c c = null;
    public static final c d = null;
    public static final c e = null;
    public static final c f = null;
    public static final c g = null;
    public static final c h = null;
    public static final c i = null;
    private static final /* synthetic */ c[] j = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/b/c;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/b/c;-><clinit>()V");
        safedk_c_clinit_4eae5f02e4807db4f3cc2fa7c281f127();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/b/c;-><clinit>()V");
    }

    private c(String str, int i2) {
        super(str, i2);
    }

    static void safedk_c_clinit_4eae5f02e4807db4f3cc2fa7c281f127() {
        a = new c("AD_ROOT", 0);
        b = new c("AD_MOVIES", 1);
        c = new c("MINTEGRAL_VC", 2);
        d = new c("AD_MINTEGRAL_700", 3);
        e = new c("MINTEGRAL_700_RES", 4);
        f = new c("MINTEGRAL_700_IMG", 5);
        g = new c("MINTEGRAL_700_HTML", 6);
        h = new c("MINTEGRAL_700_APK", 7);
        i = new c("MINTEGRAL_CRASH_INFO", 8);
        j = new c[]{a, b, c, d, e, f, g, h, i};
    }
}
