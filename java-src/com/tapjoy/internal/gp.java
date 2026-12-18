package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class gp {
    public static final ScheduledExecutorService a = null;
    public static final CountDownLatch b = null;
    public static final CountDownLatch c = null;
    private static final Runnable d = null;
    private static String e;
    private static boolean f;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gp;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gp;-><clinit>()V");
            safedk_gp_clinit_bda3bf8ea222ad5946db29b3ff5cc4c5();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gp;-><clinit>()V");
        }
    }

    static void safedk_gp_clinit_bda3bf8ea222ad5946db29b3ff5cc4c5() {
        a = Executors.newScheduledThreadPool(1);
        b = new CountDownLatch(1);
        d = new Runnable() { // from class: com.tapjoy.internal.gp.1
            @Override // java.lang.Runnable
            public final void run() {
                if (y.c()) {
                    gp.b.countDown();
                } else if (y.a()) {
                    gp.b.countDown();
                } else {
                    gp.a.schedule(this, 300L, TimeUnit.SECONDS);
                }
            }
        };
        c = new CountDownLatch(1);
    }

    public static void a() {
        TapJoyThreadBridge.executorExecute(a, d);
    }

    public static void a(String str, boolean z) {
        e = str;
        f = z;
        c.countDown();
    }

    public static String b() {
        return e;
    }

    public static boolean c() {
        return f;
    }
}
