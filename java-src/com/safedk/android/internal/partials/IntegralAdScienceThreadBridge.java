package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: IntegralAdScienceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IntegralAdScienceThreadBridge {
    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("IntegralAdScienceThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/IntegralAdScienceThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.integralads");
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("IntegralAdScienceThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/IntegralAdScienceThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.integralads");
        return targetInstance.executeOnExecutor(executor, params);
    }
}
