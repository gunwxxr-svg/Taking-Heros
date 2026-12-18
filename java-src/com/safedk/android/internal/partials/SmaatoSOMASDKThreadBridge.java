package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SmaatoSOMASDKSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SmaatoSOMASDKThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("SmaatoSOMASDKThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SmaatoSOMASDKThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.smaato");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("SmaatoSOMASDKThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SmaatoSOMASDKThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.smaato");
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("SmaatoSOMASDKThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/SmaatoSOMASDKThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.smaato");
        return targetInstance.executeOnExecutor(executor, params);
    }
}
