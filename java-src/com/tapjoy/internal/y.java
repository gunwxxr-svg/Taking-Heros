package com.tapjoy.internal;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class y {
    private static String a;
    private static long b;
    private static volatile boolean c;
    private static volatile String d;
    private static volatile long e;
    private static volatile long f;
    private static volatile long g;
    private static volatile long h;
    private static volatile long i;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/y;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/y;-><clinit>()V");
            safedk_y_clinit_304ada0462e7909acddca5de5c3df369();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/y;-><clinit>()V");
        }
    }

    static void safedk_y_clinit_304ada0462e7909acddca5de5c3df369() {
        a = "pool.ntp.org";
        b = 20000L;
        c = false;
        a(false, "System", System.currentTimeMillis(), SystemClock.elapsedRealtime(), Long.MAX_VALUE);
    }

    private static synchronized void a(boolean z, String str, long j, long j2, long j3) {
        c = z;
        d = str;
        e = j;
        f = j2;
        g = j3;
        h = e - f;
        i = (SystemClock.elapsedRealtime() + h) - System.currentTimeMillis();
    }

    public static boolean a() {
        String str = a;
        long j = b;
        fm fmVar = new fm();
        if (!fmVar.a(str, (int) j)) {
            return false;
        }
        a(true, "SNTP", fmVar.a, fmVar.b, fmVar.c / 2);
        return true;
    }

    public static long b() {
        return SystemClock.elapsedRealtime() + h;
    }

    public static long a(long j) {
        return h + j;
    }

    public static boolean c() {
        return c;
    }
}
