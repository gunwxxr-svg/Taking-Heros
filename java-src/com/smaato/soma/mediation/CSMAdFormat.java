package com.smaato.soma.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class CSMAdFormat {
    private static final /* synthetic */ CSMAdFormat[] $VALUES = null;
    public static final CSMAdFormat BANNER = null;
    public static final CSMAdFormat INTERSTITIAL = null;
    public static final CSMAdFormat NATIVE = null;
    public static final CSMAdFormat UNDEFINED = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/CSMAdFormat;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/CSMAdFormat;-><clinit>()V");
        safedk_CSMAdFormat_clinit_b28001b8c14a07cbb7d04c9a3bd54830();
        startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/CSMAdFormat;-><clinit>()V");
    }

    private CSMAdFormat(String str, int i) {
        super(str, i);
    }

    public static CSMAdFormat valueOf(String name) {
        return (CSMAdFormat) Enum.valueOf(CSMAdFormat.class, name);
    }

    public static CSMAdFormat[] values() {
        return (CSMAdFormat[]) $VALUES.clone();
    }

    static void safedk_CSMAdFormat_clinit_b28001b8c14a07cbb7d04c9a3bd54830() {
        BANNER = new CSMAdFormat("BANNER", 0);
        INTERSTITIAL = new CSMAdFormat("INTERSTITIAL", 1);
        NATIVE = new CSMAdFormat("NATIVE", 2);
        UNDEFINED = new CSMAdFormat("UNDEFINED", 3);
        $VALUES = new CSMAdFormat[]{BANNER, INTERSTITIAL, NATIVE, UNDEFINED};
    }
}
