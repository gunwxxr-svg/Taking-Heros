package tv.superawesome.lib.sasession.defines;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class SARTBInstl {
    private static final /* synthetic */ SARTBInstl[] $VALUES = null;
    public static final SARTBInstl FULLSCREEN = null;
    public static final SARTBInstl NOT_FULLSCREEN = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sasession/defines/SARTBInstl;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sasession/defines/SARTBInstl;-><clinit>()V");
        safedk_SARTBInstl_clinit_619addb3aa06241826e19a79e44257ca();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sasession/defines/SARTBInstl;-><clinit>()V");
    }

    public static SARTBInstl valueOf(String name) {
        return (SARTBInstl) Enum.valueOf(SARTBInstl.class, name);
    }

    public static SARTBInstl[] values() {
        return (SARTBInstl[]) $VALUES.clone();
    }

    static void safedk_SARTBInstl_clinit_619addb3aa06241826e19a79e44257ca() {
        NOT_FULLSCREEN = new SARTBInstl("NOT_FULLSCREEN", 0, 0);
        FULLSCREEN = new SARTBInstl("FULLSCREEN", 1, 1);
        $VALUES = new SARTBInstl[]{NOT_FULLSCREEN, FULLSCREEN};
    }

    private SARTBInstl(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SARTBInstl fromValue(int pos) {
        switch (pos) {
            case 1:
                return FULLSCREEN;
            default:
                return NOT_FULLSCREEN;
        }
    }

    public int getValue() {
        return this.value;
    }
}
