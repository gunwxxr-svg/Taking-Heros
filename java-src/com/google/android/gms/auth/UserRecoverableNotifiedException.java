package com.google.android.gms.auth;

import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class UserRecoverableNotifiedException extends GoogleAuthException {
    /* JADX WARN: Illegal instructions before constructor call */
    @VisibleForTesting
    public UserRecoverableNotifiedException(String str) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/UserRecoverableNotifiedException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/UserRecoverableNotifiedException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UserRecoverableNotifiedException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/UserRecoverableNotifiedException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/UserRecoverableNotifiedException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
