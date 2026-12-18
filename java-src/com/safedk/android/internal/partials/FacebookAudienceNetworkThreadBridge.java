package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FacebookAudienceNetworkSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FacebookAudienceNetworkThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("FacebookAudienceNetworkThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.facebook.ads");
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("FacebookAudienceNetworkThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.facebook.ads");
        return targetInstance.execute(params);
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecuteOnExecutor(AsyncTask targetInstance, Executor executor, Object... params) {
        Logger.d("FacebookAudienceNetworkThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkThreadBridge;->asyncTaskExecuteOnExecutor(Landroid/os/AsyncTask;Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.facebook.ads");
        return targetInstance.executeOnExecutor(executor, params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("FacebookAudienceNetworkThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.facebook.ads");
        targetInstance.execute(runnable);
    }
}
