package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SAConfiguration {
    private static final /* synthetic */ SAConfiguration[] $VALUES = null;
    public static final SAConfiguration PRODUCTION = null;
    public static final SAConfiguration STAGING = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SAConfiguration;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SAConfiguration;-><clinit>()V");
        safedk_SAConfiguration_clinit_c02029b410bc6603d12a07cedec857bb();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SAConfiguration;-><clinit>()V");
    }

    public static SAConfiguration valueOf(String name) {
        return (SAConfiguration) Enum.valueOf(SAConfiguration.class, name);
    }

    public static SAConfiguration[] values() {
        return (SAConfiguration[]) $VALUES.clone();
    }

    static void safedk_SAConfiguration_clinit_c02029b410bc6603d12a07cedec857bb() {
        PRODUCTION = new SAConfiguration("PRODUCTION", 0, 0);
        STAGING = new SAConfiguration("STAGING", 1, 1);
        $VALUES = new SAConfiguration[]{PRODUCTION, STAGING};
    }

    private SAConfiguration(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SAConfiguration fromValue(int configuration) {
        return configuration == 0 ? PRODUCTION : STAGING;
    }

    public int getValue() {
        return this.value;
    }
}
