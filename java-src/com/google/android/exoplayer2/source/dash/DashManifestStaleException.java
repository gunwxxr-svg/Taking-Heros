package com.google.android.exoplayer2.source.dash;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class DashManifestStaleException extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DashManifestStaleException() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/dash/DashManifestStaleException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/dash/DashManifestStaleException;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DashManifestStaleException(StartTimeStats p1) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/dash/DashManifestStaleException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/source/dash/DashManifestStaleException;-><init>()V")) {
            return;
        }
    }
}
