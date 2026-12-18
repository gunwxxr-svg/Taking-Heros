package com.inmobi.commons.core.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InMobiCrashHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Thread.UncaughtExceptionHandler {
    private static final String b = null;
    private Thread.UncaughtExceptionHandler a;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/a/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/a/e;-><clinit>()V");
            safedk_e_clinit_aa6d2ed5d02523cf3e30aa93098331ea();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/a/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_aa6d2ed5d02523cf3e30aa93098331ea() {
        b = e.class.getSimpleName();
    }

    e(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean z = false;
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (stackTraceElement.getClassName().contains("com.inmobi.")) {
                z = true;
                break;
            }
        }
        if (z) {
            try {
                a.a().a(new d(thread, th));
            } catch (Exception e) {
                new StringBuilder("Error in submitting telemetry event : (").append(th.getMessage()).append(")");
            }
        }
        this.a.uncaughtException(thread, th);
    }
}
