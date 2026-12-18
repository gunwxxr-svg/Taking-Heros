package com.inmobi.signals;

import android.content.Context;
import android.location.Criteria;
import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: compiled from: SignalsComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public class p implements com.inmobi.commons.core.configs.b.c {
    private static final String b = null;
    private static final Object c = null;
    private static volatile p d;
    private i e;
    private g f;
    private boolean g = false;
    public q a = new q();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/p;-><clinit>()V");
            safedk_p_clinit_0e03ac04efe692a8f10b711bb0e57c58();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/p;-><clinit>()V");
        }
    }

    static void safedk_p_clinit_0e03ac04efe692a8f10b711bb0e57c58() {
        b = p.class.getSimpleName();
        c = new Object();
    }

    public static p a() {
        p pVar = d;
        if (pVar == null) {
            synchronized (c) {
                pVar = d;
                if (pVar == null) {
                    pVar = new p();
                    d = pVar;
                }
            }
        }
        return pVar;
    }

    private p() {
        com.inmobi.commons.core.configs.b.a().a(this.a, this);
        com.inmobi.commons.core.utilities.b.h.a().a(this.a.a.b());
        n.a();
        n.a(this.a.a.a());
        com.inmobi.commons.core.e.b.a().a("signals", this.a.c);
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        this.a = (q) aVar;
        n.a();
        n.a(this.a.a.a());
        com.inmobi.commons.core.utilities.b.h.a().a(this.a.a.b());
        com.inmobi.commons.core.e.b.a().a("signals", this.a.c);
    }

    public final synchronized void b() {
        if (!this.g) {
            this.g = true;
            f();
            n nVarA = n.a();
            try {
                if (n.a && com.inmobi.commons.core.utilities.f.a("signals")) {
                    Context contextB = com.inmobi.commons.a.a.b();
                    if (n.d == null) {
                        n.e = new n.a((byte) 0);
                        Object objA = h.a(contextB, n.e, n.e, "com.google.android.gms.location.LocationServices");
                        n.d = objA;
                        h.a(objA);
                    }
                }
                if (n.a && n.b() && nVarA.f() && nVarA.b != null) {
                    Criteria criteria = new Criteria();
                    criteria.setBearingAccuracy(2);
                    criteria.setPowerRequirement(2);
                    criteria.setCostAllowed(false);
                    String bestProvider = nVarA.b.getBestProvider(criteria, true);
                    if (bestProvider != null) {
                        nVarA.b.requestSingleUpdate(bestProvider, nVarA, nVarA.c.getLooper());
                    }
                }
            } catch (Exception e) {
                new StringBuilder("SDK encountered unexpected error in initializing location collection; ").append(e.getMessage());
            }
        }
    }

    public final synchronized void c() {
        if (this.g) {
            this.g = false;
            o oVarA = o.a();
            if (a().a.a.b()) {
                com.inmobi.commons.core.utilities.b.h.a().c = System.currentTimeMillis();
                try {
                    HashMap map = new HashMap();
                    map.put("sessionId", com.inmobi.commons.core.utilities.b.h.a().a);
                    map.put("totalNetworkTime", Long.valueOf(oVarA.e));
                    map.put("sessionDuration", Long.valueOf(SystemClock.elapsedRealtime() - oVarA.f));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a("signals", "SDKSessionEnded", map);
                } catch (Exception e) {
                    new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                }
            }
            if (this.e != null) {
                i iVar = this.e;
                iVar.a.b = true;
                iVar.a.sendEmptyMessageDelayed(2, a().a.a.c * 1000);
            }
            n nVarA = n.a();
            if (n.a && n.b() && nVarA.f() && nVarA.b != null) {
                nVarA.b.removeUpdates(nVarA);
            }
        }
    }

    final com.inmobi.commons.core.utilities.uid.d d() {
        return new com.inmobi.commons.core.utilities.uid.d(this.a.s.a);
    }

    private synchronized void f() {
        if (this.g && this.a.a.a) {
            o oVarA = o.a();
            if (a().a.a.b()) {
                String string = UUID.randomUUID().toString();
                com.inmobi.commons.core.utilities.b.h.a().a = string;
                com.inmobi.commons.core.utilities.b.h.a().b = System.currentTimeMillis();
                com.inmobi.commons.core.utilities.b.h.a().c = 0L;
                oVarA.f = SystemClock.elapsedRealtime();
                oVarA.a = 0L;
                oVarA.b = 0L;
                oVarA.c = 0L;
                oVarA.d = 0L;
                oVarA.e = 0L;
                oVarA.f = 0L;
                HashMap map = new HashMap();
                map.put("sessionId", string);
                try {
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a("signals", "SDKSessionStarted", map);
                } catch (Exception e) {
                    new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                }
            }
            if (this.e == null) {
                this.e = new i();
            }
            this.e.a();
        }
    }

    public final void e() {
        if (this.g && this.a.b.a) {
            if (this.f == null) {
                this.f = new g();
            }
            this.f.a(this.a.b);
        }
    }
}
