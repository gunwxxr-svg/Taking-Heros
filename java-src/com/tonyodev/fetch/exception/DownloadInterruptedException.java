package com.tonyodev.fetch.exception;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.BuildConfig;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadInterruptedException extends RuntimeException {
    private int errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public DownloadInterruptedException(String message, int errorCode) {
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/DownloadInterruptedException;-><init>(Ljava/lang/String;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, errorCode, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/exception/DownloadInterruptedException;-><init>(Ljava/lang/String;I)V");
    }

    public int getErrorCode() {
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/DownloadInterruptedException;->getErrorCode()I");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/exception/DownloadInterruptedException;->getErrorCode()I");
        int iSafedk_DownloadInterruptedException_getErrorCode_ecb904585e4fc2ea1d1c7b241c6ff8e4 = safedk_DownloadInterruptedException_getErrorCode_ecb904585e4fc2ea1d1c7b241c6ff8e4();
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/exception/DownloadInterruptedException;->getErrorCode()I");
        return iSafedk_DownloadInterruptedException_getErrorCode_ecb904585e4fc2ea1d1c7b241c6ff8e4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DownloadInterruptedException(String p1, int p2, StartTimeStats p3) {
        super("SafeDK: SDK com.tonyodev.fetch has been disabled");
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/DownloadInterruptedException;-><init>(Ljava/lang/String;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/exception/DownloadInterruptedException;-><init>(Ljava/lang/String;I)V")) {
        } else {
            super(p1);
            this.errorCode = p2;
        }
    }

    public int safedk_DownloadInterruptedException_getErrorCode_ecb904585e4fc2ea1d1c7b241c6ff8e4() {
        return this.errorCode;
    }
}
