package com.safedk.android.internal.partials;

import android.os.AsyncTask;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: ironSourceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ironSourceThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("ironSourceThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/ironSourceThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport(b.e);
        targetInstance.start();
    }

    public static AsyncTask<Object, Object, Object> asyncTaskExecute(AsyncTask targetInstance, Object... params) {
        Logger.d("ironSourceThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/ironSourceThreadBridge;->asyncTaskExecute(Landroid/os/AsyncTask;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport(b.e);
        return targetInstance.execute(params);
    }
}
