package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PollingVisibilityTracker.java */
/* JADX INFO: loaded from: classes.dex */
class bh extends ca {
    private static final String d = null;

    @Nullable
    private b.k e;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bh;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bh;-><clinit>()V");
            safedk_bh_clinit_e13039a7f9b9b58de5ca45ed4fc1d894();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bh;-><clinit>()V");
        }
    }

    static void safedk_bh_clinit_e13039a7f9b9b58de5ca45ed4fc1d894() {
        d = bh.class.getSimpleName();
    }

    bh(@NonNull ca.a aVar, @Nullable b.k kVar) {
        super(aVar);
        this.e = kVar;
    }

    @Override // com.inmobi.ads.ca
    protected final int a() {
        if (this.e == null) {
            return 100;
        }
        return this.e.c;
    }

    @Override // com.inmobi.ads.ca
    protected final void b() {
        g();
    }
}
