package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GoogleInAppBillingSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleInAppBillingThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("GoogleInAppBillingThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/GoogleInAppBillingThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.android.vending.billing");
        targetInstance.start();
    }
}
