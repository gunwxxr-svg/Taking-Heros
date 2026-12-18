package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TapJoyRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class cv implements aa {
    public static Set<WeakReference<cy>> b;
    private static final Logger c = null;
    private static Activity d;
    private static final Object j = null;
    public cy a;
    private final Context e;
    private final fj f;
    private final x g;
    private String h;
    private String i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cv;-><clinit>()V");
            safedk_cv_clinit_421a402a42df52abdaf178a586094b5f();
            startTimeStats.stopMeasure("Liqzone/cv;-><clinit>()V");
        }
    }

    static void safedk_cv_clinit_421a402a42df52abdaf178a586094b5f() {
        c = LoggerFactory.getLogger(cv.class);
        b = new HashSet();
        j = new Object();
    }

    public cv(Context context, fj iQzoneContext, x controlObject) {
        this.g = controlObject;
        this.e = context;
        this.f = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        c.debug("setActivity " + activity);
        synchronized (j) {
            d = activity;
        }
    }

    private static Map<String, String> a(String magicString) {
        c.info("parsing params " + magicString);
        Map<String, String> returnVals = new HashMap<>();
        String[] split = magicString.split(";");
        for (String splitItem : split) {
            if (splitItem.contains(Constants.RequestParameters.EQUAL)) {
                String[] splitAgain = splitItem.split(Constants.RequestParameters.EQUAL);
                String key = splitAgain[0];
                String value = splitAgain[1];
                returnVals.put(key, value);
                c.debug("key = " + key);
                c.debug("value = " + value);
            }
        }
        return returnVals;
    }

    @Override // iqzone.aa
    public ad a(v adSpec, Map<String, String> systemParams) {
        boolean bunk;
        boolean logs;
        long timeout;
        try {
            fq terminationType = this.g.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            this.h = parsedParams.get("TAPJOY_SDK_KEY");
            this.i = parsedParams.get("TAPJOY_PLACEMENT_NAME");
            if (parsedParams.containsKey("TAPJOY_BUNK")) {
                bunk = Boolean.parseBoolean(parsedParams.get("TAPJOY_BUNK"));
            } else {
                bunk = false;
            }
            if (parsedParams.containsKey("TAPJOY_LOGS")) {
                logs = Boolean.parseBoolean(parsedParams.get("TAPJOY_LOGS"));
            } else {
                logs = false;
            }
            c.debug("TAPJOY SDK KEY = " + this.h);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "10";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                c.debug("skipping: " + skipLess);
                return new ac() { // from class: iqzone.cv.1
                };
            }
            if (this.h == null) {
                c.debug("no sdkKey: " + this.h);
                return new ac() { // from class: iqzone.cv.3
                };
            }
            switch (AnonymousClass2.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    c.debug("interstitial");
                    if (this.a == null) {
                        this.a = new cy(this.e, this.h, this.i, adSpec.equals(v.a) || adSpec.equals(v.s), parsedParams, bunk, logs);
                        synchronized (b) {
                            b.add(new WeakReference<>(this.a));
                            break;
                        }
                    }
                    this.a.d();
                    this.a.c();
                    c.debug("attaching " + d);
                    if (d != null) {
                        this.a.a(d);
                    }
                    nf watch = new nf();
                    watch.a();
                    do {
                        c.debug("tapjoy loop");
                        if (this.a != null) {
                            if (this.a.a()) {
                                c.debug("TAPJOY failed load");
                                return new ac() { // from class: iqzone.cv.4
                                };
                            }
                            if (this.a.e()) {
                                FrameLayout frameLayout = new FrameLayout(this.e);
                                kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cv.5
                                    @Override // iqzone.kw
                                    public Void a(fi adLaunchType) {
                                        return null;
                                    }
                                };
                                final cx currentSession = this.a.b();
                                c.debug("TAPJOY loaded fine");
                                return new cw(System.currentTimeMillis(), onStart, new ai(this.f, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.cv.6
                                    @Override // iqzone.go
                                    public void a() {
                                    }

                                    @Override // iqzone.go
                                    public void b() {
                                    }
                                }, new kw<Void, Activity>() { // from class: iqzone.cv.7
                                    @Override // iqzone.kw
                                    public Void a(Activity activity) {
                                        if (currentSession != null && currentSession.a()) {
                                            currentSession.b(activity);
                                            return null;
                                        }
                                        return null;
                                    }
                                }, currentSession);
                            }
                        }
                        try {
                            Thread.sleep(100L);
                            if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                            } else {
                                timeout = 3500;
                            }
                        } catch (InterruptedException e) {
                            return new ac() { // from class: iqzone.cv.8
                            };
                        }
                    } while (watch.c() <= timeout);
                    c.debug("TAPJOY timing out");
                    return new ac() { // from class: iqzone.cv.9
                    };
                default:
                    return new ac() { // from class: iqzone.cv.10
                    };
            }
        } catch (Throwable t) {
            c.error("failed to load hypermx ad " + t.getLocalizedMessage());
            c.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.cv$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapJoyRefreshable.java */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cv$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/cv$2;-><clinit>()V");
                safedk_cv$2_clinit_c135cad0aeed775dc4d023e5852da2b4();
                startTimeStats.stopMeasure("Liqzone/cv$2;-><clinit>()V");
            }
        }

        static void safedk_cv$2_clinit_c135cad0aeed775dc4d023e5852da2b4() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.s.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[v.g.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[v.f.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[v.c.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }
}
