package com.google.android.gms.auth;

import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class UserRecoverableAuthException extends GoogleAuthException {
    private final Intent mIntent;

    /* JADX WARN: Illegal instructions before constructor call */
    public UserRecoverableAuthException(String str, Intent intent) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Ljava/lang/String;Landroid/content/Intent;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, intent, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Ljava/lang/String;Landroid/content/Intent;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UserRecoverableAuthException(String p1, Intent p2, StartTimeStats p3) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Ljava/lang/String;Landroid/content/Intent;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/UserRecoverableAuthException;-><init>(Ljava/lang/String;Landroid/content/Intent;)V")) {
        } else {
            super(p1);
            this.mIntent = p2;
        }
    }

    public Intent getIntent() {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/UserRecoverableAuthException;->getIntent()Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.auth")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/UserRecoverableAuthException;->getIntent()Landroid/content/Intent;");
        Intent intentSafedk_UserRecoverableAuthException_getIntent_1c5c6427256b8e7fc1543ebbaef7a6a6 = safedk_UserRecoverableAuthException_getIntent_1c5c6427256b8e7fc1543ebbaef7a6a6();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/UserRecoverableAuthException;->getIntent()Landroid/content/Intent;");
        return intentSafedk_UserRecoverableAuthException_getIntent_1c5c6427256b8e7fc1543ebbaef7a6a6;
    }

    public Intent safedk_UserRecoverableAuthException_getIntent_1c5c6427256b8e7fc1543ebbaef7a6a6() {
        if (this.mIntent == null) {
            return null;
        }
        return new Intent(this.mIntent);
    }
}
