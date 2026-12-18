package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: ChartboostSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ChartboostCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("ChartboostCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/ChartboostCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.a) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
