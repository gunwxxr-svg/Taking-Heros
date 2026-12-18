package com.safedk.android.internal.partials;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FacebookAudienceNetworkSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FacebookAudienceNetworkCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("FacebookAudienceNetworkCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.facebook.ads") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }
}
