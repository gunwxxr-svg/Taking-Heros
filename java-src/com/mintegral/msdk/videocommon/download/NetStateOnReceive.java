package com.mintegral.msdk.videocommon.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NetStateOnReceive extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public NetStateOnReceive() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_NetStateOnReceive_onReceive_66b462aff64be1eac816c0de429c1bd2(context, intent);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private NetStateOnReceive(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/download/NetStateOnReceive;-><init>()V")) {
        }
    }

    public void safedk_NetStateOnReceive_onReceive_66b462aff64be1eac816c0de429c1bd2(Context p0, Intent p1) {
        try {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) p0.getSystemService("connectivity"));
                if (networkInfoConnectivityManagerGetActiveNetworkInfo != null && MintegralNetworkBridge.networkInfoIsAvailable(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                    if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 1) {
                        c.getInstance().b(true);
                    } else if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 0) {
                        c.getInstance().a();
                    }
                } else {
                    c.getInstance().a(false);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
