package com.bee7.sdk.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class RewardingService extends Service {
    /* JADX WARN: Illegal instructions before constructor call */
    public RewardingService() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/service/RewardingService;-><init>()V");
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/service/RewardingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_RewardingService_onBind_1cef363fe0adf9f45aed045f980ab818 = safedk_RewardingService_onBind_1cef363fe0adf9f45aed045f980ab818(intent);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/service/RewardingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_RewardingService_onBind_1cef363fe0adf9f45aed045f980ab818;
    }

    private RewardingService(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/service/RewardingService;-><init>()V")) {
        }
    }

    @Nullable
    public IBinder safedk_RewardingService_onBind_1cef363fe0adf9f45aed045f980ab818(Intent p0) {
        return null;
    }
}
