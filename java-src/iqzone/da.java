package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.unity3d.ads.UnityAds;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UnityRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class da implements aa {
    public static Set<WeakReference<dd>> a;
    private static final Logger b = null;
    private static Activity c;
    private static final Object k = null;
    private final Context d;
    private final fj e;
    private final x f;
    private final ExecutorService g;
    private String h = null;
    private String i = null;
    private boolean j = false;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/da;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/da;-><clinit>()V");
            safedk_da_clinit_883cd09c4c79b0cae0a64d27718e3f97();
            startTimeStats.stopMeasure("Liqzone/da;-><clinit>()V");
        }
    }

    public static void safedk_UnityAds_setDebugMode_de5359f5d0d36e63972758642ac7c89a(boolean p0) {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->setDebugMode(Z)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->setDebugMode(Z)V");
            UnityAds.setDebugMode(p0);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->setDebugMode(Z)V");
        }
    }

    static void safedk_da_clinit_883cd09c4c79b0cae0a64d27718e3f97() {
        b = LoggerFactory.getLogger(da.class);
        a = new HashSet();
        k = new Object();
    }

    public da(Context context, fj iQzoneContext, x controlObject, ExecutorService bulkThreads) {
        this.f = controlObject;
        this.d = context;
        this.e = iQzoneContext;
        this.g = bulkThreads;
    }

    public static synchronized void a(Activity activity) {
        synchronized (k) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<dd>> toRemove = new HashSet<>();
                    for (WeakReference<dd> weakSession : a) {
                        dd sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.b(activity);
                        } else {
                            b.debug("Unity activity null");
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
        String placementID;
        long timeout;
        try {
            fq terminationType = this.f.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            if ("true".equalsIgnoreCase(parsedParams.get("UNITY_DEBUG_MODE"))) {
                safedk_UnityAds_setDebugMode_de5359f5d0d36e63972758642ac7c89a(true);
            } else {
                safedk_UnityAds_setDebugMode_de5359f5d0d36e63972758642ac7c89a(false);
            }
            if (parsedParams.containsKey("UNITY_GAMEID")) {
                placementID = parsedParams.get("UNITY_GAMEID");
            } else {
                placementID = parsedParams.get("UNITY_PLACEMENT_ID");
            }
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null && Boolean.parseBoolean(nativeModeString)) {
                this.j = true;
            }
            this.h = this.e.g();
            b.debug("UNITY_PLACEMENT_ID = " + placementID);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "16";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.da.1
                };
            }
            b.debug("Unity refresh sessionizer == null");
            b.debug("activity = " + c);
            final dd sessionizer = new dd(this.e, this.d, placementID, parsedParams, adSpec, this.g);
            synchronized (a) {
                a.add(new WeakReference<>(sessionizer));
            }
            if (c != null) {
                b.debug("Unity refresh  activity != null");
                sessionizer.b(c);
            }
            sessionizer.d();
            sessionizer.c();
            nf watch = new nf();
            watch.a();
            do {
                b.debug("Unity  refresh while (true)");
                if (sessionizer != null) {
                    if (sessionizer.a()) {
                        return new ac() { // from class: iqzone.da.2
                        };
                    }
                    if (sessionizer.f()) {
                        b.debug("Unity  refresh sessionizer.isAdAvailable()");
                        if (sessionizer.a()) {
                            b.debug("Unity refresh  sessionizer.failedLoad()");
                            return new ac() { // from class: iqzone.da.3
                            };
                        }
                        FrameLayout frameLayout = new FrameLayout(this.d);
                        b.debug("Unity  refresh new FrameLayout(context)");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.da.4
                            @Override // iqzone.kw
                            public Void a(fi adLaunchType) {
                                da.b.debug("starting " + adLaunchType);
                                return null;
                            }
                        };
                        b.debug("Unity  refresh after onStart");
                        return new db(System.currentTimeMillis(), onStart, new ai(this.e, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.da.5
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, new kw<Void, Activity>() { // from class: iqzone.da.6
                            @Override // iqzone.kw
                            public Void a(Activity activity) {
                                da.b.debug("Unity  refresh callback b4 adavail");
                                if (sessionizer != null && sessionizer.f()) {
                                    da.b.debug("Unity  refresh sessionizer.isAdAvailable()");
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
                    return new ac() { // from class: iqzone.da.7
                    };
                }
            } while (watch.c() <= timeout);
            return new ac() { // from class: iqzone.da.8
            };
        } catch (Throwable t) {
            b.error("failed to load Unity ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
            return new ac() { // from class: iqzone.da.9
            };
        }
    }
}
