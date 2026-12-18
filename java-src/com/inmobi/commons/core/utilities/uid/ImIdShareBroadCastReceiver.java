package com.inmobi.commons.core.utilities.uid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ImIdShareBroadCastReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public ImIdShareBroadCastReceiver() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;-><init>()V");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_ImIdShareBroadCastReceiver_onReceive_e97fec7579dbc3d15855cc9e21a1c1b7(context, intent);
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private ImIdShareBroadCastReceiver(StartTimeStats p1) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/commons/core/utilities/uid/ImIdShareBroadCastReceiver;-><init>()V")) {
        }
    }

    public void safedk_ImIdShareBroadCastReceiver_onReceive_e97fec7579dbc3d15855cc9e21a1c1b7(Context p0, Intent p1) {
    }
}
