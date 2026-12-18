package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ChartboostSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ChartboostThreadBridge {
    public static void executorExecute(Executor targetInstance, Runnable runnable) {
        Logger.d("ChartboostThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/ChartboostThreadBridge;->executorExecute(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V");
        ThreadBridge.sendThreadReport(b.a);
        targetInstance.execute(runnable);
    }
}
