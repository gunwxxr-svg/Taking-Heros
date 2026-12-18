package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VungleThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("VungleThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/VungleThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.b);
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("VungleThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/VungleThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.b);
        return targetInstance.execute(params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("VungleThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/VungleThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.b);
        targetInstance.execute(runnable);
    }
}
