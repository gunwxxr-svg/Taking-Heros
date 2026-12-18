package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MintegralSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MintegralCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("MintegralCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/MintegralCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.mintegral.msdk") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
