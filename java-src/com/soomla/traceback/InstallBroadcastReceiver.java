package com.soomla.traceback;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.i.s;
import com.soomla.traceback.i.v;

/* JADX INFO: loaded from: classes2.dex */
public class InstallBroadcastReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public InstallBroadcastReceiver() {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/InstallBroadcastReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/soomla/traceback/InstallBroadcastReceiver;-><init>()V");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/InstallBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/InstallBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_InstallBroadcastReceiver_onReceive_90ca9228dbc6a687574a41b2441e24b0(context, intent);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/InstallBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private InstallBroadcastReceiver(StartTimeStats p1) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/InstallBroadcastReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/InstallBroadcastReceiver;-><init>()V")) {
        }
    }

    public void safedk_InstallBroadcastReceiver_onReceive_90ca9228dbc6a687574a41b2441e24b0(Context p0, Intent p1) {
        s.m1210();
        v.m1300(p0, p1);
    }
}
