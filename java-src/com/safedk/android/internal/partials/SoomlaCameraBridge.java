package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SoomlaSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SoomlaCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("SoomlaCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/SoomlaCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.soomla") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
