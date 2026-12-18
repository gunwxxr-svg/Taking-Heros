package com.google.android.exoplayer2.drm;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class UnsupportedDrmException extends Exception {
    public static final int REASON_INSTANTIATION_ERROR = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedDrmException(int reason) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedDrmException(int reason, Exception cause) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnsupportedDrmException(int p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(I)V")) {
            this.reason = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnsupportedDrmException(int p1, Exception p2, StartTimeStats p3) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/drm/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V")) {
        } else {
            super(p2);
            this.reason = p1;
        }
    }
}
