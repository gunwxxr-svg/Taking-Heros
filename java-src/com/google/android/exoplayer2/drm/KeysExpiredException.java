package com.google.android.exoplayer2.drm;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class KeysExpiredException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public KeysExpiredException() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/KeysExpiredException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/drm/KeysExpiredException;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private KeysExpiredException(StartTimeStats p1) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/KeysExpiredException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/drm/KeysExpiredException;-><init>()V")) {
            return;
        }
    }
}
