package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
class as implements ap {
    private static final AtomicReference a = null;
    private static final Queue b = null;
    private static volatile ar c;
    private static volatile boolean d;
    private static volatile int e;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/as;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/as;-><clinit>()V");
            safedk_as_clinit_43f787704c1b5fff26e3cff6ca0a417f();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/as;-><clinit>()V");
        }
    }

    as(aa aaVar) {
        at atVar = null;
        if (a.get() == null) {
            if (a.compareAndSet(null, Executors.newSingleThreadExecutor(new at(this)))) {
                ((ExecutorService) a.get()).submit(new av("TJY", aaVar, new au(this), atVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        synchronized (b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = b.iterator();
            while (it.hasNext()) {
                aq aqVar = (aq) it.next();
                if (aqVar.c()) {
                    it.remove();
                } else if (jCurrentTimeMillis - aqVar.d() >= 300000) {
                    it.remove();
                }
            }
            if (b.size() >= 15) {
                for (int i = 0; i < 5; i++) {
                    b.remove();
                }
            }
        }
    }

    static void safedk_as_clinit_43f787704c1b5fff26e3cff6ca0a417f() {
        a = new AtomicReference();
        b = new ConcurrentLinkedQueue();
        c = ar.a;
        d = false;
        e = 200;
    }

    @Override // com.moat.analytics.mobile.tjy.ap
    public ar a() {
        return c;
    }

    @Override // com.moat.analytics.mobile.tjy.ap
    public void a(aq aqVar) {
        g();
        b.add(aqVar);
    }

    @Override // com.moat.analytics.mobile.tjy.ap
    public boolean b() {
        return d;
    }

    @Override // com.moat.analytics.mobile.tjy.ap
    public int c() {
        return e;
    }
}
