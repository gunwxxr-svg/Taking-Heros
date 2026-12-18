package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: UnityAdsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsThreadBridge {
    public static void threadStart(Thread targetInstance) {
        Logger.d("UnityAdsThread|SafeDK: Partial-Thread> Lcom/safedk/android/internal/partials/UnityAdsThreadBridge;->threadStart(Ljava/lang/Thread;)V");
        ThreadBridge.sendThreadReport("com.unity3d.ads");
        targetInstance.start();
    }
}
