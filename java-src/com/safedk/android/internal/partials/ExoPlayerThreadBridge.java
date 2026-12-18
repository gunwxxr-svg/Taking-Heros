package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExoPlayerSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ExoPlayerThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("ExoPlayerThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/ExoPlayerThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.google.android.exoplayer");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("ExoPlayerThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/ExoPlayerThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.google.android.exoplayer");
        targetInstance.execute(runnable);
    }
}
