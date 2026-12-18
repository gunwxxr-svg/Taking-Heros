package com.facebook.ads.internal.w.b;

import android.os.AsyncTask;
import android.support.annotation.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Executor {
    public static final Executor a = null;
    public static final Executor b = null;
    private ThreadPoolExecutor c;
    private Executor d = AsyncTask.THREAD_POOL_EXECUTOR;
    private final int e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/p;-><clinit>()V");
            safedk_p_clinit_e16668f69c291e0cdbef7c88a4e37326();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/p;-><clinit>()V");
        }
    }

    @VisibleForTesting
    p(final String str, int i) {
        this.e = i;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.c = new ThreadPoolExecutor(Math.max(2, Math.min(iAvailableProcessors - 1, 4)), (iAvailableProcessors * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.facebook.ads.internal.w.b.p.1
            private final AtomicInteger c = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, String.format(Locale.US, "FAN:%s #%d", str, Integer.valueOf(this.c.getAndIncrement())));
            }
        });
        this.c.allowCoreThreadTimeOut(true);
    }

    static void safedk_p_clinit_e16668f69c291e0cdbef7c88a4e37326() {
        a = new p("ASYNC_TASK", 32);
        b = new p("DB", 0);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!(this.d instanceof ThreadPoolExecutor) || ((ThreadPoolExecutor) this.d).getQueue().size() >= this.e) {
            FacebookAudienceNetworkThreadBridge.executorExecute(this.c, runnable);
        } else {
            FacebookAudienceNetworkThreadBridge.executorExecute(this.d, runnable);
        }
    }
}
