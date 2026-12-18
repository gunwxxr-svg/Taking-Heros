package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SuperAwesomeSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SuperAwesomeThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("SuperAwesomeThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SuperAwesomeThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("tv.superawesome");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("SuperAwesomeThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SuperAwesomeThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("tv.superawesome");
        targetInstance.execute(runnable);
    }
}
