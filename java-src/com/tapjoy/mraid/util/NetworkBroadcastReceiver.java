package com.tapjoy.mraid.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.mraid.controller.Network;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkBroadcastReceiver extends BroadcastReceiver {
    private Network a;

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkBroadcastReceiver(Network mraidNetworkController) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Network;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(mraidNetworkController, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Network;)V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_NetworkBroadcastReceiver_onReceive_407c585936acb88150ba5ec138a9fde1(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private NetworkBroadcastReceiver(Network p1, StartTimeStats p2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Network;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/util/NetworkBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Network;)V")) {
            this.a = p1;
        }
    }

    public void safedk_NetworkBroadcastReceiver_onReceive_407c585936acb88150ba5ec138a9fde1(Context p0, Intent p1) {
        if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            this.a.onConnectionChanged();
        }
    }
}
