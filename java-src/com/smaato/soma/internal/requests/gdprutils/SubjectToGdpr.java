package com.smaato.soma.internal.requests.gdprutils;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SubjectToGdpr {
    private static final /* synthetic */ SubjectToGdpr[] $VALUES = null;
    public static final SubjectToGdpr CMPGDPRDisabled = null;
    public static final SubjectToGdpr CMPGDPREnabled = null;
    public static final SubjectToGdpr CMPGDPRUnknown = null;
    private final String value;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/requests/gdprutils/SubjectToGdpr;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/gdprutils/SubjectToGdpr;-><clinit>()V");
        safedk_SubjectToGdpr_clinit_1265ace0ff7f297da87c2caf7ad34431();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/gdprutils/SubjectToGdpr;-><clinit>()V");
    }

    public static SubjectToGdpr valueOf(String name) {
        return (SubjectToGdpr) Enum.valueOf(SubjectToGdpr.class, name);
    }

    public static SubjectToGdpr[] values() {
        return (SubjectToGdpr[]) $VALUES.clone();
    }

    static void safedk_SubjectToGdpr_clinit_1265ace0ff7f297da87c2caf7ad34431() {
        CMPGDPRUnknown = new SubjectToGdpr("CMPGDPRUnknown", 0, "-1");
        CMPGDPRDisabled = new SubjectToGdpr("CMPGDPRDisabled", 1, "0");
        CMPGDPREnabled = new SubjectToGdpr("CMPGDPREnabled", 2, "1");
        $VALUES = new SubjectToGdpr[]{CMPGDPRUnknown, CMPGDPRDisabled, CMPGDPREnabled};
    }

    private SubjectToGdpr(String str, int i, String value) {
        super(str, i);
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
