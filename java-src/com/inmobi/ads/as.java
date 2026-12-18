package com.inmobi.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: NativePreLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class as extends g {
    private static final String d = null;
    private static volatile as e;
    private static final Object f = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/as;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/as;-><clinit>()V");
            safedk_as_clinit_4cc97359b07c4ced3777eb377a85650a();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/as;-><clinit>()V");
        }
    }

    static void safedk_as_clinit_4cc97359b07c4ced3777eb377a85650a() {
        d = as.class.getSimpleName();
        f = new Object();
    }

    public static as d() {
        as asVar = e;
        if (asVar == null) {
            synchronized (f) {
                asVar = e;
                if (asVar == null) {
                    asVar = new as();
                    e = asVar;
                }
            }
        }
        return asVar;
    }

    private as() {
        super(TapjoyConstants.TJC_PLUGIN_NATIVE);
    }

    @Override // com.inmobi.ads.g
    final j a(bf bfVar) {
        return null;
    }

    @Override // com.inmobi.ads.g
    final void c(bf bfVar) {
        if (b.c(this.c).a) {
            super.c(bfVar);
        }
    }

    @Override // com.inmobi.ads.g
    final void b(@NonNull final bf bfVar) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.as.1
            private j.d c;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context contextB = com.inmobi.commons.a.a.b();
                    if (contextB != null) {
                        String unused = as.d;
                        new StringBuilder("preLoadAdUnit. pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
                        if (bfVar.c == null && bfVar.b != null) {
                            HashMap map = new HashMap();
                            map.put("tp", bfVar.b);
                            bfVar.c = map;
                        }
                        this.c = new g.a(bfVar);
                        af afVarA = af.a.a(contextB, bfVar, null, 1);
                        if (afVarA == null) {
                            return;
                        }
                        afVarA.c = bfVar.d;
                        afVarA.d = bfVar.c;
                        afVarA.m = true;
                        afVarA.p = this.c;
                        afVarA.a(true);
                    }
                } catch (Exception e2) {
                    String unused2 = as.d;
                    new StringBuilder("SDK encountered an unexpected error preloading ad units; ").append(e2.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                }
            }
        });
    }
}
