package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class dc {
    static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dc;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dc;-><clinit>()V");
            safedk_dc_clinit_e6a4aba1f8f69d016c31afe1110461b2();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dc;-><clinit>()V");
        }
    }

    static void safedk_dc_clinit_e6a4aba1f8f69d016c31afe1110461b2() {
        a = Logger.getLogger(dc.class.getName());
    }

    private dc() {
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                try {
                    a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
                } catch (IOException e2) {
                    a.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable) e2);
                }
            }
        }
    }
}
