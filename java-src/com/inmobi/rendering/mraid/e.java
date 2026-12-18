package com.inmobi.rendering.mraid;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MraidJsFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    private static final String c = null;
    public String a;
    public com.inmobi.commons.core.network.c b;
    private int d;
    private int e;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/e;-><clinit>()V");
            safedk_e_clinit_9100c6f6a3701414af0441391016785a();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_9100c6f6a3701414af0441391016785a() {
        c = e.class.getSimpleName();
    }

    public e(String str, int i, int i2) {
        this.a = str;
        this.d = i;
        this.e = i2;
    }
}
