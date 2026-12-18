package com.google.android.exoplayer2.drm;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DecryptionException extends Exception {
    public final int errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public DecryptionException(int errorCode, String message) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/DecryptionException;-><init>(ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(errorCode, message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/drm/DecryptionException;-><init>(ILjava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DecryptionException(int p1, String p2, StartTimeStats p3) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/DecryptionException;-><init>(ILjava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/drm/DecryptionException;-><init>(ILjava/lang/String;)V")) {
        } else {
            super(p2);
            this.errorCode = p1;
        }
    }
}
