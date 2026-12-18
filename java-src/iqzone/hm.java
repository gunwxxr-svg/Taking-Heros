package iqzone;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdClientImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class hm implements s {
    private static final Logger a = null;
    private final mt<jg.a, HttpURLConnection> b;
    private final mt<jg.a, HttpURLConnection> c;
    private final jg d;
    private final a e;
    private final kv<ig> f;
    private final kv<ia> g;
    private final mz<Integer> h;
    private final Executor i;
    private final Executor j;
    private final fj k;
    private final my<fn> l;
    private final String m;
    private final mb<String, Serializable> n;
    private final ExecutorService o;
    private boolean p;
    private boolean q;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hm;-><clinit>()V");
            safedk_hm_clinit_deb6d3e2d3b1068e33c4e1031d128399();
            startTimeStats.stopMeasure("Liqzone/hm;-><clinit>()V");
        }
    }

    static void safedk_hm_clinit_deb6d3e2d3b1068e33c4e1031d128399() {
        a = LoggerFactory.getLogger(hm.class);
    }

    public hm(fj context, final mb<String, Serializable> propertiesCache, String applicationToken, ExecutorService threads, String environment, n fileNames) throws lp {
        this.n = propertiesCache;
        this.m = applicationToken;
        this.k = context;
        this.i = new lf(threads);
        this.o = threads;
        this.j = kz.a(this.o, this.o, 1);
        if (environment.equals("undefined")) {
            this.b = new jh("");
            this.c = new jf("");
        } else {
            this.b = new jh(environment);
            this.c = new jf(environment);
        }
        this.h = new mx<Integer>() { // from class: iqzone.hm.1
            private int c;

            /* JADX WARN: Multi-variable type inference failed */
            {
                try {
                    String sequenceString = (String) propertiesCache.a("postitial-logevent-sequence");
                    if (sequenceString != null) {
                        this.c = Integer.parseInt(sequenceString);
                    } else {
                        this.c = 0;
                    }
                } catch (lp e) {
                    this.c = 0;
                    propertiesCache.a("postitial-logevent-sequence", String.valueOf(this.c));
                }
            }

            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public synchronized Integer b() {
                this.c++;
                final int currentSequence = this.c;
                IQzoneThreadBridge.executorExecute(hm.this.i, new Runnable() { // from class: iqzone.hm.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            propertiesCache.a("postitial-logevent-sequence", String.valueOf(currentSequence));
                        } catch (lp e) {
                            hm.a.error("ERROR", (Throwable) e);
                        }
                    }
                });
                return Integer.valueOf(this.c);
            }
        };
        kw<Void, j> hasUpdateCallback = new kw<Void, j>() { // from class: iqzone.hm.2
            @Override // iqzone.kw
            public Void a(j value) {
                hm.this.f.a(new ig(value));
                return null;
            }
        };
        final String adID = context.g();
        mw<String> provider = new mw<String>() { // from class: iqzone.hm.3
            @Override // iqzone.mw, iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() {
                return adID;
            }
        };
        this.d = new ji(this.b, this.c, hasUpdateCallback, provider);
        this.e = a(propertiesCache, context, threads, fileNames);
        this.f = new hy(context, threads, applicationToken, this.d, this.e, new kw<Void, Set<fq>>() { // from class: iqzone.hm.4
            @Override // iqzone.kw
            public Void a(Set<fq> value) {
                hm.this.e.a(value);
                return null;
            }
        }, fileNames).a();
        this.g = new hr(context, threads, applicationToken, this.d, this.e, fileNames).a();
        this.l = new nb(new AnonymousClass5(threads));
        if (!this.e.c()) {
            IQzoneThreadBridge.executorExecute(threads, new Runnable() { // from class: iqzone.hm.6
                @Override // java.lang.Runnable
                public void run() {
                    hm.this.f.a(new ig());
                }
            });
        }
    }

    /* JADX INFO: renamed from: iqzone.hm$5, reason: invalid class name */
    /* JADX INFO: compiled from: AdClientImpl.java */
    /* JADX INFO: loaded from: classes5.dex */
    class AnonymousClass5 implements my<fn> {
        public fn a;
        final /* synthetic */ ExecutorService b;

        AnonymousClass5(ExecutorService executorService) {
            this.b = executorService;
        }

        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fn b() throws lp {
            if (this.a == null) {
                hm.a.debug("running provide network");
                this.a = new fn() { // from class: iqzone.hm.5.1
                    @Override // iqzone.fn
                    public void a(boolean connected) {
                        hm.a.debug("TIMINGLOGS: onNetworkChanged: " + connected);
                        try {
                            IQzoneThreadBridge.executorExecute(AnonymousClass5.this.b, new Runnable() { // from class: iqzone.hm.5.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    hm.this.c();
                                }
                            });
                        } catch (Throwable t) {
                            hm.a.error(HttpFunctions.ERROR_PREFIX, t);
                        }
                    }
                };
            }
            return this.a;
        }

        @Override // iqzone.my
        public void a(fn iQzoneNetworkListener) throws lp {
            this.a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.k.a(new b(this.k, this.l), this.k.a());
    }

    private void g() {
        this.k.a(new c(this.k, this.l), this.k.a());
    }

    private a a(mb<String, Serializable> propertiesCache, fj context, Executor bulk, n fileNames) {
        boolean wasAlreadyInit;
        boolean kitkatRMEnable;
        boolean eventsDisabled;
        String configVersion;
        String deviceID;
        boolean enabled;
        int interval;
        int adsPerDay;
        String assets;
        String homeScreens;
        try {
            String wasAlreadyInitString = (String) propertiesCache.a("postitial-initialized");
            String configVersionString = (String) propertiesCache.a("postitial-config-version");
            String deviceIDString = (String) propertiesCache.a("postitial-device-id");
            String enabledString = (String) propertiesCache.a("postitial-ads-enabled");
            String intervalString = (String) propertiesCache.a("postitial-interval");
            String adsPerDayString = (String) propertiesCache.a("postitial-ads-day");
            String eventsDisabledString = (String) propertiesCache.a("postitial-logevent-disabled");
            String assetsString = (String) propertiesCache.a("postitial-assets");
            String homeScreensString = (String) propertiesCache.a("postitial-homescreens");
            String kitkatRMEnableString = (String) propertiesCache.a("postitial-rich-media-enable");
            if (wasAlreadyInitString != null) {
                wasAlreadyInit = Boolean.parseBoolean(wasAlreadyInitString);
            } else {
                wasAlreadyInit = false;
                a.info("Did not find init Prop defaulting");
            }
            if (kitkatRMEnableString != null) {
                kitkatRMEnable = Boolean.parseBoolean(kitkatRMEnableString);
            } else {
                kitkatRMEnable = false;
                a.info("Did not find kitkatRMEnable Prop defaulting");
            }
            if (eventsDisabledString != null) {
                eventsDisabled = Boolean.parseBoolean(eventsDisabledString);
            } else {
                eventsDisabled = false;
                a.info("Did not find eventsDisabled Prop defaulting");
            }
            if (configVersionString != null) {
                configVersion = configVersionString;
            } else {
                configVersion = "0";
                a.info("Did not find configVersion Prop defaulting");
            }
            if (deviceIDString != null) {
                deviceID = deviceIDString;
            } else {
                deviceID = "0";
                a.info("Did not find deviceID Prop defaulting");
            }
            if (enabledString != null) {
                enabled = Boolean.parseBoolean(enabledString);
            } else {
                enabled = false;
                a.info("Did not find enabled Prop defaulting");
            }
            if (intervalString != null) {
                interval = Integer.parseInt(intervalString);
            } else {
                a.info("Did not find interval Prop defaulting");
                interval = 0;
            }
            if (adsPerDayString != null) {
                adsPerDay = Integer.parseInt(adsPerDayString);
            } else {
                a.info("Did not find adsPerDay Prop defaulting");
                adsPerDay = 0;
            }
            if (assetsString != null) {
                assets = assetsString;
            } else {
                assets = "http://postitial.iqzone.com/a/";
            }
            if (homeScreensString != null) {
                homeScreens = homeScreensString;
            } else {
                homeScreens = "";
            }
            a states = new a(wasAlreadyInit, configVersion, deviceID, propertiesCache, enabled, interval, adsPerDay, eventsDisabled, assets, bulk, homeScreens, kitkatRMEnable);
            return states;
        } catch (lp e) {
            a.error("<AdClient><8>, ERROR initializing states:", (Throwable) e);
            throw new RuntimeException("<AdClient><8>, ERROR");
        }
    }

    /* JADX INFO: compiled from: AdClientImpl.java */
    public static final class a {
        private final Executor a;
        private final mb<String, Serializable> b;
        private volatile boolean d;
        private volatile String e;
        private volatile String f;
        private volatile boolean g;
        private volatile int h;
        private volatile int i;
        private volatile boolean j;
        private volatile String k;
        private volatile String l;
        private boolean m;
        private final Map<String, fq> c = new HashMap();
        private final hn n = new hn();

        public a(boolean initialized, String configVersion, String deviceID, mb<String, Serializable> propertiesCache, boolean adsEnabled, int interval, int adsPerDay, boolean eventsDisabled, String assets, Executor bulk, String homeScreens, boolean kitkatRMEnable) {
            this.m = kitkatRMEnable;
            this.a = new lf(bulk);
            this.j = eventsDisabled;
            this.h = interval;
            this.i = adsPerDay;
            this.g = adsEnabled;
            this.f = deviceID;
            this.d = initialized;
            this.e = configVersion;
            this.b = propertiesCache;
            this.k = assets;
            this.l = homeScreens;
            try {
                Serializable gottenTypes = propertiesCache.a("ad-client-state-machine-named-types");
                hm.a.debug("gotten types " + gottenTypes);
                if (gottenTypes instanceof String) {
                    List<fq> converted = this.n.b((String) gottenTypes);
                    for (int i = 0; i < converted.size(); i++) {
                        fq type = converted.get(i);
                        this.c.put(String.valueOf(type.c()), type);
                    }
                }
            } catch (Throwable t) {
                hm.a.error("<AdClient><9>, ERROR mapping termination type:", t);
                this.d = false;
            }
        }

        public synchronized String a() {
            return this.k;
        }

        public synchronized void a(final String assets) {
            this.k = assets;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-assets", assets);
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized Set<fq> b() {
            return new HashSet(this.c.values());
        }

        public synchronized void a(Collection<fq> types) {
            this.c.clear();
            final List<fq> typesList = new ArrayList<>(types);
            for (int i = 0; i < typesList.size(); i++) {
                fq type = typesList.get(i);
                this.c.put(String.valueOf(type.c()), type);
            }
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("ad-client-state-machine-named-types", a.this.n.a(typesList));
                        hm.a.debug("SAVED NAMED TYPES SUCCESS");
                    } catch (lp e) {
                        hm.a.error("ERROR saving propery", (Throwable) e);
                    }
                }
            });
        }

        public synchronized void b(final String deviceID) {
            this.f = deviceID;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-device-id", String.valueOf(deviceID));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized boolean c() {
            return this.d;
        }

        public synchronized void a(final boolean initialized) {
            this.d = initialized;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-initialized", String.valueOf(initialized));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized String d() {
            return this.f;
        }

        public synchronized String e() {
            return this.e;
        }

        public synchronized void c(final String configVersion) {
            this.e = configVersion;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-config-version", configVersion);
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized fq d(String string) {
            return this.c.get(string);
        }

        public synchronized boolean f() {
            return this.g;
        }

        public synchronized void b(final boolean adsEnabled) {
            this.g = adsEnabled;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-ads-enabled", String.valueOf(adsEnabled));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized List<fq> g() {
            List<fq> sortedTypes;
            sortedTypes = new ArrayList<>(b());
            Collections.sort(sortedTypes, new Comparator<fq>() { // from class: iqzone.hm.a.10
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(fq o1, fq o2) {
                    return o1.f() - o2.f();
                }
            });
            return new ArrayList(sortedTypes);
        }

        public synchronized int h() {
            return this.h;
        }

        public synchronized void a(final int interval) {
            this.h = interval;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-interval", String.valueOf(interval));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized int i() {
            return this.i;
        }

        public synchronized void b(final int adsPerDay) {
            this.i = adsPerDay;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.12
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-ads-day", String.valueOf(adsPerDay));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized boolean j() {
            return this.j;
        }

        public synchronized void c(final boolean eventsDisabled) {
            this.j = eventsDisabled;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-logevent-disabled", String.valueOf(eventsDisabled));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized void e(final String homeScreens) {
            this.l = homeScreens;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-homescreens", homeScreens);
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }

        public synchronized void d(final boolean kitkatRMEnable) {
            this.m = kitkatRMEnable;
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.hm.a.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.this.b.a("postitial-rich-media-enable", String.valueOf(kitkatRMEnable));
                    } catch (lp e) {
                        hm.a.error("ERROR saving property", (Throwable) e);
                    }
                }
            });
        }
    }

    @Override // iqzone.s
    public void a(fi launchType) {
        a.debug("log requested " + this.m);
        try {
            if (launchType == null) {
                a.debug("adding requested 2");
                b();
            } else if (!this.e.j()) {
                a.debug("adding requested");
                this.g.a(new ic(System.currentTimeMillis(), this.h.b().intValue(), hs.a(launchType)));
                this.g.a(true);
            } else {
                a.debug("adding requested 3");
                b();
            }
        } catch (lp e) {
            throw new RuntimeException("<AdClient><10>, This should never happen");
        }
    }

    @Override // iqzone.s
    public void a(fq type, int adType, fi launchType, String CV, int PI) {
        try {
            if (!this.e.j()) {
                a.debug("adding impression job");
                this.g.a(new ib(type, hs.a(launchType), System.currentTimeMillis(), this.h.b().intValue(), adType, PI, CV, String.valueOf(type.b())));
            }
        } catch (lp e) {
            throw new RuntimeException("<AdClient><11>, This should never happen");
        }
    }

    @Override // iqzone.s
    public a a() {
        return this.e;
    }

    @Override // iqzone.s
    public void a(List<Integer> priorityList, fi launchType) {
        try {
            if (!this.e.j()) {
                this.g.a(new ie(hs.a(launchType), System.currentTimeMillis(), this.h.b().intValue(), priorityList));
            }
        } catch (lp e) {
            throw new RuntimeException("<AdClient><11-a>, This should never happen");
        }
    }

    @Override // iqzone.s
    public void b() {
        this.f.a(new ig());
    }

    @Override // iqzone.s
    public void c() {
        a.debug("doing resume");
        IQzoneThreadBridge.executorExecute(this.j, new Runnable() { // from class: iqzone.hm.7
            @Override // java.lang.Runnable
            public void run() {
                if (!hm.this.p) {
                    hm.this.p = true;
                    if (!hm.this.q) {
                        hm.this.f.b(true);
                        hm.this.g.b(true);
                        hm.this.f.a(true);
                        hm.this.g.a(true);
                        hm.this.f();
                        return;
                    }
                    hm.a.debug("still shutting down");
                    return;
                }
                hm.a.debug("already running");
            }
        });
    }

    @Override // iqzone.s
    public mb<String, Serializable> d() {
        return this.n;
    }

    /* JADX INFO: compiled from: AdClientImpl.java */
    static class c implements Runnable {
        private final my<fn> a;
        private final fj b;

        public c(fj context, my<fn> provider) {
            this.a = provider;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                fn receiver = this.a.b();
                this.b.b(receiver);
            } catch (lp e) {
                hm.a.error("<AdClient><4>, ERROR:", (Throwable) e);
            } catch (IllegalArgumentException ex) {
                hm.a.warn("<AdClient><3>, cant unregister", (Throwable) ex);
            } finally {
                try {
                    this.a.a(null);
                } catch (lp e2) {
                    hm.a.error("<AdClient><5>, ERROR:", (Throwable) e2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: AdClientImpl.java */
    static class b implements Runnable {
        private final my<fn> a;
        private final fj b;

        public b(fj context, my<fn> provider) {
            this.a = provider;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                fn receiver = this.a.b();
                this.b.a(receiver);
            } catch (lp e) {
                hm.a.error("<AdClient><2>, ERROR:", (Throwable) e);
            }
        }
    }

    @Override // iqzone.s
    public void a(final kw<Void, Boolean> onDone) {
        IQzoneThreadBridge.executorExecute(this.j, new Runnable() { // from class: iqzone.hm.8
            @Override // java.lang.Runnable
            public void run() {
                if (hm.this.p) {
                    try {
                        Thread.sleep(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        hm.this.q = true;
                        hm.this.p = false;
                        IQzoneThreadBridge.executorExecute(hm.this.o, new Runnable() { // from class: iqzone.hm.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                hm.this.b((kw<Void, Boolean>) onDone);
                            }
                        });
                    } catch (InterruptedException e) {
                        hm.a.error("ERROR interrupted", (Throwable) e);
                        if (onDone != null) {
                            onDone.a(false);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(kw<Void, Boolean> onDone) {
        try {
            a.info("do shutting down");
            g();
            this.f.a(true);
            while (this.f.d()) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                }
            }
            this.f.b(false);
            a.info("update config runner stopped");
            this.g.a(true);
            while (this.g.d()) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e2) {
                    a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                }
            }
            this.g.b(false);
            a.info("log event runner stopped");
            if (onDone != null) {
                onDone.a(true);
            }
            this.q = false;
            if (this.p) {
                c();
            }
        } catch (Throwable th) {
            if (onDone != null) {
                onDone.a(true);
            }
            this.q = false;
            if (this.p) {
                c();
            }
            throw th;
        }
    }
}
