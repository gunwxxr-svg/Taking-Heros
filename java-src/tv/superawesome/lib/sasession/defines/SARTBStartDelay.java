package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class SARTBStartDelay {
    private static final /* synthetic */ SARTBStartDelay[] $VALUES = null;
    public static final SARTBStartDelay GENERIC_MID_ROLL = null;
    public static final SARTBStartDelay MID_ROLL = null;
    public static final SARTBStartDelay POST_ROLL = null;
    public static final SARTBStartDelay PRE_ROLL = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SARTBStartDelay;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SARTBStartDelay;-><clinit>()V");
        safedk_SARTBStartDelay_clinit_5f2a32276a4b47ab9d40d64d769e0a1f();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SARTBStartDelay;-><clinit>()V");
    }

    public static SARTBStartDelay valueOf(String name) {
        return (SARTBStartDelay) Enum.valueOf(SARTBStartDelay.class, name);
    }

    public static SARTBStartDelay[] values() {
        return (SARTBStartDelay[]) $VALUES.clone();
    }

    static void safedk_SARTBStartDelay_clinit_5f2a32276a4b47ab9d40d64d769e0a1f() {
        POST_ROLL = new SARTBStartDelay("POST_ROLL", 0, -2);
        GENERIC_MID_ROLL = new SARTBStartDelay("GENERIC_MID_ROLL", 1, -1);
        PRE_ROLL = new SARTBStartDelay("PRE_ROLL", 2, 0);
        MID_ROLL = new SARTBStartDelay("MID_ROLL", 3, 1);
        $VALUES = new SARTBStartDelay[]{POST_ROLL, GENERIC_MID_ROLL, PRE_ROLL, MID_ROLL};
    }

    private SARTBStartDelay(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SARTBStartDelay fromValue(int skip) {
        switch (skip) {
            case -2:
                return POST_ROLL;
            case -1:
                return GENERIC_MID_ROLL;
            case 0:
                return PRE_ROLL;
            default:
                return MID_ROLL;
        }
    }

    public int getValue() {
        return this.value;
    }
}
