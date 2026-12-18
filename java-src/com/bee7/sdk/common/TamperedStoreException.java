package com.bee7.sdk.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class TamperedStoreException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public TamperedStoreException() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/TamperedStoreException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/TamperedStoreException;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TamperedStoreException(StartTimeStats p1) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/TamperedStoreException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/TamperedStoreException;-><init>()V")) {
            return;
        }
    }
}
