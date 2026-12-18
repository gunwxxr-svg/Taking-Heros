package com.google.android.exoplayer2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalSeekPositionException(Timeline timeline, int windowIndex, long positionMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/IllegalSeekPositionException;-><init>(Lcom/google/android/exoplayer2/Timeline;IJ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(timeline, windowIndex, positionMs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/IllegalSeekPositionException;-><init>(Lcom/google/android/exoplayer2/Timeline;IJ)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IllegalSeekPositionException(Timeline p1, int p2, long p3, StartTimeStats p5) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/IllegalSeekPositionException;-><init>(Lcom/google/android/exoplayer2/Timeline;IJ)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/IllegalSeekPositionException;-><init>(Lcom/google/android/exoplayer2/Timeline;IJ)V")) {
            return;
        }
        this.timeline = p1;
        this.windowIndex = p2;
        this.positionMs = p3;
    }
}
