package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.tapjoy.internal.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Cif {
    public static final Cif a = null;
    private boolean b;
    private long c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/if;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/if;-><clinit>()V");
            safedk_if_clinit_a38043b479aa5676c250db701276de33();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/if;-><clinit>()V");
        }
    }

    static void safedk_if_clinit_a38043b479aa5676c250db701276de33() {
        a = new Cif() { // from class: com.tapjoy.internal.if.1
            @Override // com.tapjoy.internal.Cif
            public final void a() {
            }
        };
    }

    public void a() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.b && this.c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
