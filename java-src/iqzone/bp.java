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
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class bp implements aa {
    public static Set<WeakReference<bs>> a;
    private static final Logger b = null;
    private static Activity c;
    private static final Object j = null;
    private final Context d;
    private final fj e;
    private final x f;
    private String g = null;
    private String h = null;
    private String i = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bp;-><clinit>()V");
            safedk_bp_clinit_071a2d86984d532b6b824a7baba419b3();
            startTimeStats.stopMeasure("Liqzone/bp;-><clinit>()V");
        }
    }

    static void safedk_bp_clinit_071a2d86984d532b6b824a7baba419b3() {
        b = LoggerFactory.getLogger(bp.class);
        a = new HashSet();
        j = new Object();
    }

    public bp(Context context, fj iQzoneContext, x controlObject) {
        this.f = controlObject;
        this.d = context;
        this.e = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (j) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<bs>> toRemove = new HashSet<>();
                    for (WeakReference<bs> weakSession : a) {
                        bs sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.b(activity);
                        } else {
                            b.debug("HyperMX activity null");
                            if (sessionizer != null) {
                                sessionizer.e();
                            }
                        }
                    }
                    a.removeAll(toRemove);
                }
            } catch (Throwable th) {
                throw th;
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
    public ad a(v adSpec, Map<String, String> systemParams) {
        long timeout;
        try {
            fq terminationType = this.f.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            this.h = parsedParams.get("HYPERMX_DISTRIBUTOR_ID");
            this.i = parsedParams.get("HYPERMX_PROPERTY_ID");
            if (this.i != null) {
                this.i = this.i.replace("%20", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            this.g = this.e.g();
            b.debug("HYPERMX distributorID = " + this.h);
            b.debug("HYPERMX propertyID = " + this.i);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "16";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.bp.1
                };
            }
            if (this.h == null || this.i == null) {
                b.debug("no distributorID: " + this.h + "  or propertyID: " + this.i);
                return new ac() { // from class: iqzone.bp.4
                };
            }
            switch (AnonymousClass3.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    b.debug("HyperMX refresh sessionizer == null");
                    final bs sessionizer = new bs(this.d, this.h, this.i, this.g, parsedParams);
                    synchronized (a) {
                        a.add(new WeakReference<>(sessionizer));
                        break;
                    }
                    if (c != null) {
                        b.debug("HyperMX refresh  activity != null");
                        sessionizer.b(c);
                    }
                    sessionizer.d();
                    sessionizer.c();
                    nf watch = new nf();
                    watch.a();
                    do {
                        b.debug("HyperMX  refresh while (true)");
                        if (sessionizer != null) {
                            if (sessionizer.a()) {
                                return new ac() { // from class: iqzone.bp.5
                                };
                            }
                            if (sessionizer.f()) {
                                b.debug("HyperMX  refresh sessionizer.isAdAvailable()");
                                if (sessionizer.a()) {
                                    b.debug("HyperMX refresh  sessionizer.failedLoad()");
                                    return new ac() { // from class: iqzone.bp.6
                                    };
                                }
                                FrameLayout frameLayout = new FrameLayout(this.d);
                                b.debug("HyperMX  refresh new FrameLayout(context)");
                                kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bp.7
                                    @Override // iqzone.kw
                                    public Void a(fi adLaunchType) {
                                        bp.b.debug("starting " + adLaunchType);
                                        return null;
                                    }
                                };
                                b.debug("HyperMX  refresh after onStart");
                                return new bq(System.currentTimeMillis(), onStart, new ai(this.e, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.bp.8
                                    @Override // iqzone.go
                                    public void a() {
                                    }

                                    @Override // iqzone.go
                                    public void b() {
                                    }
                                }, new kw<Void, Activity>() { // from class: iqzone.bp.9
                                    @Override // iqzone.kw
                                    public Void a(Activity activity) {
                                        bp.b.debug("HyperMX  refresh callback b4 adavail");
                                        if (sessionizer != null && sessionizer.f()) {
                                            bp.b.debug("HyperMX  refresh sessionizer.isAdAvailable()");
                                            sessionizer.a(activity);
                                            return null;
                                        }
                                        return null;
                                    }
                                }, sessionizer.b());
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
                            return new ac() { // from class: iqzone.bp.10
                            };
                        }
                    } while (watch.c() <= timeout);
                    return new ac() { // from class: iqzone.bp.11
                    };
                default:
                    return new ac() { // from class: iqzone.bp.2
                    };
            }
        } catch (Throwable t) {
            b.error("failed to load hypermx ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.bp$3, reason: invalid class name */
    /* JADX INFO: compiled from: HyperMXRefreshable.java */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bp$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/bp$3;-><clinit>()V");
                safedk_bp$3_clinit_80a666319a596f28e4e89cd226a5ed8d();
                startTimeStats.stopMeasure("Liqzone/bp$3;-><clinit>()V");
            }
        }

        static void safedk_bp$3_clinit_80a666319a596f28e4e89cd226a5ed8d() {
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
