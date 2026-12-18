package iqzone;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyInterstitial;
import com.ironsource.mediationsdk.server.HttpFunctions;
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

/* JADX INFO: compiled from: AdColonyRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class aq implements aa {
    public static Set<WeakReference<at>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static final Object i = null;
    private final Context f;
    private final fj g;
    private final x h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/aq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/aq;-><clinit>()V");
            safedk_aq_clinit_a1bce8b59195f72ba9c28988262c10a2();
            startTimeStats.stopMeasure("Liqzone/aq;-><clinit>()V");
        }
    }

    static void safedk_aq_clinit_a1bce8b59195f72ba9c28988262c10a2() {
        b = LoggerFactory.getLogger(aq.class);
        a = new HashSet();
        i = new Object();
    }

    public aq(Context context, fj iQzoneContext, x controlObject) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (i) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<at>> toRemove = new HashSet<>();
                    for (WeakReference<at> weakSession : a) {
                        at sessionizer = weakSession.get();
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
            String ZONE_ID = parsedParams.get("AD_COLONY_ZONE_ID");
            String ZONE_IDS = parsedParams.get("AD_COLONY_ZONE_IDS");
            String APP_ID = parsedParams.get("AD_COLONY_APP_ID");
            if (APP_ID == null) {
                b.debug("no ZONE_ID or APP_ID " + ZONE_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + APP_ID);
                return new ac() { // from class: iqzone.aq.1
                };
            }
            b.debug("ZONE_ID APP_ID " + ZONE_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + APP_ID);
            at sessionizer = new at(this.f, ZONE_ID, ZONE_IDS, APP_ID, e, d);
            synchronized (a) {
                a.add(new WeakReference<>(sessionizer));
            }
            sessionizer.c();
            sessionizer.b();
            if (c != null) {
                sessionizer.a(c);
            }
            nf watch = new nf();
            watch.a();
            while (!sessionizer.e()) {
                if (sessionizer.a(false)) {
                    FrameLayout frameLayout = new FrameLayout(this.f);
                    kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.aq.3
                        @Override // iqzone.kw
                        public Void a(fi adLaunchType) {
                            aq.b.debug("starting " + adLaunchType);
                            return null;
                        }
                    };
                    AdColonyInterstitial ad = sessionizer.a();
                    return new ar(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.aq.4
                        @Override // iqzone.go
                        public void a() {
                        }

                        @Override // iqzone.go
                        public void b() {
                        }
                    }, ad);
                }
                try {
                    Thread.sleep(100L);
                    if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                        timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                    } else {
                        timeout = 4750;
                    }
                    if (watch.c() > timeout) {
                        return new ac() { // from class: iqzone.aq.6
                        };
                    }
                } catch (InterruptedException e2) {
                    return new ac() { // from class: iqzone.aq.5
                    };
                }
            }
            return new ac() { // from class: iqzone.aq.2
            };
        } catch (Throwable t) {
            b.error(HttpFunctions.ERROR_PREFIX, t);
            return new ac() { // from class: iqzone.aq.7
            };
        }
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = consentAvailable;
        e = gdprApplies;
    }
}
