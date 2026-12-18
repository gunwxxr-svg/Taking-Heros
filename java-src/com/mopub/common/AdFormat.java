package com.mopub.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class AdFormat {
    private static final /* synthetic */ AdFormat[] $VALUES = null;
    public static final AdFormat BANNER = null;
    public static final AdFormat INTERSTITIAL = null;
    public static final AdFormat NATIVE = null;
    public static final AdFormat REWARDED_VIDEO = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/AdFormat;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/AdFormat;-><clinit>()V");
        safedk_AdFormat_clinit_d34d931165c0283ba1e21e313f0e9cb7();
        startTimeStats.stopMeasure("Lcom/mopub/common/AdFormat;-><clinit>()V");
    }

    private AdFormat(String str, int i) {
        super(str, i);
    }

    public static AdFormat valueOf(String name) {
        return (AdFormat) Enum.valueOf(AdFormat.class, name);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) $VALUES.clone();
    }

    static void safedk_AdFormat_clinit_d34d931165c0283ba1e21e313f0e9cb7() {
        BANNER = new AdFormat("BANNER", 0);
        INTERSTITIAL = new AdFormat("INTERSTITIAL", 1);
        NATIVE = new AdFormat("NATIVE", 2);
        REWARDED_VIDEO = new AdFormat("REWARDED_VIDEO", 3);
        $VALUES = new AdFormat[]{BANNER, INTERSTITIAL, NATIVE, REWARDED_VIDEO};
    }
}
