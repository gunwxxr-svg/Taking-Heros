package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: Bee7SourceFile */
/* JADX INFO: loaded from: classes.dex */
public class Bee7CameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("Bee7Camera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/Bee7CameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.bee7") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
