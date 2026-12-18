package tv.superawesome.sdk.publisher;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class SAOrientation {
    private static final /* synthetic */ SAOrientation[] $VALUES = null;
    public static final SAOrientation ANY = null;
    public static final SAOrientation LANDSCAPE = null;
    public static final SAOrientation PORTRAIT = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAOrientation;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAOrientation;-><clinit>()V");
        safedk_SAOrientation_clinit_45cd71ba315beaad2fa282120126948c();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAOrientation;-><clinit>()V");
    }

    public static SAOrientation valueOf(String name) {
        return (SAOrientation) Enum.valueOf(SAOrientation.class, name);
    }

    public static SAOrientation[] values() {
        return (SAOrientation[]) $VALUES.clone();
    }

    static void safedk_SAOrientation_clinit_45cd71ba315beaad2fa282120126948c() {
        ANY = new SAOrientation("ANY", 0, 0);
        PORTRAIT = new SAOrientation("PORTRAIT", 1, 1);
        LANDSCAPE = new SAOrientation("LANDSCAPE", 2, 2);
        $VALUES = new SAOrientation[]{ANY, PORTRAIT, LANDSCAPE};
    }

    private SAOrientation(String str, int i, int value) {
        super(str, i);
        this.value = value;
    }

    public static SAOrientation fromValue(int orientation) {
        if (orientation == 2) {
            return LANDSCAPE;
        }
        return orientation == 1 ? PORTRAIT : ANY;
    }

    public int getValue() {
        return this.value;
    }
}
