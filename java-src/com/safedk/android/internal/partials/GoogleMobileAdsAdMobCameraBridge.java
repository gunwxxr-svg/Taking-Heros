package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: GoogleMobileAdsAdMobSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleMobileAdsAdMobCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("GoogleMobileAdsAdMobCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/GoogleMobileAdsAdMobCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.j) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
