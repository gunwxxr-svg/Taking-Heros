package iqzone;

import android.app.Activity;
import android.content.Context;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: YuMeRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class dm implements aa {
    public static dp a;
    private static final Logger b = null;
    private static final Object c = null;
    private static boolean d;
    private static Activity e;
    private static boolean f;
    private static String g;
    private static String h;
    private static final Executor l = null;
    private final Context i;
    private final fj j;
    private final x k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dm;-><clinit>()V");
            safedk_dm_clinit_a6718152f5a3e2b87f32650c49f2c8ab();
            startTimeStats.stopMeasure("Liqzone/dm;-><clinit>()V");
        }
    }

    static void safedk_dm_clinit_a6718152f5a3e2b87f32650c49f2c8ab() {
        b = LoggerFactory.getLogger(dm.class);
        c = new Object();
        l = new lb(Executors.newSingleThreadExecutor());
    }

    public dm(Context context, fj iQzoneContext, x controlObject) {
        this.k = controlObject;
        this.i = context;
        this.j = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        b.debug("YuMe setting activity " + f + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + d + activity);
        if (it.a) {
            b.debug("disable yume");
            e = null;
            IQzoneThreadBridge.executorExecute(l, new Runnable() { // from class: iqzone.dm.1
                @Override // java.lang.Runnable
                public void run() {
                    if (dm.a != null) {
                        dm.a.c();
                        dm.a = null;
                    }
                }
            });
        } else {
            synchronized (c) {
                e = activity;
                if (activity != null && a != null) {
                    a.a(activity);
                } else {
                    b.debug("YuMe activity null");
                    if (a != null) {
                        a.d();
                    }
                }
            }
        }
    }

    private static Map<String, String> a(String magicString) {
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
    public ad a(final v adSpec, Map<String, String> systemParams) {
        long timeout;
        try {
            fq terminationType = this.k.a().b();
            final Map<String, String> parsedParams = a(terminationType.e());
            h = parsedParams.get("YUME_DOMAIN");
            g = parsedParams.get("YUME_CONFIG_ID");
            if (h == null || g == null) {
                b.debug("YuMe no domain or configID");
                return new ac() { // from class: iqzone.dm.2
                };
            }
            if (a == null) {
                a = new dp(this.i, g, h);
            }
            a.b();
            if (e != null) {
                a.a(e);
            }
            nf watch = new nf();
            watch.a();
            do {
                if (a != null && a.a(false)) {
                    final m frameLayout = new m(this.i);
                    kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.dm.3
                        @Override // iqzone.kw
                        public Void a(final fi adLaunchType) {
                            final nf watch2 = new nf();
                            watch2.a();
                            Runnable showRunnable = new Runnable() { // from class: iqzone.dm.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    boolean doShow;
                                    if (watch2.c() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                                        dm.b.debug("attempting to show yume");
                                        try {
                                            if (adLaunchType == fi.c && (v.a == adSpec || v.s == adSpec)) {
                                                dm.b.debug("YuMe permitted ad type");
                                                synchronized (dm.class) {
                                                    synchronized (dm.c) {
                                                        if (dm.a != null) {
                                                            doShow = dm.a.a(true);
                                                        } else {
                                                            doShow = false;
                                                        }
                                                    }
                                                }
                                            } else if ("true".equals(parsedParams.get("YUME_ALLOW_OTHER_SPOTS"))) {
                                                synchronized (dm.class) {
                                                    synchronized (dm.c) {
                                                        if (dm.a != null) {
                                                            doShow = dm.a.a(true);
                                                        } else {
                                                            doShow = false;
                                                        }
                                                    }
                                                }
                                            } else {
                                                doShow = false;
                                            }
                                            if (doShow) {
                                                if (dm.a != null) {
                                                    dm.a.a(frameLayout);
                                                    return;
                                                } else {
                                                    frameLayout.postDelayed(this, 1000L);
                                                    return;
                                                }
                                            }
                                            frameLayout.postDelayed(this, 1000L);
                                        } catch (Throwable t) {
                                            dm.b.error(HttpFunctions.ERROR_PREFIX, t);
                                        }
                                    }
                                }
                            };
                            frameLayout.postDelayed(showRunnable, 1000L);
                            return null;
                        }
                    };
                    b.debug("returning ad");
                    return new dn(System.currentTimeMillis(), onStart, new ai(this.j, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.dm.4
                        @Override // iqzone.go
                        public void a() {
                        }

                        @Override // iqzone.go
                        public void b() {
                        }
                    });
                }
                try {
                    Thread.sleep(100L);
                    if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                        timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                    } else {
                        timeout = 3500;
                    }
                } catch (InterruptedException e2) {
                    return new ac() { // from class: iqzone.dm.5
                    };
                }
            } while (watch.c() <= timeout);
            return new ac() { // from class: iqzone.dm.6
            };
        } catch (Throwable t) {
            b.error(HttpFunctions.ERROR_PREFIX, t);
            return new ac() { // from class: iqzone.dm.7
            };
        }
    }
}
