package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: NetworkPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class kf {
    public static final kf a = null;
    public static final kf b = null;
    public static final kf c = null;
    private static final /* synthetic */ kf[] e = null;
    final int d;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/kf;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/kf;-><clinit>()V");
        safedk_kf_clinit_2e4bd1124c273b285b85e30493e1ce88();
        startTimeStats.stopMeasure("Liqzone/kf;-><clinit>()V");
    }

    public static kf valueOf(String name) {
        return (kf) Enum.valueOf(kf.class, name);
    }

    public static kf[] values() {
        return (kf[]) e.clone();
    }

    static void safedk_kf_clinit_2e4bd1124c273b285b85e30493e1ce88() {
        a = new kf("NO_CACHE", 0, 1);
        b = new kf("NO_STORE", 1, 2);
        c = new kf("OFFLINE", 2, 4);
        e = new kf[]{a, b, c};
    }

    public static boolean a(int networkPolicy) {
        return (a.d & networkPolicy) == 0;
    }

    public static boolean b(int networkPolicy) {
        return (b.d & networkPolicy) == 0;
    }

    public static boolean c(int networkPolicy) {
        return (c.d & networkPolicy) != 0;
    }

    private kf(String str, int i, int index) {
        super(str, i);
        this.d = index;
    }
}
