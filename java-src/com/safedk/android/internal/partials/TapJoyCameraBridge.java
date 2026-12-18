package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("TapJoyCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/TapJoyCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.m) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }

    public static void activityStartActivityForResult(Activity targetInstance, Intent intent, int requestCode) {
        Logger.d("TapJoyCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/TapJoyCameraBridge;->activityStartActivityForResult(Landroid/app/Activity;Landroid/content/Intent;I)V");
        if (CameraBridge.isCameraEnabled(b.m) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivityForResult(intent, requestCode);
        }
    }
}
