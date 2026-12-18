package com.p002iqzone.p003postitial;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import iqzone.fi;
import iqzone.fj;
import iqzone.hi;
import iqzone.hj;
import iqzone.hl;
import iqzone.ir;
import iqzone.iv;
import iqzone.iw;
import iqzone.iy;
import iqzone.iz;
import iqzone.jb;
import iqzone.je;
import iqzone.kw;
import iqzone.kz;
import iqzone.lc;
import iqzone.lp;
import iqzone.s;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class AdEngine {
    private static final Logger a = null;
    private static AdEngine b;
    private static final Map<String, String> h = null;
    private static final LinkedList<Long> i = null;
    private final fj c;
    public final ExecutorService callbackThreads;
    private final hi d;
    private final lc g;
    private final int f = 30;
    private final lc e = new lc(Executors.newFixedThreadPool(3));

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/postitial/AdEngine;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/postitial/AdEngine;-><clinit>()V");
            safedk_AdEngine_clinit_4f3ec6ad4da9aa4a0a4b8a195b741d2f();
            startTimeStats.stopMeasure("Lcom/iqzone/postitial/AdEngine;-><clinit>()V");
        }
    }

    static void safedk_AdEngine_clinit_4f3ec6ad4da9aa4a0a4b8a195b741d2f() {
        a = LoggerFactory.getLogger(AdEngine.class);
        h = new HashMap();
        i = new LinkedList<>();
    }

    private AdEngine(fj context) {
        this.c = context;
        this.d = new hi(context, this.e);
        lc single = new lc(Executors.newFixedThreadPool(1));
        this.callbackThreads = kz.a(single, single, 10);
        this.g = new lc(Executors.newFixedThreadPool(200));
    }

    public static synchronized AdEngine getInstance(fj context) {
        if (b == null) {
            b = new AdEngine(context);
        }
        return b;
    }

    private static Map<String, String> b() {
        return new HashMap(h);
    }

    public static void addUserData(String key, String value) {
        h.put(key, value);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class b implements hl {
        private final hl b;
        private final String c;
        private final String d;
        private final fi e;
        private ExecutorService f;

        public b(hl internal, ExecutorService bulkThreads) {
            this.f = bulkThreads;
            this.d = internal.b();
            this.c = internal.c();
            this.e = internal.d();
            this.b = internal;
        }

        public void h() {
            AdEngine.a.debug("detached");
            ExecutorService executorService = this.f;
            this.f = null;
        }

        @Override // iqzone.hl
        public void a(LoadedAd adLoad) {
            AdEngine.a.debug("weak present " + this.b);
            if (this.b != null) {
                this.b.a(adLoad);
            } else {
                h();
            }
        }

        @Override // iqzone.hl
        public void a() {
            AdEngine.a.debug("weak adLoaded " + this.b);
            if (this.b != null) {
                this.b.a();
            } else {
                h();
            }
        }

        @Override // iqzone.hl
        public String b() {
            return this.d;
        }

        @Override // iqzone.hl
        public String c() {
            return this.c;
        }

        @Override // iqzone.hl
        public fi d() {
            return this.e;
        }

        @Override // iqzone.hl
        public void a(iw adLoad) {
            if (this.b != null) {
                this.b.a(adLoad);
            } else {
                h();
            }
        }

        @Override // iqzone.hl
        public void a(jb adLoader) {
            if (this.b != null) {
                this.b.a(adLoader);
            } else {
                h();
            }
        }

        @Override // iqzone.hl
        public jb e() {
            if (this.b != null) {
                return this.b.e();
            }
            h();
            return null;
        }

        @Override // iqzone.hl
        public void f() {
            if (this.b != null) {
                this.b.f();
            } else {
                h();
            }
        }

        @Override // iqzone.hl
        public Map<String, String> g() {
            if (this.b != null) {
                AdEngine.a.debug("getRequestUserData internal != null");
                return this.b.g();
            }
            AdEngine.a.debug("getRequestUserData onDetached");
            h();
            return new HashMap();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a implements jb.a {
        private final fj b;
        private final iv c;
        private final hl d;
        private final s e;

        public a(fj context, iv adStates, hl spaceInput, s client) {
            this.e = client;
            this.d = spaceInput;
            this.b = context;
            this.c = adStates;
        }

        @Override // iqzone.jb.a
        public void a() {
            AdEngine.a.debug("ad cached");
            iz detection = new iz(this.b, this.c);
            jb request = this.d.e();
            if (request != null) {
                AdEngine.a.debug("request " + request);
                iz.b detected = detection.a(this.d.d());
                if (detected instanceof iz.a) {
                    AdEngine.a.debug("session detected");
                    final iw adLoad = request.a();
                    AdEngine.a.debug("adload: " + adLoad);
                    AdEngine.a.debug("adloadclass: " + adLoad.getClass());
                    if (adLoad instanceof LoadedAd) {
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.a();
                            }
                        });
                        final LoadedAd loaded = (LoadedAd) adLoad;
                        this.e.a(loaded.getTerminationType().d(), this.d.d());
                        this.e.a(loaded.getTerminationType(), loaded.getAdType(), this.d.d(), CoreValues.getCV(), CoreValues.getPI());
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.2
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.a(loaded);
                            }
                        });
                    } else if (adLoad instanceof je) {
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.3
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.a(adLoad);
                            }
                        });
                    } else {
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.4
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.f();
                            }
                        });
                    }
                } else {
                    AdEngine.a.debug("session not detected");
                    if (request.c()) {
                        AdEngine.a.debug("session ad is Loaded");
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.5
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.a();
                            }
                        });
                    } else {
                        AdEngine.a.debug("session ad is not loaded");
                        IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.a.6
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d.f();
                            }
                        });
                    }
                }
                this.e.a((kw<Void, Boolean>) null);
            }
        }
    }

    public void loadAd(final hl spaceStrong) {
        synchronized (i) {
            long removedOlder = System.currentTimeMillis() - 10000;
            while (i.size() > 0 && i.peekLast().longValue() < removedOlder) {
                i.pollLast();
            }
            if (i.size() >= 20) {
                spaceStrong.f();
                a.debug("requestStack Too big " + i.size());
            } else {
                i.addFirst(Long.valueOf(System.currentTimeMillis()));
                a.debug("request check good");
                this.e.execute(new Runnable() { // from class: com.iqzone.postitial.AdEngine.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdEngine.a.debug("running adClient loadInternal");
                        try {
                            AdEngine.this.a(spaceStrong);
                        } catch (Throwable t) {
                            AdEngine.a.error(HttpFunctions.ERROR_PREFIX, t);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(hl spaceStrong) {
        jb.a listener;
        try {
            a.debug("calling loadAD");
            jb attached = spaceStrong.e();
            if (attached != null && attached.c()) {
                switch (AnonymousClass8.a[spaceStrong.d().ordinal()]) {
                    case 1:
                        presentIfLoaded(spaceStrong);
                        break;
                    case 2:
                        presentIfLoaded(spaceStrong);
                        break;
                }
            } else {
                final b spaceInput = new b(spaceStrong, this.g);
                try {
                    hj.a();
                    final s client = this.d.a(spaceInput.c(), spaceInput.b());
                    client.c();
                    a.debug("RESUMING");
                    iv adStates = new iv(client.a(), client.d(), this.e);
                    ir moduleLoader = new ir(this.c, client, this.g);
                    Map<String, String> globalUserData = b();
                    Map<String, String> userData = spaceInput.g();
                    a.debug("userData = " + userData);
                    a.debug("userData.entrySet() = " + userData.entrySet());
                    for (Map.Entry<String, String> entry : userData.entrySet()) {
                        globalUserData.put(entry.getKey(), entry.getValue());
                    }
                    a.debug("userData globalUserData = " + globalUserData);
                    jb loader = new jb(this.c, this.g, new iy() { // from class: com.iqzone.postitial.AdEngine.2
                        @Override // iqzone.iy
                        public void a() {
                            IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    client.b();
                                    spaceInput.f();
                                }
                            });
                        }
                    }, client.a(), adStates, moduleLoader, globalUserData);
                    switch (AnonymousClass8.a[spaceInput.d().ordinal()]) {
                        case 1:
                            listener = new a(this.c, adStates, spaceInput, client);
                            break;
                        default:
                            listener = new jb.a() { // from class: com.iqzone.postitial.AdEngine.3
                                private final hl c;

                                {
                                    this.c = spaceInput;
                                }

                                @Override // iqzone.jb.a
                                public void a() {
                                    AdEngine.a.debug("holding a reference " + spaceInput.toString());
                                    jb loaderInternal = this.c.e();
                                    if (loaderInternal != null) {
                                        if (loaderInternal.c()) {
                                            IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.3.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    AnonymousClass3.this.c.a();
                                                }
                                            });
                                        } else {
                                            IQzoneThreadBridge.executorExecute(AdEngine.this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.3.2
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    AnonymousClass3.this.c.f();
                                                }
                                            });
                                        }
                                    }
                                }
                            };
                            break;
                    }
                    spaceInput.a(loader);
                    loader.a(listener);
                    client.a(spaceInput.d());
                } catch (lp e) {
                    a.error("ERROR", (Throwable) e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.iqzone.postitial.AdEngine$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/postitial/AdEngine$8;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/postitial/AdEngine$8;-><clinit>()V");
                safedk_AdEngine$8_clinit_04aec20e49b5b495bbab0c2f821f041a();
                startTimeStats.stopMeasure("Lcom/iqzone/postitial/AdEngine$8;-><clinit>()V");
            }
        }

        static void safedk_AdEngine$8_clinit_04aec20e49b5b495bbab0c2f821f041a() {
            a = new int[fi.values().length];
            try {
                a[fi.d.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[fi.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public synchronized boolean isAdLoaded(hl space) {
        jb loader;
        loader = space.e();
        return loader != null && loader.c();
    }

    public synchronized void presentIfLoaded(final hl space) {
        a.debug("presenting if loaded");
        jb loader = space.e();
        a.debug("presenting loader " + loader);
        if (loader != null && loader.c()) {
            a.debug("presenting loader " + loader.c());
            try {
                s client = this.d.a(space.c(), space.b());
                client.c();
                final iw adLoad = loader.a();
                a.debug("adload: " + adLoad);
                a.debug("adloadclass: " + adLoad.getClass());
                if (adLoad instanceof LoadedAd) {
                    final LoadedAd loaded = (LoadedAd) adLoad;
                    client.a(loaded.getTerminationType().d(), space.d());
                    client.a(loaded.getTerminationType(), loaded.getAdType(), space.d(), CoreValues.getCV(), CoreValues.getPI());
                    IQzoneThreadBridge.executorExecute(this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.4
                        @Override // java.lang.Runnable
                        public void run() {
                            space.a(loaded);
                        }
                    });
                } else if (adLoad instanceof je) {
                    IQzoneThreadBridge.executorExecute(this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.5
                        @Override // java.lang.Runnable
                        public void run() {
                            space.a(adLoad);
                        }
                    });
                } else {
                    IQzoneThreadBridge.executorExecute(this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.6
                        @Override // java.lang.Runnable
                        public void run() {
                            space.f();
                        }
                    });
                }
                client.a((kw<Void, Boolean>) null);
            } catch (Throwable t) {
                a.error("ERROR: " + t.getMessage(), t);
            }
        }
    }

    public void cancel(final hl space) {
        jb current = space.e();
        if (current != null) {
            IQzoneThreadBridge.executorExecute(this.callbackThreads, new Runnable() { // from class: com.iqzone.postitial.AdEngine.7
                @Override // java.lang.Runnable
                public void run() {
                    space.f();
                }
            });
            current.a(true);
        }
    }
}
