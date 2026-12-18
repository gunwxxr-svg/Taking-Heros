package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: AdLaunchType.java */
/* JADX INFO: loaded from: classes3.dex */
public final class fi {
    public static final fi a = null;
    public static final fi b = null;
    public static final fi c = null;
    public static final fi d = null;
    private static final /* synthetic */ fi[] e = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/fi;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fi;-><clinit>()V");
        safedk_fi_clinit_c1a0d9e762a1a78f569ee51d99671a17();
        startTimeStats.stopMeasure("Liqzone/fi;-><clinit>()V");
    }

    private fi(String str, int i) {
        super(str, i);
    }

    public static fi valueOf(String name) {
        return (fi) Enum.valueOf(fi.class, name);
    }

    public static fi[] values() {
        return (fi[]) e.clone();
    }

    static void safedk_fi_clinit_c1a0d9e762a1a78f569ee51d99671a17() {
        a = new fi("AFTER_EXIT_BACK", 0);
        b = new fi("AFTER_EXIT_HOME", 1);
        c = new fi("INTERSTITIAL", 2);
        d = new fi("BANNER", 3);
        e = new fi[]{a, b, c, d};
    }
}
