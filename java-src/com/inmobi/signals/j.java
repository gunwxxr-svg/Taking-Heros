package com.inmobi.signals;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IceNetworkClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class j {
    private static final String a = null;
    private k b;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/j;-><clinit>()V");
            safedk_j_clinit_532fdb866fba589a42828b167850ea49();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_532fdb866fba589a42828b167850ea49() {
        a = j.class.getSimpleName();
    }

    j(k kVar) {
        this.b = kVar;
    }
}
