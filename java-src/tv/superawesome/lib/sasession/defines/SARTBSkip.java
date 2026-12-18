package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SARTBSkip {
    private static final /* synthetic */ SARTBSkip[] $VALUES = null;
    public static final SARTBSkip NO_SKIP = null;
    public static final SARTBSkip SKIP = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SARTBSkip;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SARTBSkip;-><clinit>()V");
        safedk_SARTBSkip_clinit_4e470d91c079ec1370abc4312da80ba0();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SARTBSkip;-><clinit>()V");
    }

    public static SARTBSkip valueOf(String name) {
        return (SARTBSkip) Enum.valueOf(SARTBSkip.class, name);
    }

    public static SARTBSkip[] values() {
        return (SARTBSkip[]) $VALUES.clone();
    }

    static void safedk_SARTBSkip_clinit_4e470d91c079ec1370abc4312da80ba0() {
        NO_SKIP = new SARTBSkip("NO_SKIP", 0, 0);
        SKIP = new SARTBSkip("SKIP", 1, 1);
        $VALUES = new SARTBSkip[]{NO_SKIP, SKIP};
    }

    private SARTBSkip(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SARTBSkip fromValue(int skip) {
        switch (skip) {
            case 1:
                return SKIP;
            default:
                return NO_SKIP;
        }
    }

    public int getValue() {
        return this.value;
    }
}
