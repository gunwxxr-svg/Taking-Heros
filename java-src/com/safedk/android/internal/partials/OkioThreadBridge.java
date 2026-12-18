package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: OkioSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class OkioThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("OkioThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/OkioThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("okio");
        targetInstance.start();
    }
}
