package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: OkHttpSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class OkHttpThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("OkHttpThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/OkHttpThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("okhttp3");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("OkHttpThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/OkHttpThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("okhttp3");
        targetInstance.execute(runnable);
    }
}
