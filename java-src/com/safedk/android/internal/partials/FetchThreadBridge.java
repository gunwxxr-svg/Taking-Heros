package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.BuildConfig;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FetchSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FetchThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("FetchThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FetchThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(BuildConfig.APPLICATION_ID);
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("FetchThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FetchThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(BuildConfig.APPLICATION_ID);
        targetInstance.execute(runnable);
    }
}
