package com.smaato.soma.bannerutilities.constant;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class BannerStatus {
    private static final /* synthetic */ BannerStatus[] $VALUES = null;
    public static final BannerStatus ERROR = null;
    public static final BannerStatus MEDIATION = null;
    public static final BannerStatus SUCCESS = null;
    private String responseString;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/bannerutilities/constant/BannerStatus;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/bannerutilities/constant/BannerStatus;-><clinit>()V");
        safedk_BannerStatus_clinit_6ca399c16584d5f14bd388d986c3056c();
        startTimeStats.stopMeasure("Lcom/smaato/soma/bannerutilities/constant/BannerStatus;-><clinit>()V");
    }

    public static BannerStatus valueOf(String name) {
        return (BannerStatus) Enum.valueOf(BannerStatus.class, name);
    }

    public static BannerStatus[] values() {
        return (BannerStatus[]) $VALUES.clone();
    }

    static void safedk_BannerStatus_clinit_6ca399c16584d5f14bd388d986c3056c() {
        MEDIATION = new BannerStatus("MEDIATION", 0, "");
        SUCCESS = new BannerStatus("SUCCESS", 1, "SUCCESS");
        ERROR = new BannerStatus("ERROR", 2, "ERROR");
        $VALUES = new BannerStatus[]{MEDIATION, SUCCESS, ERROR};
    }

    private BannerStatus(String str, int i, String responseString) {
        super(str, i);
        this.responseString = responseString;
    }

    public static BannerStatus getValueForString(String string) {
        for (int i = 0; i < values().length; i++) {
            BannerStatus value = values()[i];
            if (value.responseString.equalsIgnoreCase(string)) {
                return value;
            }
        }
        return null;
    }
}
