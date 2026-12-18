package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Bee7SourceFile */
/* JADX INFO: loaded from: classes.dex */
public class Bee7ThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("Bee7Thread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/Bee7ThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.bee7");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("Bee7Thread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/Bee7ThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.bee7");
        targetInstance.execute(runnable);
    }
}
