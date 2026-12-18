package com.inmobi.signals;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SessionManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {
    private static final String g = null;
    private static o h;
    private static Object i;
    long a = 0;
    long b = 0;
    long c = 0;
    long d = 0;
    long e = 0;
    long f = 0;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/o;-><clinit>()V");
            safedk_o_clinit_9ea2a1774908abf7b4e3d816cd164d86();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/o;-><clinit>()V");
        }
    }

    static void safedk_o_clinit_9ea2a1774908abf7b4e3d816cd164d86() {
        g = o.class.getSimpleName();
        i = new Object();
    }

    public static o a() {
        o oVar = h;
        if (oVar == null) {
            synchronized (i) {
                oVar = h;
                if (oVar == null) {
                    oVar = new o();
                    h = oVar;
                }
            }
        }
        return oVar;
    }

    private o() {
    }

    static com.inmobi.commons.core.utilities.b.h b() {
        if (p.a().a.a.b()) {
            return com.inmobi.commons.core.utilities.b.h.a();
        }
        return null;
    }

    public final void a(long j) {
        switch (com.inmobi.commons.core.utilities.b.b.a()) {
            case 0:
                this.c += j;
                break;
            case 1:
                this.a += j;
                break;
        }
    }

    public final void b(long j) {
        switch (com.inmobi.commons.core.utilities.b.b.a()) {
            case 0:
                this.d += j;
                break;
            case 1:
                this.b += j;
                break;
        }
    }

    public final void c(long j) {
        this.e += j;
    }
}
