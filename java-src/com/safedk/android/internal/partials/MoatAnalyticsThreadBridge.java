package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MoatAnalyticsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MoatAnalyticsThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("MoatAnalyticsThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoatAnalyticsThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.moat.analytics");
        targetInstance.start();
    }

    public static void asyncTaskExecute(Runnable runnable) {
        Logger.d("MoatAnalyticsThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/MoatAnalyticsThreadBridge;->asyncTaskExecute(Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.moat.analytics");
        AsyncTask.execute(runnable);
    }
}
