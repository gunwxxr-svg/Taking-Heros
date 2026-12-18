package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: inMobiSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class inMobiThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("inMobiThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/inMobiThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.l);
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("inMobiThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/inMobiThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.l);
        targetInstance.execute(runnable);
    }
}
