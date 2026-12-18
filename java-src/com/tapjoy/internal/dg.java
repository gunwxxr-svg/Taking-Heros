package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class dg {
    private static final Logger a = null;
    private final Queue b = new LinkedList();
    private boolean c = false;

    /* JADX INFO: loaded from: classes3.dex */
    static class a {
        final Runnable a;
        final Executor b;
    }

    static {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dg;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dg;-><clinit>()V");
            safedk_dg_clinit_a0ca803c811af8bc53dd6c2326a9ec4f();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dg;-><clinit>()V");
        }
    }

    static void safedk_dg_clinit_a0ca803c811af8bc53dd6c2326a9ec4f() {
        a = Logger.getLogger(dg.class.getName());
    }

    public final void a() {
        synchronized (this.b) {
            if (!this.c) {
                this.c = true;
                while (!this.b.isEmpty()) {
                    a aVar = (a) this.b.poll();
                    try {
                        TapJoyThreadBridge.executorExecute(aVar.b, aVar.a);
                    } catch (RuntimeException e) {
                        a.log(Level.SEVERE, "RuntimeException while executing runnable " + aVar.a + " with executor " + aVar.b, (Throwable) e);
                    }
                }
            }
        }
    }
}
