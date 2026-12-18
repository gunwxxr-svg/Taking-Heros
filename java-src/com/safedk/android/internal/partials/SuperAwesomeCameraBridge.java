package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SuperAwesomeSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SuperAwesomeCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("SuperAwesomeCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/SuperAwesomeCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("tv.superawesome") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
