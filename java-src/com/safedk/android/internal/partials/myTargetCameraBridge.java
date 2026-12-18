package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: myTargetSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class myTargetCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("myTargetCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/myTargetCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.my.target") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
