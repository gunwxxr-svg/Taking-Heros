package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.avocarrot.sdk.Avocarrot;
import com.avocarrot.sdk.banner.BannerAd;
import com.avocarrot.sdk.banner.BannerAdPool;
import com.avocarrot.sdk.banner.listeners.BannerAdCallback;
import com.avocarrot.sdk.mediation.BannerSize;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.ironsource.sdk.constants.Constants;
import com.p002iqzone.android.context.module.avocarrot.AvoCarrotRefreshedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AvoCarrotRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class bl implements aa {
    public static Set<WeakReference<bn>> a;
    private static final Logger b = null;
    private static Activity c;
    private static final Object g = null;
    private final Context d;
    private final fj e;
    private final x f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bl;-><clinit>()V");
            safedk_bl_clinit_2dca576d2a23c477e6c0044bfd6ac5b7();
            startTimeStats.stopMeasure("Liqzone/bl;-><clinit>()V");
        }
    }

    static void safedk_bl_clinit_2dca576d2a23c477e6c0044bfd6ac5b7() {
        b = LoggerFactory.getLogger(bl.class);
        a = new HashSet();
        g = new Object();
    }

    public bl(Context context, fj iQzoneContext, x controlObject) {
        this.f = controlObject;
        this.d = context;
        this.e = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (g) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<bn>> toRemove = new HashSet<>();
                    for (WeakReference<bn> weakSession : a) {
                        bn sessionizer = weakSession.get();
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
            fq terminationType = this.f.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            String APP_ID = parsedParams.get("AVOCARROT_APP_ID");
            boolean testMode = parsedParams.get("TEST_MODE") != null && parsedParams.get("TEST_MODE").equalsIgnoreCase("true");
            boolean useWide = parsedParams.get("USE_WIDE") == null || parsedParams.get("USE_WIDE").equalsIgnoreCase("true");
            Avocarrot.setTestMode(testMode);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "15";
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
                return new ac() { // from class: iqzone.bl.1
                };
            }
            if (APP_ID == null) {
                b.debug("no APP_ID " + APP_ID);
                return new ac() { // from class: iqzone.bl.7
                };
            }
            switch (AnonymousClass6.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if (nativeMode) {
                        b.debug("starting avo request");
                        bn sessionizer = new bn(this.d, APP_ID, (adSpec == v.a || adSpec == v.s) ? "video" : AppnextAPI.TYPE_STATIC, parsedParams);
                        synchronized (a) {
                            a.add(new WeakReference<>(sessionizer));
                            break;
                        }
                        sessionizer.c();
                        sessionizer.b();
                        if (c != null) {
                            sessionizer.a(c);
                            nf watch = new nf();
                            watch.a();
                            do {
                                if (sessionizer != null) {
                                    if (sessionizer.a()) {
                                        return new ac() { // from class: iqzone.bl.9
                                        };
                                    }
                                    if (sessionizer.e()) {
                                        FrameLayout frameLayout = new FrameLayout(this.d);
                                        return new AvoCarrotRefreshedAd(System.currentTimeMillis(), new ai(this.e, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.bl.10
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
                                } catch (InterruptedException e) {
                                    return new ac() { // from class: iqzone.bl.11
                                    };
                                }
                            } while (watch.c() <= timeout);
                            return new ac() { // from class: iqzone.bl.12
                            };
                        }
                        return new ac() { // from class: iqzone.bl.8
                        };
                    }
                    return new ac() { // from class: iqzone.bl.13
                    };
                case 4:
                    return a(BannerSize.BANNER_SIZE_320x50, parsedParams);
                case 5:
                    return a(BannerSize.BANNER_SIZE_300x250, parsedParams);
                default:
                    return new ac() { // from class: iqzone.bl.14
                    };
            }
        } catch (Throwable t) {
            b.error("failed to load admob ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.bl$6, reason: invalid class name */
    /* JADX INFO: compiled from: AvoCarrotRefreshable.java */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bl$6;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/bl$6;-><clinit>()V");
                safedk_bl$6_clinit_1062568f34b0ae48e604a8f368f31d1d();
                startTimeStats.stopMeasure("Liqzone/bl$6;-><clinit>()V");
            }
        }

        static void safedk_bl$6_clinit_1062568f34b0ae48e604a8f368f31d1d() {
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

    private ad a(final BannerSize size, final Map<String, String> parsedParams) {
        long timeout;
        boolean interrupt;
        b.info("static banner type");
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.bl.2
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        if (c == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.bl.3
            };
        }
        af handler = new af(Looper.getMainLooper());
        final String APP_ID = parsedParams.get("AVOCARROT_APP_ID");
        handler.post(new Runnable() { // from class: iqzone.bl.4
            public static BannerAd safedk_BannerAdPool_load_7f3619f418ae944d9ab77a5cf4d8e6fb(Activity p0, String p1, ViewGroup p2, BannerSize p3, BannerAdCallback p4) {
                com.safedk.android.utils.Logger.d("Avocarrot|SafeDK: Call> Lcom/avocarrot/sdk/banner/BannerAdPool;->load(Landroid/app/Activity;Ljava/lang/String;Landroid/view/ViewGroup;Lcom/avocarrot/sdk/mediation/BannerSize;Lcom/avocarrot/sdk/banner/listeners/BannerAdCallback;)Lcom/avocarrot/sdk/banner/BannerAd;");
                if (!DexBridge.isSDKEnabled("com.avocarrot")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/banner/BannerAdPool;->load(Landroid/app/Activity;Ljava/lang/String;Landroid/view/ViewGroup;Lcom/avocarrot/sdk/mediation/BannerSize;Lcom/avocarrot/sdk/banner/listeners/BannerAdCallback;)Lcom/avocarrot/sdk/banner/BannerAd;");
                BannerAd bannerAdLoad = BannerAdPool.load(p0, p1, p2, p3, p4);
                startTimeStats.stopMeasure("Lcom/avocarrot/sdk/banner/BannerAdPool;->load(Landroid/app/Activity;Ljava/lang/String;Landroid/view/ViewGroup;Lcom/avocarrot/sdk/mediation/BannerSize;Lcom/avocarrot/sdk/banner/listeners/BannerAdCallback;)Lcom/avocarrot/sdk/banner/BannerAd;");
                return bannerAdLoad;
            }

            public static void safedk_BannerAd_setAutoRefreshEnabled_deaf211416dc24a8f9a90a9f90a05629(BannerAd p0, boolean p1) {
                com.safedk.android.utils.Logger.d("Avocarrot|SafeDK: Call> Lcom/avocarrot/sdk/banner/BannerAd;->setAutoRefreshEnabled(Z)V");
                if (DexBridge.isSDKEnabled("com.avocarrot")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/banner/BannerAd;->setAutoRefreshEnabled(Z)V");
                    p0.setAutoRefreshEnabled(p1);
                    startTimeStats.stopMeasure("Lcom/avocarrot/sdk/banner/BannerAd;->setAutoRefreshEnabled(Z)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                final RelativeLayout relativeLayout = new RelativeLayout(bl.this.d);
                RelativeLayout.LayoutParams paramsHolder = new RelativeLayout.LayoutParams(-1, -1);
                relativeLayout.setLayoutParams(paramsHolder);
                RelativeLayout bannerView = new RelativeLayout(bl.this.d);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(nd.a(bl.this.d.getResources(), size.width), nd.a(bl.this.d.getResources(), size.height));
                params.addRule(13);
                bannerView.setLayoutParams(params);
                if (bannerView != null) {
                    relativeLayout.addView(bannerView);
                }
                BannerAd bannerAd = safedk_BannerAdPool_load_7f3619f418ae944d9ab77a5cf4d8e6fb(bl.c, APP_ID, bannerView, size, new BannerAdCallback() { // from class: iqzone.bl.4.1
                    @Override // com.avocarrot.sdk.banner.listeners.BannerAdCallback
                    public void onAdLoaded(@NonNull BannerAd bannerAd2) {
                        bl.b.info("loaded success");
                        if (bannerAd2 != null) {
                            bl.b.debug("created not null");
                            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bl.4.1.1
                                @Override // iqzone.kw
                                public Void a(fi value) {
                                    bl.b.debug("onStart");
                                    return null;
                                }
                            };
                            long loadedTime = System.currentTimeMillis();
                            bm loadedRefreshableAd = new bm(loadedTime, onStart, new ai(bl.this.e, relativeLayout), parsedParams, new go() { // from class: iqzone.bl.4.1.2
                                @Override // iqzone.go
                                public void a() {
                                }

                                @Override // iqzone.go
                                public void b() {
                                }
                            });
                            pushProvider.a(loadedRefreshableAd);
                            return;
                        }
                        bl.b.info("ad null returning no ad");
                        pushProvider.a(new ac() { // from class: iqzone.bl.4.1.3
                        });
                    }

                    @Override // com.avocarrot.sdk.banner.listeners.BannerAdCallback
                    public void onAdFailed(@NonNull BannerAd bannerAd2, @NonNull ResponseStatus responseStatus) {
                        bl.b.info("onAdLoadFailed " + responseStatus.name());
                        pushProvider.a(new ac() { // from class: iqzone.bl.4.1.4
                        });
                    }

                    @Override // com.avocarrot.sdk.banner.listeners.BannerAdCallback
                    public void onAdOpened(@NonNull BannerAd bannerAd2) {
                        bl.b.info("onAdOpened ");
                    }

                    @Override // com.avocarrot.sdk.banner.listeners.BannerAdCallback
                    public void onAdClicked(@NonNull BannerAd bannerAd2) {
                        bl.b.info("onAdClicked ");
                    }

                    @Override // com.avocarrot.sdk.banner.listeners.BannerAdCallback
                    public void onAdClosed(@NonNull BannerAd bannerAd2) {
                        bl.b.info("onAdClosed ");
                    }
                });
                safedk_BannerAd_setAutoRefreshEnabled_deaf211416dc24a8f9a90a9f90a05629(bannerAd, false);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            do {
                if (pushProvider.b() == null) {
                    interrupt = false;
                    try {
                        pushProvider.wait(20L);
                    } catch (InterruptedException e) {
                        interrupt = true;
                    }
                    if (timeout < timeoutWatch.c()) {
                        b.info("TIMEOUT EXPIRED");
                        interrupt = true;
                    }
                } else {
                    ad loadedAd = pushProvider.b();
                    b.debug("returning ad unit " + loadedAd);
                    return pushProvider.b();
                }
            } while (!interrupt);
            interrupted.a(true);
            ao adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.bl.5
            };
        }
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
    }
}
