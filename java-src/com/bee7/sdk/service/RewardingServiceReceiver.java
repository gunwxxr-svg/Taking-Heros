package com.bee7.sdk.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class RewardingServiceReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public RewardingServiceReceiver() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingServiceReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/service/RewardingServiceReceiver;-><init>()V");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingServiceReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/service/RewardingServiceReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_RewardingServiceReceiver_onReceive_cdbfa321f00e664c51220f1286a98a9e(context, intent);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/service/RewardingServiceReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private RewardingServiceReceiver(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/service/RewardingServiceReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/service/RewardingServiceReceiver;-><init>()V")) {
        }
    }

    public void safedk_RewardingServiceReceiver_onReceive_cdbfa321f00e664c51220f1286a98a9e(Context p0, Intent p1) {
    }
}
