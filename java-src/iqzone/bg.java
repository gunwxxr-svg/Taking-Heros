package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.appnext.base.Appnext;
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

/* JADX INFO: compiled from: AppNextRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class bg implements aa {
    public static Set<WeakReference<bj>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static boolean i;
    private static final Object j = null;
    private final Context f;
    private final fj g;
    private final x h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bg;-><clinit>()V");
            safedk_bg_clinit_07b8f44157788aab4bdfc193abe44602();
            startTimeStats.stopMeasure("Liqzone/bg;-><clinit>()V");
        }
    }

    public static void safedk_Appnext_init_7bf4862c07274909caa683ed11e48bea(Context p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/base/Appnext;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/Appnext;->init(Landroid/content/Context;)V");
            Appnext.init(p0);
            startTimeStats.stopMeasure("Lcom/appnext/base/Appnext;->init(Landroid/content/Context;)V");
        }
    }

    public static void safedk_Appnext_setParam_5c741e93bc8f249c4c0040ea9aac55b2(String p0, String p1) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/base/Appnext;->setParam(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/Appnext;->setParam(Ljava/lang/String;Ljava/lang/String;)V");
            Appnext.setParam(p0, p1);
            startTimeStats.stopMeasure("Lcom/appnext/base/Appnext;->setParam(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    static void safedk_bg_clinit_07b8f44157788aab4bdfc193abe44602() {
        b = LoggerFactory.getLogger(bg.class);
        a = new HashSet();
        j = new Object();
    }

    public bg(Context context, fj iQzoneContext, x controlObject) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
        safedk_Appnext_init_7bf4862c07274909caa683ed11e48bea(context);
        i = true;
        a(d, e);
    }

    public static synchronized void a(Activity activity) {
        synchronized (j) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<bj>> toRemove = new HashSet<>();
                    for (WeakReference<bj> weakSession : a) {
                        bj sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.a(activity);
                        } else {
                            b.debug("YuMe activity null");
                            if (sessionizer != null) {
                                sessionizer.d();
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
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            String APP_ID = parsedParams.get("APPNEXT_APP_ID");
            if (parsedParams.get("TEST_MODE") == null || parsedParams.get("TEST_MODE").equalsIgnoreCase("true")) {
            }
            boolean useWide = parsedParams.get("USE_WIDE") == null || parsedParams.get("USE_WIDE").equalsIgnoreCase("true");
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "19";
            }
            String bannerModeString = parsedParams.get("BANNER_MODE");
            if (bannerModeString != null) {
                Boolean.parseBoolean(bannerModeString);
            }
            boolean nativeMode = false;
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null) {
                nativeMode = Boolean.parseBoolean(nativeModeString);
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.bg.1
                };
            }
            if (APP_ID == null) {
                b.debug("no APP_ID " + APP_ID);
                return new ac() { // from class: iqzone.bg.4
                };
            }
            switch (AnonymousClass3.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if (nativeMode) {
                        b.debug("starting appnext request");
                        bj sessionizer = new bj(this.f, APP_ID, (adSpec == v.a || adSpec == v.s) ? "video" : AppnextAPI.TYPE_STATIC, parsedParams);
                        synchronized (a) {
                            a.add(new WeakReference<>(sessionizer));
                            break;
                        }
                        sessionizer.c();
                        sessionizer.b();
                        if (c != null) {
                            sessionizer.a(c);
                        }
                        nf watch = new nf();
                        watch.a();
                        do {
                            if (sessionizer != null) {
                                if (sessionizer.a()) {
                                    return new ac() { // from class: iqzone.bg.5
                                    };
                                }
                                if (sessionizer.e()) {
                                    FrameLayout frameLayout = new FrameLayout(this.f);
                                    return new bh(System.currentTimeMillis(), new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.bg.6
                                        @Override // iqzone.go
                                        public void a() {
                                        }

                                        @Override // iqzone.go
                                        public void b() {
                                        }
                                    }, sessionizer.a, adSpec == v.a || adSpec == v.s, useWide);
                                }
                            }
                            try {
                                Thread.sleep(100L);
                                if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                    timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                                } else {
                                    timeout = 3500;
                                }
                            } catch (InterruptedException e2) {
                                return new ac() { // from class: iqzone.bg.7
                                };
                            }
                        } while (watch.c() <= timeout);
                        return new ac() { // from class: iqzone.bg.8
                        };
                    }
                    return new ac() { // from class: iqzone.bg.9
                    };
                case 4:
                    return new ac() { // from class: iqzone.bg.10
                    };
                case 5:
                    return new ac() { // from class: iqzone.bg.11
                    };
                default:
                    return new ac() { // from class: iqzone.bg.2
                    };
            }
        } catch (Throwable t) {
            b.error("failed to load admob ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.bg$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppNextRefreshable.java */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bg$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/bg$3;-><clinit>()V");
                safedk_bg$3_clinit_fa61c21654cd0babb4d22141af59a0c4();
                startTimeStats.stopMeasure("Liqzone/bg$3;-><clinit>()V");
            }
        }

        static void safedk_bg$3_clinit_fa61c21654cd0babb4d22141af59a0c4() {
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

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = consentAvailable;
        e = gdprApplies;
        if (i && gdprApplies) {
            safedk_Appnext_setParam_5c741e93bc8f249c4c0040ea9aac55b2("consent", String.valueOf(consentAvailable));
        }
    }
}
