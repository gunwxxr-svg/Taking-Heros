package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: GoogleCloudMessagingSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleCloudMessagingThreadBridge {
    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("GoogleCloudMessagingThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleCloudMessagingThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.google.android.gms.gcm");
        targetInstance.execute(runnable);
    }
}
