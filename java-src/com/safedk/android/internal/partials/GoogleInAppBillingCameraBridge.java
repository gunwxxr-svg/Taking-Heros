package com.safedk.android.internal.partials;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GoogleInAppBillingSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleInAppBillingCameraBridge {
    public static void activityStartIntentSenderForResult(Activity targetInstance, IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        Logger.d("GoogleInAppBillingCamera|SafeDK: Partial-Camera> Lcom/safedk/android/internal/partials/GoogleInAppBillingCameraBridge;->activityStartIntentSenderForResult(Landroid/app/Activity;Landroid/content/IntentSender;ILandroid/content/Intent;III)V");
        if (CameraBridge.isCameraEnabled("com.android.vending.billing") || !CameraBridge.isIntentCameraAction(fillInIntent)) {
            targetInstance.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
        }
    }
}
