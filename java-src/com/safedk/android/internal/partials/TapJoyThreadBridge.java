package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("TapJoyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/TapJoyThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.m);
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("TapJoyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/TapJoyThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.m);
        return targetInstance.execute(params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("TapJoyThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/TapJoyThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.m);
        targetInstance.execute(runnable);
    }
}
