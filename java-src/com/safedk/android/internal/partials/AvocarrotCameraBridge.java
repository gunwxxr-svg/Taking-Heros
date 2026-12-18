package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AvocarrotSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AvocarrotCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("AvocarrotCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/AvocarrotCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.avocarrot") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
