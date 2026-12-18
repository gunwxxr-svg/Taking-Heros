package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Intent;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GooglePlusSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GooglePlusCameraBridge {
    public static void activityStartActivityForResult(Activity targetInstance, Intent intent, int requestCode) {
        Logger.d("GooglePlusCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/GooglePlusCameraBridge;->activityStartActivityForResult(Landroid/app/Activity;Landroid/content/Intent;I)V");
        if (CameraBridge.isCameraEnabled("com.google.android.gms.plus") || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivityForResult(intent, requestCode);
        }
    }
}
