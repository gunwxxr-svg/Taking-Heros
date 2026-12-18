package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AdColonySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AdColonyThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("AdColonyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AdColonyThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.f);
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("AdColonyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AdColonyThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.f);
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("AdColonyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AdColonyThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.f);
        return targetInstance.executeOnExecutor(executor, params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("AdColonyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AdColonyThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.f);
        targetInstance.execute(runnable);
    }
}
