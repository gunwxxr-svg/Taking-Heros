package com.unity3d.ads.preferences;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class PreferencesError {
    private static final /* synthetic */ PreferencesError[] $VALUES = null;
    public static final PreferencesError COULDNT_GET_VALUE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/preferences/PreferencesError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/preferences/PreferencesError;-><clinit>()V");
        safedk_PreferencesError_clinit_fc4e679aa3be79221d6eb769b3fd266a();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/preferences/PreferencesError;-><clinit>()V");
    }

    private PreferencesError(String str, int i) {
        super(str, i);
    }

    public static PreferencesError valueOf(String name) {
        return (PreferencesError) Enum.valueOf(PreferencesError.class, name);
    }

    public static PreferencesError[] values() {
        return (PreferencesError[]) $VALUES.clone();
    }

    static void safedk_PreferencesError_clinit_fc4e679aa3be79221d6eb769b3fd266a() {
        COULDNT_GET_VALUE = new PreferencesError("COULDNT_GET_VALUE", 0);
        $VALUES = new PreferencesError[]{COULDNT_GET_VALUE};
    }
}
