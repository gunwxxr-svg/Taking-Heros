package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: ironSourceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ironSourceCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("ironSourceCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/ironSourceCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.e) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
