package com.inmobi.ads;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: InterstitialPreLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class y extends g {
    private static final String d = null;
    private static volatile y e;
    private static final Object f = null;
    private static List<a> g;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/y;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/y;-><clinit>()V");
            safedk_y_clinit_6f01b878e3fa672590dd8cf75b6d861f();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/y;-><clinit>()V");
        }
    }

    static void safedk_y_clinit_6f01b878e3fa672590dd8cf75b6d861f() {
        d = y.class.getSimpleName();
        f = new Object();
        g = new LinkedList();
    }

    public static y d() {
        y yVar = e;
        if (yVar == null) {
            synchronized (f) {
                yVar = e;
                if (yVar == null) {
                    yVar = new y();
                    e = yVar;
                }
            }
        }
        return yVar;
    }

    private y() {
        super(SchemaSymbols.ATTVAL_INT);
    }

    @Override // com.inmobi.ads.g
    final j a(bf bfVar) {
        if (!b.c(this.c).a) {
            new StringBuilder("No cached ad unit found as config is disabled. pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
            return null;
        }
        c(bfVar);
        j jVar = a.get(bfVar);
        if (jVar == null) {
            new StringBuilder("No cached ad unit found for pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
            return null;
        }
        if (jVar.h()) {
            new StringBuilder("Expired cached ad unit found for pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
            jVar.r();
            a.remove(bfVar);
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, "AdUnitExpired");
            map.put("type", jVar.b());
            map.put("plId", Long.valueOf(jVar.b));
            map.put("clientRequestId", jVar.k);
            return null;
        }
        new StringBuilder("Cached ad unit found for pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
        j jVarRemove = a.remove(bfVar);
        HashMap map2 = new HashMap();
        map2.put("type", jVarRemove.b());
        map2.put("plId", Long.valueOf(jVarRemove.b));
        map2.put("clientRequestId", jVarRemove.k);
        return jVar;
    }

    @Override // com.inmobi.ads.g
    final void b(final bf bfVar) {
        if (b.c(this.c).a) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.y.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        y.a(y.this);
                        if (!g.a.containsKey(bfVar)) {
                            String unused = y.d;
                            new StringBuilder("preLoadAdUnit. pid:").append(bfVar.a).append(" tp:").append(bfVar.b);
                            if (bfVar.c == null && bfVar.b != null) {
                                HashMap map = new HashMap();
                                map.put("tp", bfVar.b);
                                bfVar.c = map;
                            }
                            a aVar = new a(bfVar);
                            y.g.add(aVar);
                            x xVarA = x.a.a(com.inmobi.commons.a.a.b(), bfVar, aVar);
                            xVarA.c = bfVar.d;
                            xVarA.d = bfVar.c;
                            xVarA.m = true;
                            xVarA.a(InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_OTHER);
                            g.a.put(bfVar, xVarA);
                            xVarA.d(aVar);
                        }
                    } catch (Exception e2) {
                        String unused2 = y.d;
                        new StringBuilder("SDK encountered an unexpected error preloading ad units; ").append(e2.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: InterstitialPreLoader.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a implements j.b {
        private bf a;

        a(bf bfVar) {
            this.a = bfVar;
        }

        @Override // com.inmobi.ads.j.b
        public final void a(boolean z) {
            String unused = y.d;
        }

        @Override // com.inmobi.ads.j.b
        public final void a(j jVar) {
        }

        @Override // com.inmobi.ads.j.b
        public final void a() {
            String unused = y.d;
            y.g.remove(this);
        }

        @Override // com.inmobi.ads.j.b
        public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
            String unused = y.d;
            new StringBuilder("onAdLoadFailed called. Status:").append(inMobiAdRequestStatus.getMessage());
            j jVarRemove = g.a.remove(this.a);
            if (inMobiAdRequestStatus.getStatusCode() == InMobiAdRequestStatus.StatusCode.NO_FILL) {
                jVarRemove.d("PreLoadServerNoFill");
            }
            y.g.remove(this);
        }

        @Override // com.inmobi.ads.j.b
        public final void b() {
        }

        @Override // com.inmobi.ads.j.b
        public final void c() {
        }

        @Override // com.inmobi.ads.j.b
        public final void d() {
        }

        @Override // com.inmobi.ads.j.b
        public final void e() {
        }

        @Override // com.inmobi.ads.j.b
        public final void a(@NonNull Map<Object, Object> map) {
        }

        @Override // com.inmobi.ads.j.b
        public final void f() {
        }

        @Override // com.inmobi.ads.j.b
        public final void b(@NonNull Map<Object, Object> map) {
        }

        @Override // com.inmobi.ads.j.b
        public final void g() {
        }

        @Override // com.inmobi.ads.j.b
        public final void h() {
        }

        @Override // com.inmobi.ads.j.b
        public final boolean i() {
            return false;
        }

        @Override // com.inmobi.ads.j.b
        public final void j() {
        }
    }

    static /* synthetic */ void a(y yVar) {
        if (!b.c(yVar.c).a || a.size() < b.c(yVar.c).c) {
            return;
        }
        bg.a();
        ArrayList arrayList = (ArrayList) bg.a(yVar.c);
        Iterator<Map.Entry<bf, j>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<bf, j> next = it.next();
            if (!arrayList.contains(next.getKey())) {
                next.getValue().r();
                it.remove();
                new StringBuilder("Removing extra ad unit from ad unit cache. Pid:").append(next.getKey().a).append(" tp:").append(next.getKey().b);
            }
        }
    }
}
