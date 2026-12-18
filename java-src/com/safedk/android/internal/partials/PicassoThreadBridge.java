package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PicassoSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class PicassoThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("PicassoThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/PicassoThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.squareup.picasso");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("PicassoThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/PicassoThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.squareup.picasso");
        targetInstance.execute(runnable);
    }
}
