package com.google.android.exoplayer2.upstream;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceException extends IOException {
    public static final int POSITION_OUT_OF_RANGE = 0;
    public final int reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public DataSourceException(int reason) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/DataSourceException;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/DataSourceException;-><init>(I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DataSourceException(int p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/DataSourceException;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/upstream/DataSourceException;-><init>(I)V")) {
            this.reason = p1;
        }
    }
}
