package com.inmobi.ads;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AdNetworkClient.java */
/* JADX INFO: loaded from: classes2.dex */
final class d implements com.inmobi.commons.core.network.a.InterfaceC0097a {
    private static final String a = null;
    private e b;
    private a c;
    private long d = 0;

    /* JADX INFO: compiled from: AdNetworkClient.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void a(f fVar);

        void b(f fVar);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/d;-><clinit>()V");
            safedk_d_clinit_abc9a90987e8b627fe46e0fdc8b0cf90();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_abc9a90987e8b627fe46e0fdc8b0cf90() {
        a = d.class.getSimpleName();
    }

    public d(e eVar, a aVar) {
        this.b = eVar;
        this.c = aVar;
    }

    public final void a() {
        this.d = SystemClock.elapsedRealtime();
        new com.inmobi.commons.core.network.a(this.b, this).a();
    }

    @Override // com.inmobi.commons.core.network.a.InterfaceC0097a
    public final void a(com.inmobi.commons.core.network.d dVar) {
        f fVar = new f(this.b, dVar);
        try {
            com.inmobi.signals.o.a().a(this.b.e());
            com.inmobi.signals.o.a().b(dVar.c());
            com.inmobi.signals.o.a().c(SystemClock.elapsedRealtime() - this.d);
            this.c.a(fVar);
        } catch (Exception e) {
            new StringBuilder("Handling ad fetch success encountered an unexpected error: ").append(e.getMessage());
        }
    }

    @Override // com.inmobi.commons.core.network.a.InterfaceC0097a
    public final void b(com.inmobi.commons.core.network.d dVar) {
        f fVar = new f(this.b, dVar);
        new StringBuilder("Ad fetch failed:").append(fVar.a.b.b);
        try {
            com.inmobi.signals.o.a().a(this.b.e());
            com.inmobi.signals.o.a().b(dVar.c());
            this.c.b(fVar);
        } catch (Exception e) {
            new StringBuilder("Handling ad fetch failed encountered an unexpected error: ").append(e.getMessage());
        }
    }
}
