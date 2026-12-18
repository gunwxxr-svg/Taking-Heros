package com.google.android.gms.auth;

import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zzu;

    /* JADX WARN: Illegal instructions before constructor call */
    GooglePlayServicesAvailabilityException(int i, String str, Intent intent) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;-><init>(ILjava/lang/String;Landroid/content/Intent;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(i, str, intent, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;-><init>(ILjava/lang/String;Landroid/content/Intent;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GooglePlayServicesAvailabilityException(int p1, String p2, Intent p3, StartTimeStats p4) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;-><init>(ILjava/lang/String;Landroid/content/Intent;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;-><init>(ILjava/lang/String;Landroid/content/Intent;)V")) {
        } else {
            super(p2, p3);
            this.zzu = p1;
        }
    }

    public int getConnectionStatusCode() {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;->getConnectionStatusCode()I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.auth")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;->getConnectionStatusCode()I");
        int iSafedk_GooglePlayServicesAvailabilityException_getConnectionStatusCode_64e1a8e7cd39ea9eaa46df5b06751cd0 = safedk_GooglePlayServicesAvailabilityException_getConnectionStatusCode_64e1a8e7cd39ea9eaa46df5b06751cd0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GooglePlayServicesAvailabilityException;->getConnectionStatusCode()I");
        return iSafedk_GooglePlayServicesAvailabilityException_getConnectionStatusCode_64e1a8e7cd39ea9eaa46df5b06751cd0;
    }

    public int safedk_GooglePlayServicesAvailabilityException_getConnectionStatusCode_64e1a8e7cd39ea9eaa46df5b06751cd0() {
        return this.zzu;
    }
}
