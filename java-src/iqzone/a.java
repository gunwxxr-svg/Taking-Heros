package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: BottleneckFinderAndroid.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static long a;
    private static long b;
    private long c = 0;
    private long d = 0;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/a;-><clinit>()V");
            safedk_a_clinit_1c574865f69a69979f4aac5302b0eb65();
            startTimeStats.stopMeasure("Liqzone/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_1c574865f69a69979f4aac5302b0eb65() {
        a = 0L;
        b = 0L;
    }

    public static void a() {
        a = System.nanoTime();
        b = a;
    }

    public void b() {
        this.c = System.nanoTime();
        this.d = this.c;
    }
}
