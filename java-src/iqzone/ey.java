package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IDs.java */
/* JADX INFO: loaded from: classes3.dex */
public class ey {
    public static final int a = 0;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 0;
    public static final int f = 0;
    public static final int g = 0;
    public static final int h = 0;
    public static final int i = 0;
    public static final int j = 0;
    public static final int k = 0;
    public static final int l = 0;
    public static final int m = 0;
    public static final int n = 0;
    public static final int o = 0;
    public static final int p = 0;
    public static final int q = 0;
    public static final int r = 0;
    public static final int s = 0;
    private static final mz<Integer> t = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ey;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ey;-><clinit>()V");
            safedk_ey_clinit_d31fec28a27c6860450f942a02b7c061();
            startTimeStats.stopMeasure("Liqzone/ey;-><clinit>()V");
        }
    }

    static void safedk_ey_clinit_d31fec28a27c6860450f942a02b7c061() {
        t = new mz<Integer>() { // from class: iqzone.ey.1
            private int a;

            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public synchronized Integer b() {
                int i2;
                i2 = this.a;
                this.a = i2 + 1;
                return Integer.valueOf(i2);
            }
        };
        a = a();
        b = a();
        c = a();
        d = a();
        e = a();
        f = a();
        g = a();
        h = a();
        i = a();
        j = a();
        k = a();
        l = a();
        m = a();
        n = a();
        o = a();
        p = a();
        q = a();
        r = a();
        s = a();
    }

    public static int a() {
        try {
            return t.b().intValue();
        } catch (lp e2) {
            throw new RuntimeException("<IDs><1>, This should never happend");
        }
    }
}
