package com.tapjoy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.gd;

/* JADX INFO: loaded from: classes4.dex */
public class GCMReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public GCMReceiver() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/GCMReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/GCMReceiver;-><init>()V");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/GCMReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/GCMReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_GCMReceiver_onReceive_a964a7e70a242c561489333d98b1703a(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/GCMReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private GCMReceiver(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/GCMReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/GCMReceiver;-><init>()V")) {
        }
    }

    public void safedk_GCMReceiver_onReceive_a964a7e70a242c561489333d98b1703a(Context p0, Intent p1) {
        boolean zA = gd.b(p0).a(p1);
        if (isOrderedBroadcast()) {
            setResult(-1, null, null);
            if (zA) {
                abortBroadcast();
            }
        }
    }
}
