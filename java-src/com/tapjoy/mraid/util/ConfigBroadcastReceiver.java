package com.tapjoy.mraid.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.mraid.controller.Display;

/* JADX INFO: loaded from: classes.dex */
public class ConfigBroadcastReceiver extends BroadcastReceiver {
    private Display a;
    private int b;

    /* JADX WARN: Illegal instructions before constructor call */
    public ConfigBroadcastReceiver(Display mraidDisplayController) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Display;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(mraidDisplayController, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Display;)V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_ConfigBroadcastReceiver_onReceive_dbe4dfd9dda3a122fc81e33a78ef089a(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private ConfigBroadcastReceiver(Display p1, StartTimeStats p2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Display;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/util/ConfigBroadcastReceiver;-><init>(Lcom/tapjoy/mraid/controller/Display;)V")) {
            this.a = p1;
            this.b = this.a.getOrientation();
        }
    }

    public void safedk_ConfigBroadcastReceiver_onReceive_dbe4dfd9dda3a122fc81e33a78ef089a(Context p0, Intent p1) {
        int orientation;
        if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals("android.intent.action.CONFIGURATION_CHANGED") && (orientation = this.a.getOrientation()) != this.b) {
            this.b = orientation;
            this.a.onOrientationChanged(this.b);
        }
    }
}
