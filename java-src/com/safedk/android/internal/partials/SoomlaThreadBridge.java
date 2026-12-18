package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SoomlaSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SoomlaThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("SoomlaThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SoomlaThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.soomla");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("SoomlaThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SoomlaThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.soomla");
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("SoomlaThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SoomlaThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.soomla");
        return targetInstance.executeOnExecutor(executor, params);
    }
}
