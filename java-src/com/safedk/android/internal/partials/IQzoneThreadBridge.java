package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: IQzoneSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IQzoneThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("IQzoneThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/IQzoneThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.IQzone");
        targetInstance.start();
    }

    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("IQzoneThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/IQzoneThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.IQzone");
        targetInstance.execute(runnable);
    }
}
