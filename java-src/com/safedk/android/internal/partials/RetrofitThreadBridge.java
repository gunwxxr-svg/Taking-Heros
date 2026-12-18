package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RetrofitSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class RetrofitThreadBridge {
    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("RetrofitThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/RetrofitThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("retrofit2");
        targetInstance.execute(runnable);
    }
}
