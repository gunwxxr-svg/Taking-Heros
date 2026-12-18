package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class SARTBPlaybackMethod {
    private static final /* synthetic */ SARTBPlaybackMethod[] $VALUES = null;
    public static final SARTBPlaybackMethod WITH_SOUND_ON_SCREEN = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SARTBPlaybackMethod;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SARTBPlaybackMethod;-><clinit>()V");
        safedk_SARTBPlaybackMethod_clinit_0bea478b9db10da78e587e1c04648081();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SARTBPlaybackMethod;-><clinit>()V");
    }

    public static SARTBPlaybackMethod valueOf(String name) {
        return (SARTBPlaybackMethod) Enum.valueOf(SARTBPlaybackMethod.class, name);
    }

    public static SARTBPlaybackMethod[] values() {
        return (SARTBPlaybackMethod[]) $VALUES.clone();
    }

    static void safedk_SARTBPlaybackMethod_clinit_0bea478b9db10da78e587e1c04648081() {
        WITH_SOUND_ON_SCREEN = new SARTBPlaybackMethod("WITH_SOUND_ON_SCREEN", 0, 5);
        $VALUES = new SARTBPlaybackMethod[]{WITH_SOUND_ON_SCREEN};
    }

    private SARTBPlaybackMethod(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SARTBPlaybackMethod fromValue(int skip) {
        return WITH_SOUND_ON_SCREEN;
    }

    public int getValue() {
        return this.value;
    }
}
