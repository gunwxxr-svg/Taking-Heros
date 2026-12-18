package com.inmobi.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: VastNetworkClient.java */
/* JADX INFO: loaded from: classes.dex */
final class bs {
    public static final Executor d = null;
    private static final String e = null;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final ThreadFactory j = null;
    private static final BlockingQueue<Runnable> k = null;
    com.inmobi.commons.core.network.c a;
    WeakReference<br> b;
    long c = 0;
    private final CountDownLatch f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bs;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bs;-><clinit>()V");
            safedk_bs_clinit_7ed4b7d70804b2de40340c92ce8982a8();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bs;-><clinit>()V");
        }
    }

    static void safedk_bs_clinit_7ed4b7d70804b2de40340c92ce8982a8() {
        e = bs.class.getSimpleName();
        g = Runtime.getRuntime().availableProcessors();
        h = Math.max(2, Math.min(g - 1, 4));
        i = (g * 2) + 1;
        j = new ThreadFactory() { // from class: com.inmobi.ads.bs.1
            private final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "VastNetworkTask #" + this.a.getAndIncrement());
            }
        };
        k = new LinkedBlockingQueue(128);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(h, i, 30L, TimeUnit.SECONDS, k, j);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        d = threadPoolExecutor;
    }

    public bs(br brVar, int i2, CountDownLatch countDownLatch) {
        this.a = new com.inmobi.commons.core.network.c(Values.GET, brVar.a);
        this.a.p = i2;
        this.b = new WeakReference<>(brVar);
        this.f = countDownLatch;
    }

    final void a() {
        if (this.f != null) {
            this.f.countDown();
        }
    }

    public final void a(com.inmobi.commons.core.network.d dVar) {
        new StringBuilder("Vast Media Header Request fetch failed:").append(dVar.b.b);
        try {
            com.inmobi.signals.o.a().a(this.a.e());
            com.inmobi.signals.o.a().b(dVar.c());
        } catch (Exception e2) {
            new StringBuilder("Handling Vast Media Header Request fetch failed encountered an unexpected error: ").append(e2.getMessage());
        } finally {
            a();
        }
    }
}
