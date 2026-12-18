package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AppNextSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AppNextThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("AppNextThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AppNextThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.appnext");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("AppNextThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/AppNextThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.appnext");
        return targetInstance.executeOnExecutor(executor, params);
    }
}
