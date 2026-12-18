package com.google.android.gms.auth;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class GoogleAuthException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public GoogleAuthException() {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GoogleAuthException;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GoogleAuthException(StartTimeStats p1) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/GoogleAuthException;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GoogleAuthException(String str) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GoogleAuthException(String str, Throwable th) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, th, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GoogleAuthException(Throwable th) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(th, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GoogleAuthException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GoogleAuthException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GoogleAuthException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.gms.auth has been disabled");
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/GoogleAuthException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
