package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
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

/* JADX INFO: compiled from: AppLovinRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class ba implements aa {
    public static Set<WeakReference<be>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static boolean l;
    private static final Object n = null;
    private final Context f;
    private final fj g;
    private final x h;
    private String i = null;
    private String j = null;
    private boolean k = false;
    private String m;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ba;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ba;-><clinit>()V");
            safedk_ba_clinit_4b4b3479ed4546aacbf0329b1454d917();
            startTimeStats.stopMeasure("Liqzone/ba;-><clinit>()V");
        }
    }

    public static void safedk_AppLovinPrivacySettings_setHasUserConsent_564390288018b1e4f6e5311e729ac44d(boolean p0, Context p1) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinPrivacySettings;->setHasUserConsent(ZLandroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinPrivacySettings;->setHasUserConsent(ZLandroid/content/Context;)V");
            AppLovinPrivacySettings.setHasUserConsent(p0, p1);
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinPrivacySettings;->setHasUserConsent(ZLandroid/content/Context;)V");
        }
    }

    public static void safedk_AppLovinSdk_initializeSdk_bcace5bc50dee7d4430d4db76d031a4c(Context p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->initializeSdk(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdk;->initializeSdk(Landroid/content/Context;)V");
            AppLovinSdk.initializeSdk(p0);
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->initializeSdk(Landroid/content/Context;)V");
        }
    }

    static void safedk_ba_clinit_4b4b3479ed4546aacbf0329b1454d917() {
        b = LoggerFactory.getLogger(ba.class);
        a = new HashSet();
        n = new Object();
    }

    public ba(Context context, fj iQzoneContext, x controlObject) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        if (!l) {
            safedk_AppLovinSdk_initializeSdk_bcace5bc50dee7d4430d4db76d031a4c(activity.getApplicationContext());
            l = true;
        }
        synchronized (n) {
            c = activity;
            synchronized (a) {
                Set<WeakReference<be>> toRemove = new HashSet<>();
                for (WeakReference<be> weakSession : a) {
                    be sessionizer = weakSession.get();
                    if (sessionizer == null) {
                        toRemove.add(weakSession);
                    } else if (activity != null && sessionizer != null) {
                        sessionizer.a(activity);
                    } else {
                        b.debug("AppLovin activity null");
                        if (sessionizer != null) {
                            sessionizer.c();
                        }
                    }
                }
                a.removeAll(toRemove);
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
            b();
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            this.m = parsedParams.get("APPLOVIN_SDK_KEY");
            this.j = parsedParams.get("APPLOVIN_ZONE_ID");
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null && Boolean.parseBoolean(nativeModeString)) {
                this.k = true;
            }
            boolean dontCheckLoaded = true;
            String dontCheckLoadedString = parsedParams.get("DONT_CHECK_LOADED");
            if (dontCheckLoadedString != null) {
                dontCheckLoaded = Boolean.parseBoolean(dontCheckLoadedString);
            }
            this.i = this.g.g();
            b.debug("APPLOVIN_SDK_KEY = " + this.m);
            b.debug("APPLOVIN_ZONE_ID = " + this.j);
            b.debug("NATIVE_MODE = " + this.k);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "16";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.ba.1
                };
            }
            b.debug("AppLovin refresh sessionizer == null");
            b.debug("activity = " + c);
            be sessionizer = new be(this.g, this.f, this.m, this.j, parsedParams, adSpec, dontCheckLoaded);
            synchronized (a) {
                a.add(new WeakReference<>(sessionizer));
            }
            if (c != null) {
                b.debug("AppLovin refresh  activity != null");
                sessionizer.a(c);
            }
            sessionizer.b();
            sessionizer.a();
            final bd currentSession = sessionizer.a;
            nf watch = new nf();
            watch.a();
            do {
                b.debug("AppLovin  refresh while (true)");
                if (currentSession != null) {
                    if (currentSession.c()) {
                        return new ac() { // from class: iqzone.ba.2
                        };
                    }
                    if (currentSession.b()) {
                        b.debug("AppLovin  refresh sessionizer.isAdAvailable() " + adSpec);
                        if (this.k) {
                            return currentSession.d();
                        }
                        if (adSpec == v.f || adSpec == v.c) {
                            b.debug("AppLovin  refresh sessionizer.isAdAvailable() " + adSpec);
                            return currentSession.a();
                        }
                        if (currentSession.c()) {
                            b.debug("AppLovin refresh  sessionizer.failedLoad()");
                            return new ac() { // from class: iqzone.ba.3
                            };
                        }
                        FrameLayout frameLayout = new FrameLayout(this.f);
                        b.debug("AppLovin  refresh new FrameLayout(context)");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.ba.4
                            @Override // iqzone.kw
                            public Void a(fi adLaunchType) {
                                ba.b.debug("starting " + adLaunchType);
                                return null;
                            }
                        };
                        b.debug("AppLovin  refresh after onStart");
                        return new bb(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.ba.5
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, new kw<Void, Activity>() { // from class: iqzone.ba.6
                            @Override // iqzone.kw
                            public Void a(Activity activity) {
                                ba.b.debug("AppLovin  refresh callback b4 adavail");
                                if (currentSession != null && currentSession.b()) {
                                    ba.b.debug("AppLovin  refresh sessionizer.isAdAvailable()");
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
                } catch (InterruptedException e2) {
                    return new ac() { // from class: iqzone.ba.7
                    };
                }
            } while (watch.c() <= timeout);
            return new ac() { // from class: iqzone.ba.8
            };
        } catch (Throwable t) {
            b.error("failed to load AppLovin ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
            return new ac() { // from class: iqzone.ba.9
            };
        }
    }

    private void b() {
        safedk_AppLovinPrivacySettings_setHasUserConsent_564390288018b1e4f6e5311e729ac44d(e && d, this.f);
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = consentAvailable;
        e = gdprApplies;
    }
}
