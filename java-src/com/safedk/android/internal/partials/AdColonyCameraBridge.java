package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: AdColonySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AdColonyCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("AdColonyCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/AdColonyCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.f) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
