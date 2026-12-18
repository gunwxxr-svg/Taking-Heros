package com.appnext.core;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadService extends AdsService {
    /* JADX WARN: Illegal instructions before constructor call */
    public DownloadService() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/DownloadService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/core/DownloadService;-><init>()V");
    }

    private DownloadService(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/DownloadService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/core/DownloadService;-><init>()V")) {
        }
    }
}
