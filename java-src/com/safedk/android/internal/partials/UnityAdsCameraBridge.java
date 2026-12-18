package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: UnityAdsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("UnityAdsCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/UnityAdsCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.unity3d.ads") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
