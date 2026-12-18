package com.moat.analytics.mobile.iro;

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

/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Queue<b> f399 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static t f400;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Handler f412;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private long f403 = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f401 = 60000;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    volatile int f404 = c.f420;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    volatile boolean f406 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    volatile boolean f407 = false;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    volatile int f409 = 200;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    volatile int f402 = 10;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private final AtomicBoolean f410 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private volatile long f411 = 0;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private final AtomicInteger f405 = new AtomicInteger(0);

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private final AtomicBoolean f408 = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        /* JADX INFO: renamed from: ॱ */
        void mo308() throws o;
    }

    /* JADX INFO: loaded from: classes2.dex */
    interface e {
        /* JADX INFO: renamed from: ˋ */
        void mo377(i iVar) throws o;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/t;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/t;-><clinit>()V");
            safedk_t_clinit_55f6f6fd998841b36c1dea47433a29aa();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/t;-><clinit>()V");
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    static final class c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public static final int f420 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f421 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/t$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/t$c;-><clinit>()V");
                safedk_t$c_clinit_8119467b48fb5d1ac62f3924a1a4e25f();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/t$c;-><clinit>()V");
            }
        }

        static void safedk_t$c_clinit_8119467b48fb5d1ac62f3924a1a4e25f() {
            f420 = 1;
            f421 = 2;
            int[] iArr = {1, 2};
        }
    }

    static void safedk_t_clinit_55f6f6fd998841b36c1dea47433a29aa() {
        f399 = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static synchronized t m366() {
        if (f400 == null) {
            f400 = new t();
        }
        return f400;
    }

    private t() {
        try {
            this.f412 = new Handler(Looper.getMainLooper());
        } catch (Exception e2) {
            o.m337(e2);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m375() {
        if (System.currentTimeMillis() - this.f411 > this.f403) {
            m368(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m368(final long j) {
        if (this.f408.compareAndSet(false, true)) {
            com.moat.analytics.mobile.iro.b.m225(3, "OnOff", this, "Performing status check.");
            MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.iro.t.5
                /* JADX WARN: Type inference failed for: r4v0, types: [com.moat.analytics.mobile.iro.t$5$2] */
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    Looper.prepare();
                    Handler handler = new Handler();
                    handler.postDelayed(new d("IRO", handler, new e() { // from class: com.moat.analytics.mobile.iro.t.5.2
                        @Override // com.moat.analytics.mobile.iro.t.e
                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        public final void mo377(i iVar) throws o {
                            synchronized (t.f399) {
                                boolean z = ((j) MoatAnalytics.getInstance()).f345;
                                if (t.this.f404 != iVar.m303() || (t.this.f404 == c.f420 && z)) {
                                    t.this.f404 = iVar.m303();
                                    if (t.this.f404 == c.f420 && z) {
                                        t.this.f404 = c.f421;
                                    }
                                    if (t.this.f404 == c.f421) {
                                        com.moat.analytics.mobile.iro.b.m225(3, "OnOff", this, "Moat enabled - Version 2.4.0");
                                    }
                                    for (b bVar : t.f399) {
                                        if (t.this.f404 == c.f421) {
                                            bVar.f417.mo308();
                                        }
                                    }
                                }
                                while (!t.f399.isEmpty()) {
                                    t.f399.remove();
                                }
                            }
                        }
                    }), j);
                    Looper.loop();
                }
            });
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m376(a aVar) throws o {
        if (this.f404 == c.f421) {
            aVar.mo308();
            return;
        }
        m364();
        f399.add(new b(Long.valueOf(System.currentTimeMillis()), aVar));
        if (!this.f410.compareAndSet(false, true)) {
            return;
        }
        this.f412.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.iro.t.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (t.f399.size() > 0) {
                        t.m364();
                        t.this.f412.postDelayed(this, 60000L);
                    } else {
                        t.this.f410.compareAndSet(true, false);
                        t.this.f412.removeCallbacks(this);
                    }
                } catch (Exception e2) {
                    o.m337(e2);
                }
            }
        }, 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m364() {
        synchronized (f399) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<b> it = f399.iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().f419.longValue() >= 60000) {
                    it.remove();
                }
            }
            if (f399.size() >= 15) {
                for (int i = 0; i < 5; i++) {
                    f399.remove();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private final Handler f422;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private final AnonymousClass5.AnonymousClass2 f423;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private final String f424;

        private d(String str, Handler handler, AnonymousClass5.AnonymousClass2 anonymousClass2) {
            this.f423 = anonymousClass2;
            this.f422 = handler;
            this.f424 = "https://z.moatads.com/" + str + "/android/" + "2bc3418b93f01686fcbd1ebebcc04694651821b2".substring(0, 7) + "/status.json";
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private String m379() {
            try {
                return l.m329(this.f424 + "?ts=" + System.currentTimeMillis() + "&v=2.4.0").get();
            } catch (Exception e) {
                return null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String strM379 = m379();
                final i iVar = new i(strM379);
                t.this.f406 = iVar.m300();
                t.this.f407 = iVar.m302();
                t.this.f409 = iVar.m301();
                t.this.f402 = iVar.m304();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moat.analytics.mobile.iro.t.d.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            mo377(iVar);
                        } catch (Exception e) {
                            o.m337(e);
                        }
                    }
                });
                t.this.f411 = System.currentTimeMillis();
                t.this.f408.compareAndSet(true, false);
                if (strM379 == null) {
                    if (t.this.f405.incrementAndGet() < 10) {
                        t.this.m368(t.this.f401);
                    }
                } else {
                    t.this.f405.set(0);
                }
            } catch (Exception e) {
                o.m337(e);
            }
            this.f422.removeCallbacks(this);
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                looperMyLooper.quit();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class b {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final a f417;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final Long f419;

        b(Long l, a aVar) {
            this.f419 = l;
            this.f417 = aVar;
        }
    }
}
