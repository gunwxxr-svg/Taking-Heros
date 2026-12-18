package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VungleCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("VungleCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/VungleCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.b) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
