package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HighlanderRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class it implements aa {
    public static boolean a;
    private static final Logger b = null;
    private static Set<v> c;
    private static Set<v> d;
    private static mt<String, Map<v, fy>> e;
    private final int f;
    private final String g;
    private final Executor h;
    private final x i;
    private final fj j;
    private final ExecutorService k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/it;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/it;-><clinit>()V");
            safedk_it_clinit_3d2a05703ebd9d47541b178e754861d1();
            startTimeStats.stopMeasure("Liqzone/it;-><clinit>()V");
        }
    }

    static void safedk_it_clinit_3d2a05703ebd9d47541b178e754861d1() {
        b = LoggerFactory.getLogger(it.class);
        c = Collections.synchronizedSet(new HashSet());
        d = Collections.synchronizedSet(new HashSet());
        c.add(v.a);
        c.add(v.b);
        c.add(v.c);
        c.add(v.d);
        c.add(v.e);
        c.add(v.f);
        c.add(v.g);
        c.add(v.h);
        c.add(v.i);
        c.add(v.j);
        d.add(v.o);
        d.add(v.p);
        d.add(v.q);
        d.add(v.r);
        d.add(v.b);
        d.add(v.c);
        d.add(v.d);
        d.add(v.e);
        d.add(v.f);
        d.add(v.k);
        d.add(v.l);
        d.add(v.m);
        d.add(v.n);
        d.add(v.o);
        d.add(v.p);
        d.add(v.q);
        d.add(v.r);
        d.add(v.s);
    }

    public it(fj context, x controlObject, String cv, int pi, ExecutorService bulkThreads) {
        this.k = bulkThreads;
        this.j = context;
        this.i = controlObject;
        this.g = cv;
        this.f = pi;
        synchronized (this) {
            if (e == null) {
                e = fr.a(context);
            }
        }
        this.h = new lf(bulkThreads);
    }

    public static Map<String, String> a(String magicString) {
        b.info("parsing params " + magicString);
        Map<String, String> returnVals = new HashMap<>();
        String[] split = magicString.split(";");
        for (String splitItem : split) {
            if (splitItem.contains(Constants.RequestParameters.EQUAL)) {
                String[] splitAgain = splitItem.split(Constants.RequestParameters.EQUAL);
                String key = splitAgain[0];
                String value = splitAgain[1];
                returnVals.put(key, value);
                b.debug("key = " + key);
                b.debug("value = " + value);
            }
        }
        return returnVals;
    }

    @Override // iqzone.aa
    public ad a(v vVar, Map<String, String> map) {
        String str;
        String str2;
        ad adVar;
        b.debug("Attempting refresh for " + vVar);
        try {
            Map<String, String> mapA = a(this.i.a().b().e());
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key.startsWith("CV_RANGE_")) {
                    String[] strArrSplit = key.replace("CV_RANGE_", "").split("_");
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    for (int i3 = i; i3 <= i2; i3++) {
                        map2.put("SCHEMA_" + i3, value);
                    }
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                String str3 = (String) entry2.getKey();
                String str4 = (String) entry2.getValue();
                if (!mapA.containsKey(str3)) {
                    mapA.put(str3, str4);
                }
            }
            if ("true".equals(mapA.get("DISABLE_YUME"))) {
                a = true;
            }
            if ("true".equals(mapA.get("ENABLE_YUME"))) {
                a = false;
            }
            boolean zW = this.j.w();
            if (!mapA.containsKey("IGNORE_TABLET_CONDITION")) {
                if (!zW && !c.contains(vVar)) {
                    return new ac() { // from class: iqzone.it.1
                    };
                }
                if (zW && !d.contains(vVar)) {
                    return new ac() { // from class: iqzone.it.7
                    };
                }
            }
            if (!zW && mapA.containsKey("TABLET_ONLY")) {
                return new ac() { // from class: iqzone.it.8
                };
            }
            if (zW && mapA.containsKey("PHONE_ONLY")) {
                return new ac() { // from class: iqzone.it.9
                };
            }
            mapA.remove("DEVICE_IP_ADDRESS");
            if (mapA.containsKey("SCHEMA_" + this.g)) {
                str = mapA.get("SCHEMA_" + this.g);
            } else {
                str = mapA.get("DEFAULT_SCHEMA");
            }
            b.debug("highlander provider loadAd " + str);
            if (str == null) {
                b.info("schema null, can't load ad");
                return new ac() { // from class: iqzone.it.10
                };
            }
            if (str.contains("!!!")) {
                String[] strArrSplit2 = str.split("!!!");
                String str5 = strArrSplit2[0];
                str2 = strArrSplit2[1];
                Integer.parseInt(strArrSplit2[2]);
            } else {
                str2 = str;
            }
            try {
                Map<v, fy> mapA2 = e.a(str2);
                if (mapA2 == null) {
                    b.error("Couldn't load schema, null from loader");
                    return new ac() { // from class: iqzone.it.12
                    };
                }
                HashMap map3 = new HashMap(map);
                map3.put("BUILD_CV", this.g);
                map3.put("BUILD_PI", String.valueOf(this.f));
                map3.putAll(mapA);
                b.debug("creating highlander");
                try {
                    final mw mwVar = new mw();
                    fs fsVar = new fs(this.j, mapA2, map3, this.k, new ft() { // from class: iqzone.it.13
                        @Override // iqzone.ft
                        public void a() {
                        }
                    });
                    b.debug(com.my.target.aa.e.bi);
                    if (map3.get("BUNK") == null) {
                        final ge geVarA = fsVar.a(vVar);
                        final Map<String, String> mapB = geVarA.b();
                        try {
                            final fp fpVarE = this.j.e();
                            final iu iuVar = new iu(System.currentTimeMillis(), new kw<Void, fi>() { // from class: iqzone.it.14
                                @Override // iqzone.kw
                                public Void a(fi value2) {
                                    it.b.debug("onStart");
                                    geVarA.a();
                                    return null;
                                }
                            }, fpVarE, mapB);
                            mwVar.a(iuVar);
                            final gd gdVar = new gd() { // from class: iqzone.it.2
                                boolean a;
                                boolean b;
                                private boolean g;

                                @Override // iqzone.gd
                                public void a(final fo createdView, go listener) {
                                    iuVar.a(listener);
                                    it.b.debug("onCreated");
                                    it.this.j.a().a(new Runnable() { // from class: iqzone.it.2.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            it.b.debug("running create on main thread");
                                            if (createdView != null) {
                                                it.b.debug("created not null");
                                                fpVarE.a(createdView, null);
                                            } else {
                                                it.b.error("refreshable view was null");
                                            }
                                        }
                                    });
                                }

                                @Override // iqzone.gd
                                public void a(gv e2) {
                                    it.b.error("FAILED TO CREATE AD VIEW: " + e2);
                                }

                                @Override // iqzone.gd
                                public void a() {
                                    if (!this.a) {
                                        it.b.debug("onComplete videoStarted " + iuVar);
                                        iu myLoadedAD = iuVar;
                                        if (myLoadedAD != null) {
                                            myLoadedAD.getPropertyStates().a("ON_DISMISSED", "true");
                                        }
                                    }
                                }

                                @Override // iqzone.gd
                                public void b() {
                                    if (!this.b) {
                                        this.b = true;
                                        it.b.debug("onComplete videoStarted " + iuVar);
                                        iu myLoadedAD = iuVar;
                                        if (myLoadedAD != null) {
                                            myLoadedAD.getPropertyStates().a("VIDEO_STARTED", "true");
                                        }
                                    }
                                }

                                @Override // iqzone.gd
                                public void a(boolean skipped) {
                                    if (!this.g) {
                                        this.g = true;
                                        iu myLoadedAD = iuVar;
                                        if (myLoadedAD != null) {
                                            if (skipped) {
                                                myLoadedAD.getPropertyStates().a("VIDEO_SKIPPED", "true");
                                            } else {
                                                myLoadedAD.getPropertyStates().a("VIDEO_DONE", "true");
                                                ha.b((String) mapB.get("REWARDED_VIDEO_COMPLETION_URL"));
                                            }
                                        }
                                    }
                                }

                                @Override // iqzone.gd
                                public void c() {
                                    iu myLoadedAD = iuVar;
                                    if (myLoadedAD != null) {
                                        myLoadedAD.getPropertyStates().a("ALLOW_EXPAND_ON_INTERACTION", "true");
                                    }
                                }
                            };
                            this.j.a().a(new Runnable() { // from class: iqzone.it.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        geVarA.a(gdVar);
                                    } catch (gv e2) {
                                        it.b.error("ERROR creating ad ", (Throwable) e2);
                                    }
                                }
                            });
                            adVar = iuVar;
                        } catch (Throwable th) {
                            b.error(HttpFunctions.ERROR_PREFIX, th);
                            adVar = new ac() { // from class: iqzone.it.4
                            };
                        }
                    } else {
                        b.info("#############################################BUNK#############################################");
                        adVar = new ac() { // from class: iqzone.it.5
                        };
                    }
                    return adVar;
                } catch (gv e2) {
                    b.error("HighlanderException: ", (Throwable) e2);
                }
            } catch (lp e3) {
                b.error("Couldn't load schema ", (Throwable) e3);
                return new ac() { // from class: iqzone.it.11
                };
            }
        } catch (lp e4) {
            b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e4);
        }
        return new ac() { // from class: iqzone.it.6
        };
    }
}
