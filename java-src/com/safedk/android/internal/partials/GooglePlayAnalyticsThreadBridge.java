package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: GooglePlayAnalyticsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GooglePlayAnalyticsThreadBridge {
    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("GooglePlayAnalyticsThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GooglePlayAnalyticsThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.google.android.gms.analytics");
        targetInstance.execute(runnable);
    }
}
