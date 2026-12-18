package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: GoogleMobileAdsAdMobSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleMobileAdsAdMobThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("GoogleMobileAdsAdMobThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleMobileAdsAdMobThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.j);
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("GoogleMobileAdsAdMobThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleMobileAdsAdMobThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.j);
        return targetInstance.execute(params);
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("GoogleMobileAdsAdMobThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleMobileAdsAdMobThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.j);
        targetInstance.execute(runnable);
    }
}
