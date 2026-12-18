package com.inmobi.signals;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX INFO: compiled from: IceNetworkRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends com.inmobi.commons.core.network.c {
    private static final String c = null;
    int a;
    int b;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/k;-><clinit>()V");
            safedk_k_clinit_2397b2e9f02b96d34a60d5f059b07fdf();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/k;-><clinit>()V");
        }
    }

    static void safedk_k_clinit_2397b2e9f02b96d34a60d5f059b07fdf() {
        c = k.class.getSimpleName();
    }

    k(String str, int i, int i2, com.inmobi.commons.core.utilities.uid.d dVar, l lVar) {
        super(Values.POST, str, true, dVar);
        this.a = i;
        this.b = i2;
        this.m.put("payload", lVar.a().toString());
    }
}
