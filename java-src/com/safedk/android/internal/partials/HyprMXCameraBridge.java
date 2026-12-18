package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: HyprMXSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class HyprMXCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("HyprMXCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/HyprMXCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.hyprmx") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }

    public static void activityStartActivityForResult(Activity targetInstance, Intent intent, int requestCode) {
        Logger.d("HyprMXCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/HyprMXCameraBridge;->activityStartActivityForResult(Landroid/app/Activity;Landroid/content/Intent;I)V");
        if (CameraBridge.isCameraEnabled("com.hyprmx") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivityForResult(intent, requestCode);
        }
    }
}
