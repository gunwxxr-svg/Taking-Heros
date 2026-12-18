package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class SARTBPosition {
    private static final /* synthetic */ SARTBPosition[] $VALUES = null;
    public static final SARTBPosition ABOVE_THE_FOLD = null;
    public static final SARTBPosition BELOW_THE_FOLD = null;
    public static final SARTBPosition FULLSCREEN = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SARTBPosition;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SARTBPosition;-><clinit>()V");
        safedk_SARTBPosition_clinit_4cf1d4c702624a7bb679f89f4b56633f();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SARTBPosition;-><clinit>()V");
    }

    public static SARTBPosition valueOf(String name) {
        return (SARTBPosition) Enum.valueOf(SARTBPosition.class, name);
    }

    public static SARTBPosition[] values() {
        return (SARTBPosition[]) $VALUES.clone();
    }

    static void safedk_SARTBPosition_clinit_4cf1d4c702624a7bb679f89f4b56633f() {
        ABOVE_THE_FOLD = new SARTBPosition("ABOVE_THE_FOLD", 0, 1);
        BELOW_THE_FOLD = new SARTBPosition("BELOW_THE_FOLD", 1, 3);
        FULLSCREEN = new SARTBPosition("FULLSCREEN", 2, 7);
        $VALUES = new SARTBPosition[]{ABOVE_THE_FOLD, BELOW_THE_FOLD, FULLSCREEN};
    }

    private SARTBPosition(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SARTBPosition fromValue(int pos) {
        switch (pos) {
            case 1:
                return ABOVE_THE_FOLD;
            case 2:
            default:
                return FULLSCREEN;
            case 3:
                return BELOW_THE_FOLD;
        }
    }

    public int getValue() {
        return this.value;
    }
}
