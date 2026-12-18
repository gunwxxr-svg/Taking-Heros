package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: inMobiSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class inMobiCameraBridge {
    public static void activityStartActivity(Context targetInstance, Intent intent) {
        Logger.d("inMobiCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/inMobiCameraBridge;->activityStartActivity(Landroid/content/Context;Landroid/content/Intent;)V");
        if (CameraBridge.isCameraEnabled(b.l) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivity(intent);
        }
    }

    public static void activityStartActivityForResult(Activity targetInstance, Intent intent, int requestCode) {
        Logger.d("inMobiCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/inMobiCameraBridge;->activityStartActivityForResult(Landroid/app/Activity;Landroid/content/Intent;I)V");
        if (CameraBridge.isCameraEnabled(b.l) || !CameraBridge.isIntentCameraAction(intent)) {
            targetInstance.startActivityForResult(intent, requestCode);
        }
    }
}
