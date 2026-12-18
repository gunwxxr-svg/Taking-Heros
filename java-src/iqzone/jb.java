package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LoadAndCacheAdLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class jb {
    private static final Logger a = null;
    private final fj b;
    private final ExecutorService c;
    private final iy d;
    private final mt<fq, u> e;
    private final iv f;
    private final hm.a g;
    private final Map<String, String> h;
    private volatile Future<?> i;
    private volatile iw j;
    private volatile boolean k;
    private volatile Future<?> l;

    /* JADX INFO: compiled from: LoadAndCacheAdLoader.java */
    public interface a {
        void a();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/jb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jb;-><clinit>()V");
            safedk_jb_clinit_15007caf900c74ee6ebf945426a504e5();
            startTimeStats.stopMeasure("Liqzone/jb;-><clinit>()V");
        }
    }

    static void safedk_jb_clinit_15007caf900c74ee6ebf945426a504e5() {
        a = LoggerFactory.getLogger(jb.class);
    }

    public jb(fj context, ExecutorService threads, iy loaderListener, hm.a adClientStateMachine, iv adStatesMachine, mt<fq, u> adModules, Map<String, String> metaData) {
        this.h = metaData;
        this.g = adClientStateMachine;
        this.f = adStatesMachine;
        this.b = context;
        this.c = threads;
        this.d = loaderListener;
        this.e = adModules;
    }

    public synchronized void a(a adCachedListener) {
        if (this.k) {
            throw new IllegalStateException("loader was cancelled");
        }
        if (this.i == null) {
            List<Integer> times = new ArrayList<>();
            times.add(0);
            a(times, adCachedListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final List<Integer> times, final a adCachedListener) {
        Future<?> oldLoading = this.i;
        this.i = this.c.submit(new Runnable() { // from class: iqzone.jb.1
            @Override // java.lang.Runnable
            public void run() {
                if (times.size() > 0) {
                    int myTime = ((Integer) times.remove(0)).intValue();
                    try {
                        nf watch = new nf();
                        watch.a();
                        while (!jb.this.g.c()) {
                            Thread.sleep(100L);
                        }
                        if (!jb.this.g.f()) {
                            jb.this.d.a();
                            jc loaded = new jc();
                            synchronized (jb.this) {
                                jb.this.j = loaded;
                            }
                            IQzoneThreadBridge.executorExecute(jb.this.c, new Runnable() { // from class: iqzone.jb.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    adCachedListener.a();
                                }
                            });
                            return;
                        }
                        if (myTime > 0) {
                            Thread.sleep(myTime * 1000);
                        }
                        iw adLoad = jb.this.e();
                        jb.a.debug("loadAttempt " + adLoad);
                        if (!(adLoad instanceof LoadedAd) && !(adLoad instanceof je)) {
                            jb.this.a((List<Integer>) times, adCachedListener);
                            return;
                        }
                        if (adLoad instanceof LoadedAd) {
                            LoadedAd myLoadedAd = (LoadedAd) adLoad;
                            fq terminationType = myLoadedAd.getTerminationType();
                            if (myLoadedAd.getRefreshedAd().expires()) {
                                long refreshIntervalMillis = terminationType.g() * 1000;
                                jb.this.a(refreshIntervalMillis, adCachedListener);
                            }
                        }
                        synchronized (jb.this) {
                            jb.this.j = adLoad;
                        }
                        IQzoneThreadBridge.executorExecute(jb.this.c, new Runnable() { // from class: iqzone.jb.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                adCachedListener.a();
                            }
                        });
                        return;
                    } catch (InterruptedException interupt) {
                        jb.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) interupt);
                        return;
                    }
                    jb.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) interupt);
                    return;
                }
                jc loaded2 = new jc();
                synchronized (jb.this) {
                    jb.this.j = loaded2;
                }
                IQzoneThreadBridge.executorExecute(jb.this.c, new Runnable() { // from class: iqzone.jb.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        adCachedListener.a();
                    }
                });
            }
        });
        if (oldLoading != null) {
            oldLoading.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final long refreshIntervalMillis, a adCachedListener) {
        a.debug("expire load");
        if (refreshIntervalMillis > 0) {
            this.l = this.c.submit(new Runnable() { // from class: iqzone.jb.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(refreshIntervalMillis);
                        jb.this.a(true);
                    } catch (InterruptedException e) {
                        jb.a.warn("interrupted 1", (Throwable) e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public iw e() {
        a.debug("attempt ad load");
        try {
            jd loader = new jd(this.b, this.d, this.g, this.f, this.e, this.h, this.c);
            return loader.a();
        } catch (ix e) {
            this.d.a();
            a.error("couldn't load ad", (Throwable) e);
            return new jc();
        }
    }

    public synchronized iw a() {
        iw myAd;
        a.debug("consume ad load");
        myAd = this.j;
        a(false);
        return myAd;
    }

    public synchronized iw b() {
        return this.j;
    }

    public synchronized boolean c() {
        return (this.j == null || this.k || (this.j instanceof jc)) ? false : true;
    }

    public synchronized void a(boolean shutdownThreads) {
        a.debug("cancel called");
        try {
            if (this.i != null) {
                this.i.cancel(true);
                if (this.l != null) {
                    this.l.cancel(true);
                }
                this.k = true;
                nf watch = new nf();
                watch.a();
            }
        } catch (Throwable t) {
            a.debug("failed cancel", t);
        }
    }
}
