package com.moat.analytics.mobile.sma;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.integrations.unityads.TracebackUnityAds;
import com.tapjoy.TapjoyConstants;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class w {
    private static w g;
    private static final Queue<c> h = null;
    private Handler i;
    private long e = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;
    private long f = 60000;
    volatile d a = d.a;
    volatile boolean b = false;
    volatile boolean c = false;
    volatile int d = 200;
    private final AtomicBoolean j = new AtomicBoolean(false);
    private volatile long k = 0;
    private final AtomicInteger l = new AtomicInteger(0);
    private final AtomicBoolean m = new AtomicBoolean(false);

    private class a implements Runnable {
        private final Handler b;
        private final String c;
        private final e d;

        private a(String str, Handler handler, e eVar) {
            this.d = eVar;
            this.b = handler;
            this.c = "https://z.moatads.com/" + str + "/android/" + "953154ac4464acdcdc8f392f879c5bd5798cd286".substring(0, 7) + "/status.json";
        }

        private void a() {
            String strB = b();
            final l lVar = new l(strB);
            w.this.b = lVar.a();
            w.this.c = lVar.b();
            w.this.d = lVar.c();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moat.analytics.mobile.sma.w.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.d.a(lVar);
                    } catch (Exception e) {
                        m.a(e);
                    }
                }
            });
            w.this.k = System.currentTimeMillis();
            w.this.m.compareAndSet(true, false);
            if (strB != null) {
                w.this.l.set(0);
            } else if (w.this.l.incrementAndGet() < 10) {
                w.this.a(w.this.f);
            }
        }

        private String b() {
            try {
                return q.a(this.c + "?ts=" + System.currentTimeMillis() + "&v=" + TracebackUnityAds.SDK_MAX_SUPPORTED_VERSION).b();
            } catch (Exception e) {
                return null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Exception e) {
                m.a(e);
            }
            this.b.removeCallbacks(this);
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                looperMyLooper.quit();
            }
        }
    }

    interface b {
        void b();

        void c();
    }

    private class c {
        final Long a;
        final b b;

        c(Long l, b bVar) {
            this.a = l;
            this.b = bVar;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class d {
        public static final d a = null;
        public static final d b = null;
        private static final /* synthetic */ d[] c = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/w$d;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/w$d;-><clinit>()V");
            safedk_w$d_clinit_090b5c94fb2780ca6dca4351683d1bae();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/w$d;-><clinit>()V");
        }

        private d(String str, int i) {
            super(str, i);
        }

        static void safedk_w$d_clinit_090b5c94fb2780ca6dca4351683d1bae() {
            a = new d("OFF", 0);
            b = new d("ON", 1);
            c = new d[]{a, b};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) c.clone();
        }
    }

    interface e {
        void a(l lVar);
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/w;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/w;-><clinit>()V");
            safedk_w_clinit_942f58614d14cae8d96a8e4f6ecb5a5b();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/w;-><clinit>()V");
        }
    }

    private w() {
        try {
            this.i = new Handler(Looper.getMainLooper());
        } catch (Exception e2) {
            m.a(e2);
        }
    }

    static synchronized w a() {
        if (g == null) {
            g = new w();
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final long j) {
        if (this.m.compareAndSet(false, true)) {
            p.a(3, "OnOff", this, "Performing status check.");
            MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.sma.w.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    Handler handler = new Handler();
                    handler.postDelayed(new a("SMA", handler, new e() { // from class: com.moat.analytics.mobile.sma.w.1.1
                        @Override // com.moat.analytics.mobile.sma.w.e
                        public void a(l lVar) {
                            synchronized (w.h) {
                                boolean z = ((k) MoatAnalytics.getInstance()).a;
                                if (w.this.a != lVar.d() || (w.this.a == d.a && z)) {
                                    w.this.a = lVar.d();
                                    if (w.this.a == d.a && z) {
                                        w.this.a = d.b;
                                    }
                                    if (w.this.a == d.b) {
                                        p.a(3, "OnOff", this, "Moat enabled - Version 2.3.0");
                                    }
                                    for (c cVar : w.h) {
                                        if (w.this.a == d.b) {
                                            cVar.b.b();
                                        } else {
                                            cVar.b.c();
                                        }
                                    }
                                }
                                while (!w.h.isEmpty()) {
                                    w.h.remove();
                                }
                            }
                        }
                    }), j);
                    Looper.loop();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        synchronized (h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<c> it = h.iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().a.longValue() >= 60000) {
                    it.remove();
                }
            }
            if (h.size() >= 15) {
                for (int i = 0; i < 5; i++) {
                    h.remove();
                }
            }
        }
    }

    private void e() {
        if (this.j.compareAndSet(false, true)) {
            this.i.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.sma.w.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (w.h.size() > 0) {
                            w.this.d();
                            w.this.i.postDelayed(this, 60000L);
                        } else {
                            w.this.j.compareAndSet(true, false);
                            w.this.i.removeCallbacks(this);
                        }
                    } catch (Exception e2) {
                        m.a(e2);
                    }
                }
            }, 60000L);
        }
    }

    static void safedk_w_clinit_942f58614d14cae8d96a8e4f6ecb5a5b() {
        h = new ConcurrentLinkedQueue();
    }

    void a(b bVar) {
        if (this.a == d.b) {
            bVar.b();
            return;
        }
        d();
        h.add(new c(Long.valueOf(System.currentTimeMillis()), bVar));
        e();
    }

    void b() {
        if (System.currentTimeMillis() - this.k > this.e) {
            a(0L);
        }
    }
}
