package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MoPubSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MoPubThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("MoPubThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoPubThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.mopub");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("MoPubThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoPubThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.mopub");
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("MoPubThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoPubThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.mopub");
        return targetInstance.executeOnExecutor(executor, params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("MoPubThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoPubThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.mopub");
        targetInstance.execute(runnable);
    }
}
