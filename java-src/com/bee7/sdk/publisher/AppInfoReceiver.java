package com.bee7.sdk.publisher;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AppInfoReceiver extends BroadcastReceiver implements NonObfuscatable {
    private AppInfoReceiverController notification;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppInfoReceiver() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppInfoReceiver(AppInfoReceiverController notification) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>(Lcom/bee7/sdk/publisher/AppInfoReceiverController;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(notification, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>(Lcom/bee7/sdk/publisher/AppInfoReceiverController;)V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppInfoReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/AppInfoReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_AppInfoReceiver_onReceive_a958051273db8dcc78168ba3f14996c7(context, intent);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppInfoReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private AppInfoReceiver(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>()V")) {
        }
    }

    private AppInfoReceiver(AppInfoReceiverController p1, StartTimeStats p2) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>(Lcom/bee7/sdk/publisher/AppInfoReceiverController;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/AppInfoReceiver;-><init>(Lcom/bee7/sdk/publisher/AppInfoReceiverController;)V")) {
            this.notification = p1;
        }
    }

    public void safedk_AppInfoReceiver_onReceive_a958051273db8dcc78168ba3f14996c7(Context p0, Intent p1) {
        com.bee7.sdk.common.util.Logger.debug("AppInfoReceiver", "Received broadcast", new Object[0]);
        if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals("android.intent.action.PACKAGE_ADDED") && this.notification != null) {
            this.notification.packageAdded();
        }
    }
}
