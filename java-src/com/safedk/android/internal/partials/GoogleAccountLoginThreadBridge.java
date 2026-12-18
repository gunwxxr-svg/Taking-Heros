package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GoogleAccountLoginSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleAccountLoginThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("GoogleAccountLoginThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleAccountLoginThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.google.android.gms.auth");
        targetInstance.start();
    }
}
