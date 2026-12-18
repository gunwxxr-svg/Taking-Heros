package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AppNextSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AppNextCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("AppNextCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/AppNextCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.appnext") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
