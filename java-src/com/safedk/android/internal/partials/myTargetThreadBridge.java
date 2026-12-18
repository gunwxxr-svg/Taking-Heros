package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: myTargetSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class myTargetThreadBridge {
    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("myTargetThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/myTargetThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport("com.my.target");
        targetInstance.execute(runnable);
    }
}
