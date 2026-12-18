package com.inmobi.signals;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CarbNetworkClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/e;-><clinit>()V");
            safedk_e_clinit_25ba020f1ef9d85b79317567107dcc62();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_25ba020f1ef9d85b79317567107dcc62() {
        a = e.class.getSimpleName();
    }

    static c a(b bVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.e(bVar).a();
        c cVar = new c(dVarA);
        try {
            o.a().a(bVar.e());
            o.a().b(dVarA.c());
            o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Exception e) {
            new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
        }
        boolean z = cVar.a;
        return cVar;
    }

    static boolean a(f fVar) {
        boolean z = false;
        int i = 0;
        while (i <= fVar.a) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.e(fVar).a();
            try {
                o.a().a(fVar.e());
                o.a().b(dVarA.c());
                o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
            } catch (Exception e) {
                new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
            }
            if (dVarA.a()) {
                i++;
                if (i > fVar.a) {
                    break;
                }
                try {
                    Thread.sleep(fVar.b * 1000);
                } catch (InterruptedException e2) {
                }
            } else {
                z = true;
                break;
            }
        }
        if (!z) {
            try {
                com.inmobi.commons.core.e.b.a().a(new com.inmobi.commons.core.e.f("signals", "CarbUploadDiscarded"));
            } catch (Exception e3) {
                new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
            }
        }
        return z;
    }
}
