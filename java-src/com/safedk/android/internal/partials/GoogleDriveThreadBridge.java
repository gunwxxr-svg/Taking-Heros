package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GoogleDriveSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleDriveThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("GoogleDriveThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleDriveThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.google.android.gms.drive");
        targetInstance.start();
    }
}
