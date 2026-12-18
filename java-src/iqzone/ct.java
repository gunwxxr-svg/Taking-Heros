package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: SubjectToGdpr.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ct {
    public static final ct a = null;
    public static final ct b = null;
    public static final ct c = null;
    private static final /* synthetic */ ct[] e = null;
    private final String d;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ct;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/ct;-><clinit>()V");
        safedk_ct_clinit_13565b4f47137545d36afd1572673869();
        startTimeStats.stopMeasure("Liqzone/ct;-><clinit>()V");
    }

    public static ct valueOf(String name) {
        return (ct) Enum.valueOf(ct.class, name);
    }

    public static ct[] values() {
        return (ct[]) e.clone();
    }

    static void safedk_ct_clinit_13565b4f47137545d36afd1572673869() {
        a = new ct("CMPGDPRUnknown", 0, "-1");
        b = new ct("CMPGDPRDisabled", 1, "0");
        c = new ct("CMPGDPREnabled", 2, "1");
        e = new ct[]{a, b, c};
    }

    private ct(String str, int i, String value) {
        super(str, i);
        this.d = value;
    }

    public static ct a(String valueString) {
        for (int i = 0; i < values().length; i++) {
            ct value = values()[i];
            if (value.d.equals(valueString)) {
                return value;
            }
        }
        return null;
    }

    public String a() {
        return this.d;
    }
}
