package com.applovin.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class AppLovinMediationAdapterStatus {
    public static final AppLovinMediationAdapterStatus ERROR_LOAD = null;
    public static final AppLovinMediationAdapterStatus ERROR_NOT_READY = null;
    public static final AppLovinMediationAdapterStatus MISSING = null;
    public static final AppLovinMediationAdapterStatus READY = null;
    private static final /* synthetic */ AppLovinMediationAdapterStatus[] a = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/AppLovinMediationAdapterStatus;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/mediation/AppLovinMediationAdapterStatus;-><clinit>()V");
        safedk_AppLovinMediationAdapterStatus_clinit_0165e863ee6978c55640a2cc201f6f6f();
        startTimeStats.stopMeasure("Lcom/applovin/mediation/AppLovinMediationAdapterStatus;-><clinit>()V");
    }

    private AppLovinMediationAdapterStatus(String str, int i) {
        super(str, i);
    }

    static void safedk_AppLovinMediationAdapterStatus_clinit_0165e863ee6978c55640a2cc201f6f6f() {
        READY = new AppLovinMediationAdapterStatus("READY", 0);
        ERROR_NOT_READY = new AppLovinMediationAdapterStatus("ERROR_NOT_READY", 1);
        ERROR_LOAD = new AppLovinMediationAdapterStatus("ERROR_LOAD", 2);
        MISSING = new AppLovinMediationAdapterStatus("MISSING", 3);
        a = new AppLovinMediationAdapterStatus[]{READY, ERROR_NOT_READY, ERROR_LOAD, MISSING};
    }

    public static AppLovinMediationAdapterStatus valueOf(String str) {
        return (AppLovinMediationAdapterStatus) Enum.valueOf(AppLovinMediationAdapterStatus.class, str);
    }

    public static AppLovinMediationAdapterStatus[] values() {
        return (AppLovinMediationAdapterStatus[]) a.clone();
    }
}
