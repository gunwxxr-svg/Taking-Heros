package com.inmobi.signals;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CarbWorker.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static final String a = null;
    private q.a b;
    private boolean c = false;
    private a d = new a();
    private e e = new e();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/g;-><clinit>()V");
            safedk_g_clinit_3601c3e6ffb196c8e5b04df84589a3d2();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/g;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean c(g gVar) {
        gVar.c = false;
        return false;
    }

    static void safedk_g_clinit_3601c3e6ffb196c8e5b04df84589a3d2() {
        a = g.class.getSimpleName();
    }

    g() {
    }

    public final synchronized void a(q.a aVar) {
        boolean z = true;
        synchronized (this) {
            this.b = aVar;
            if (!this.c) {
                long jB = this.d.a.b("carb_last_update_ts", 0L);
                if (jB != 0 && System.currentTimeMillis() - jB < this.b.d * 1000) {
                    z = false;
                }
                if (z) {
                    this.c = true;
                    inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.signals.g.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c cVarA = g.a(g.this);
                            if (!cVarA.a) {
                                g.this.d.a.a("carb_last_update_ts", System.currentTimeMillis());
                                if (!(cVarA.d == 0)) {
                                    g.a(g.this, cVarA, g.a(cVarA.b));
                                }
                            }
                            g.c(g.this);
                        }
                    }));
                }
            }
        }
    }

    private static boolean a(String str) {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            contextB.getPackageManager().getPackageInfo(str, 256);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    static /* synthetic */ c a(g gVar) {
        b bVar = new b(gVar.b.b, gVar.b.e, gVar.b.f, p.a().d());
        bVar.u = gVar.b.h;
        bVar.p = gVar.b.g * 1000;
        bVar.q = gVar.b.g * 1000;
        return e.a(bVar);
    }

    static /* synthetic */ List a(List list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return arrayList;
            }
            if (!a(((d) list.get(i2)).a)) {
                arrayList.add(list.get(i2));
            }
            i = i2 + 1;
        }
    }

    static /* synthetic */ void a(g gVar, c cVar, List list) {
        f fVar = new f(gVar.b.c, gVar.b.e, gVar.b.f, p.a().d(), list, cVar);
        fVar.p = gVar.b.g * 1000;
        fVar.q = gVar.b.g * 1000;
        e.a(fVar);
    }
}
