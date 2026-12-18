package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: HyprMXSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class HyprMXThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("HyprMXThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/HyprMXThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.hyprmx");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("HyprMXThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/HyprMXThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.hyprmx");
        return targetInstance.executeOnExecutor(executor, params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("HyprMXThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/HyprMXThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.hyprmx");
        targetInstance.execute(runnable);
    }
}
