package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IQzoneSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IQzoneCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("IQzoneCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/IQzoneCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.IQzone") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
