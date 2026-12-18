package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MintegralSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MintegralThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("MintegralThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MintegralThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.mintegral.msdk");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("MintegralThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MintegralThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.mintegral.msdk");
        return targetInstance.execute(params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("MintegralThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MintegralThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.mintegral.msdk");
        targetInstance.execute(runnable);
    }
}
