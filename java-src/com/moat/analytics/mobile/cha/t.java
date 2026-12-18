package com.moat.analytics.mobile.cha;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
final class t {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static t f178;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Queue<e> f179 = null;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Handler f191;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private long f182 = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f180 = 60000;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    volatile int f185 = a.f197;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    volatile boolean f186 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    volatile boolean f183 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    volatile int f181 = 200;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    volatile int f188 = 10;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private final AtomicBoolean f184 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private volatile long f190 = 0;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private final AtomicInteger f189 = new AtomicInteger(0);

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private final AtomicBoolean f187 = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes5.dex */
    interface b {
        /* JADX INFO: renamed from: ˎ */
        void mo72() throws o;
    }

    /* JADX INFO: loaded from: classes5.dex */
    interface c {
        /* JADX INFO: renamed from: ˏ */
        void mo194(g gVar) throws o;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/t;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/t;-><clinit>()V");
            safedk_t_clinit_5ab143f697c319b8e47f10087b0425fc();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/t;-><clinit>()V");
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes5.dex */
    static final class a {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final int f196 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f197 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/t$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/t$a;-><clinit>()V");
                safedk_t$a_clinit_222a2e68fc554316e15588bd36a61aa4();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/t$a;-><clinit>()V");
            }
        }

        static void safedk_t$a_clinit_222a2e68fc554316e15588bd36a61aa4() {
            f197 = 1;
            f196 = 2;
            int[] iArr = {1, 2};
        }
    }

    static void safedk_t_clinit_5ab143f697c319b8e47f10087b0425fc() {
        f179 = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static synchronized t m187() {
        if (f178 == null) {
            f178 = new t();
        }
        return f178;
    }

    private t() {
        try {
            this.f191 = new Handler(Looper.getMainLooper());
        } catch (Exception e2) {
            o.m153(e2);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m193() {
        if (System.currentTimeMillis() - this.f190 > this.f182) {
            m188(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m188(final long j) {
        if (this.f187.compareAndSet(false, true)) {
            com.moat.analytics.mobile.cha.a.m33(3, "OnOff", this, "Performing status check.");
            MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.cha.t.2
                /* JADX WARN: Type inference failed for: r4v0, types: [com.moat.analytics.mobile.cha.t$2$2] */
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    Looper.prepare();
                    Handler handler = new Handler();
                    handler.postDelayed(new d(BuildConfig.NAMESPACE, handler, new c() { // from class: com.moat.analytics.mobile.cha.t.2.2
                        @Override // com.moat.analytics.mobile.cha.t.c
                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        public final void mo194(g gVar) throws o {
                            synchronized (t.f179) {
                                boolean z = ((f) MoatAnalytics.getInstance()).f62;
                                if (t.this.f185 != gVar.m79() || (t.this.f185 == a.f197 && z)) {
                                    t.this.f185 = gVar.m79();
                                    if (t.this.f185 == a.f197 && z) {
                                        t.this.f185 = a.f196;
                                    }
                                    if (t.this.f185 == a.f196) {
                                        com.moat.analytics.mobile.cha.a.m33(3, "OnOff", this, "Moat enabled - Version 2.4.1");
                                    }
                                    for (e eVar : t.f179) {
                                        if (t.this.f185 == a.f196) {
                                            eVar.f206.mo72();
                                        }
                                    }
                                }
                                while (!t.f179.isEmpty()) {
                                    t.f179.remove();
                                }
                            }
                        }
                    }), j);
                    Looper.loop();
                }
            });
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m192(b bVar) throws o {
        if (this.f185 == a.f196) {
            bVar.mo72();
            return;
        }
        m181();
        f179.add(new e(Long.valueOf(System.currentTimeMillis()), bVar));
        if (!this.f184.compareAndSet(false, true)) {
            return;
        }
        this.f191.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.cha.t.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (t.f179.size() > 0) {
                        t.m181();
                        t.this.f191.postDelayed(this, 60000L);
                    } else {
                        t.this.f184.compareAndSet(true, false);
                        t.this.f191.removeCallbacks(this);
                    }
                } catch (Exception e2) {
                    o.m153(e2);
                }
            }
        }, 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m181() {
        synchronized (f179) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<e> it = f179.iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().f204.longValue() >= 60000) {
                    it.remove();
                }
            }
            if (f179.size() >= 15) {
                for (int i = 0; i < 5; i++) {
                    f179.remove();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private final String f199;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private final AnonymousClass2.C01332 f200;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private final Handler f201;

        private d(String str, Handler handler, AnonymousClass2.C01332 c01332) {
            this.f200 = c01332;
            this.f201 = handler;
            this.f199 = "https://z.moatads.com/" + str + "/android/" + BuildConfig.REVISION.substring(0, 7) + "/status.json";
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private String m195() {
            try {
                return m.m127(this.f199 + "?ts=" + System.currentTimeMillis() + "&v=2.4.1").get();
            } catch (Exception e) {
                return null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String strM195 = m195();
                final g gVar = new g(strM195);
                t.this.f186 = gVar.m78();
                t.this.f183 = gVar.m82();
                t.this.f181 = gVar.m81();
                t.this.f188 = gVar.m80();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moat.analytics.mobile.cha.t.d.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            mo194(gVar);
                        } catch (Exception e) {
                            o.m153(e);
                        }
                    }
                });
                t.this.f190 = System.currentTimeMillis();
                t.this.f187.compareAndSet(true, false);
                if (strM195 == null) {
                    if (t.this.f189.incrementAndGet() < 10) {
                        t.this.m188(t.this.f180);
                    }
                } else {
                    t.this.f189.set(0);
                }
            } catch (Exception e) {
                o.m153(e);
            }
            this.f201.removeCallbacks(this);
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                looperMyLooper.quit();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class e {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final Long f204;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final b f206;

        e(Long l, b bVar) {
            this.f204 = l;
            this.f206 = bVar;
        }
    }
}
