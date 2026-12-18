package com.mopub.mobileads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class VastMacro {
    private static final /* synthetic */ VastMacro[] $VALUES = null;
    public static final VastMacro ASSETURI = null;
    public static final VastMacro CACHEBUSTING = null;
    public static final VastMacro CONTENTPLAYHEAD = null;
    public static final VastMacro ERRORCODE = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastMacro;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastMacro;-><clinit>()V");
        safedk_VastMacro_clinit_f77e5533469b1cd74c67e325a99eb812();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastMacro;-><clinit>()V");
    }

    private VastMacro(String str, int i) {
        super(str, i);
    }

    public static VastMacro valueOf(String name) {
        return (VastMacro) Enum.valueOf(VastMacro.class, name);
    }

    public static VastMacro[] values() {
        return (VastMacro[]) $VALUES.clone();
    }

    static void safedk_VastMacro_clinit_f77e5533469b1cd74c67e325a99eb812() {
        ERRORCODE = new VastMacro("ERRORCODE", 0);
        CONTENTPLAYHEAD = new VastMacro("CONTENTPLAYHEAD", 1);
        CACHEBUSTING = new VastMacro("CACHEBUSTING", 2);
        ASSETURI = new VastMacro("ASSETURI", 3);
        $VALUES = new VastMacro[]{ERRORCODE, CONTENTPLAYHEAD, CACHEBUSTING, ASSETURI};
    }
}
