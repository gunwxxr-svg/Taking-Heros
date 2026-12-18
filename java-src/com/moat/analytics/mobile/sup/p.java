package com.moat.analytics.mobile.sup;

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

/* JADX INFO: loaded from: classes4.dex */
final class p {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static p f593;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final Queue<c> f594 = null;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Handler f606;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private long f605 = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long f595 = 60000;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    volatile int f599 = a.f612;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    volatile boolean f597 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    volatile boolean f596 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    volatile int f600 = 200;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    volatile int f603 = 10;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private final AtomicBoolean f601 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private volatile long f602 = 0;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private final AtomicInteger f604 = new AtomicInteger(0);

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private final AtomicBoolean f598 = new AtomicBoolean(false);

    interface b {
        /* JADX INFO: renamed from: ˋ */
        void mo531(f fVar) throws l;
    }

    interface e {
        /* JADX INFO: renamed from: ॱ */
        void mo482() throws l;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/p;-><clinit>()V");
            safedk_p_clinit_a3fde27faad26e54976330c4c804af2c();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/p;-><clinit>()V");
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static final /* synthetic */ int[] f610 = null;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f611 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f612 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/p$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/p$a;-><clinit>()V");
                safedk_p$a_clinit_a15f85eebe4a179309e1f06c994d167a();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/p$a;-><clinit>()V");
            }
        }

        public static int[] values$10229379() {
            return (int[]) f610.clone();
        }

        static void safedk_p$a_clinit_a15f85eebe4a179309e1f06c994d167a() {
            f612 = 1;
            f611 = 2;
            f610 = new int[]{1, 2};
        }
    }

    static void safedk_p_clinit_a3fde27faad26e54976330c4c804af2c() {
        f594 = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static synchronized p m522() {
        if (f593 == null) {
            f593 = new p();
        }
        return f593;
    }

    private p() {
        try {
            this.f606 = new Handler(Looper.getMainLooper());
        } catch (Exception e2) {
            l.m495(e2);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m530() {
        if (System.currentTimeMillis() - this.f602 > this.f605) {
            m525(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m525(long j) {
        if (this.f598.compareAndSet(false, true)) {
            com.moat.analytics.mobile.sup.a.AnonymousClass5.m408(3, "OnOff", this, "Performing status check.");
            MoatAnalyticsThreadBridge.threadStart(new AnonymousClass3(j));
        }
    }

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sup.p$3, reason: invalid class name */
    final class AnonymousClass3 extends Thread implements b {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ long f609;

        AnonymousClass3(long j) {
            this.f609 = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Looper.prepare();
            Handler handler = new Handler();
            handler.postDelayed(new d(p.this, BuildConfig.NAMESPACE, handler, this, (byte) 0), this.f609);
            Looper.loop();
        }

        @Override // com.moat.analytics.mobile.sup.p.b
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public final void mo531(f fVar) throws l {
            synchronized (p.f594) {
                boolean z = ((i) MoatAnalytics.getInstance()).f554;
                if (p.this.f599 != fVar.m438() || (p.this.f599 == a.f612 && z)) {
                    p.this.f599 = fVar.m438();
                    if (p.this.f599 == a.f612 && z) {
                        p.this.f599 = a.f611;
                    }
                    if (p.this.f599 == a.f611) {
                        com.moat.analytics.mobile.sup.a.AnonymousClass5.m408(3, "OnOff", this, "Moat enabled - Version 2.4.4");
                    }
                    for (c cVar : p.f594) {
                        if (p.this.f599 == a.f611) {
                            cVar.f615.mo482();
                        }
                    }
                }
                while (!p.f594.isEmpty()) {
                    p.f594.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m529(e eVar) throws l {
        if (this.f599 == a.f611) {
            eVar.mo482();
            return;
        }
        m521();
        f594.add(new c(Long.valueOf(System.currentTimeMillis()), eVar));
        if (!this.f601.compareAndSet(false, true)) {
            return;
        }
        this.f606.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.sup.p.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (p.f594.size() > 0) {
                        p.m521();
                        p.this.f606.postDelayed(this, 60000L);
                    } else {
                        p.this.f601.compareAndSet(true, false);
                        p.this.f606.removeCallbacks(this);
                    }
                } catch (Exception e2) {
                    l.m495(e2);
                }
            }
        }, 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m521() {
        synchronized (f594) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<c> it = f594.iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().f613.longValue() >= 60000) {
                    it.remove();
                }
            }
            if (f594.size() >= 15) {
                for (int i = 0; i < 5; i++) {
                    f594.remove();
                }
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private final Handler f616;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private final b f617;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private final String f619;

        /* synthetic */ d(p pVar, String str, Handler handler, b bVar, byte b) {
            this(str, handler, bVar);
        }

        private d(String str, Handler handler, b bVar) {
            this.f617 = bVar;
            this.f616 = handler;
            this.f619 = new StringBuilder("https://z.moatads.com/").append(str).append("/android/").append(BuildConfig.REVISION.substring(0, 7)).append("/status.json").toString();
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private String m533() {
            try {
                return n.m516(new StringBuilder().append(this.f619).append("?ts=").append(System.currentTimeMillis()).append("&v=2.4.4").toString()).get();
            } catch (Exception e) {
                return null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String strM533 = m533();
                final f fVar = new f(strM533);
                p.this.f597 = fVar.m439();
                p.this.f596 = fVar.m441();
                p.this.f600 = fVar.m440();
                p.this.f603 = fVar.m437();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moat.analytics.mobile.sup.p.d.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            d.this.f617.mo531(fVar);
                        } catch (Exception e) {
                            l.m495(e);
                        }
                    }
                });
                p.this.f602 = System.currentTimeMillis();
                p.this.f598.compareAndSet(true, false);
                if (strM533 == null) {
                    if (p.this.f604.incrementAndGet() < 10) {
                        p.this.m525(p.this.f595);
                    }
                } else {
                    p.this.f604.set(0);
                }
            } catch (Exception e) {
                l.m495(e);
            }
            this.f616.removeCallbacks(this);
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                looperMyLooper.quit();
            }
        }
    }

    class c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final Long f613;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final e f615;

        c(Long l, e eVar) {
            this.f613 = l;
            this.f615 = eVar;
        }
    }
}
