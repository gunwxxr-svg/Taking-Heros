package com.bee7.sdk.adunit.exoplayer;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class UnsupportedDrmException extends Exception {
    public static final int REASON_NO_DRM = 0;
    public static final int REASON_UNKNOWN = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedDrmException(int reason) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedDrmException(int reason, Exception cause) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnsupportedDrmException(int p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(I)V")) {
            this.reason = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnsupportedDrmException(int p1, Exception p2, StartTimeStats p3) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/adunit/exoplayer/UnsupportedDrmException;-><init>(ILjava/lang/Exception;)V")) {
        } else {
            super(p2);
            this.reason = p1;
        }
    }
}
