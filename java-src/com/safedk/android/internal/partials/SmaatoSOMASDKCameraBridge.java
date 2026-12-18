package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SmaatoSOMASDKSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SmaatoSOMASDKCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("SmaatoSOMASDKCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/SmaatoSOMASDKCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled("com.smaato") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }

    public static void activityStartActivityForResult(Activity targetInstance, Intent intent, int requestCode) {
        Logger.d("SmaatoSOMASDKCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/SmaatoSOMASDKCameraBridge;->activityStartActivityForResult(Landroid/app/Activity;Landroid/content/Intent;I)V");
        if (CameraBridge.isCameraEnabled("com.smaato") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivityForResult(intent, requestCode);
        }
    }
}
