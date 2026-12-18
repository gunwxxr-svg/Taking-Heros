package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.sdk.constants.Constants;
import com.mopub.common.MoPub;
import com.mopub.common.SdkConfiguration;
import com.mopub.common.SdkInitializationListener;
import com.mopub.common.privacy.PersonalInfoManager;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.mopub.nativeads.MediaViewBinder;
import com.mopub.nativeads.MoPubAdRenderer;
import com.mopub.nativeads.MoPubNative;
import com.mopub.nativeads.MoPubStaticNativeAdRenderer;
import com.mopub.nativeads.MoPubVideoNativeAdRenderer;
import com.mopub.nativeads.NativeAd;
import com.mopub.nativeads.NativeErrorCode;
import com.mopub.nativeads.ViewBinder;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchService;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class cf implements aa {
    public static Set<WeakReference<ck>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static MoPubView p;
    private static boolean r;
    private static final Object s = null;
    private final Context f;
    private final fj g;
    private final x h;
    private final ExecutorService i;
    private final BaseIQZoneNativeViewBinder j;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private String n;
    private String o;
    private SdkInitializationListener q;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cf;-><clinit>()V");
            safedk_cf_clinit_02024028c00ddd6a74e8a22d460e2c31();
            startTimeStats.stopMeasure("Liqzone/cf;-><clinit>()V");
        }
    }

    public static void safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(MoPubView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->destroy()V");
        }
    }

    public static PersonalInfoManager safedk_MoPub_getPersonalInformationManager_8e1ec155c872d802c9f4a3644d6ec5a0() {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->getPersonalInformationManager()Lcom/mopub/common/privacy/PersonalInfoManager;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (PersonalInfoManager) DexBridge.generateEmptyObject("Lcom/mopub/common/privacy/PersonalInfoManager;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->getPersonalInformationManager()Lcom/mopub/common/privacy/PersonalInfoManager;");
        PersonalInfoManager personalInformationManager = MoPub.getPersonalInformationManager();
        startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->getPersonalInformationManager()Lcom/mopub/common/privacy/PersonalInfoManager;");
        return personalInformationManager;
    }

    public static boolean safedk_MoPub_isSdkInitialized_53a124b69250aa707846f57f09f7f361() {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->isSdkInitialized()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->isSdkInitialized()Z");
        boolean zIsSdkInitialized = MoPub.isSdkInitialized();
        startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->isSdkInitialized()Z");
        return zIsSdkInitialized;
    }

    static void safedk_cf_clinit_02024028c00ddd6a74e8a22d460e2c31() {
        b = LoggerFactory.getLogger(cf.class);
        a = new HashSet();
        s = new Object();
    }

    public cf(Context context, fj iQzoneContext, x controlObject, ExecutorService bulkThreads, BaseIQZoneNativeViewBinder iqZoneNativeViewBinder) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
        this.i = bulkThreads;
        this.j = iqZoneNativeViewBinder;
    }

    public static synchronized void a(Activity activity) {
        b.debug("MOPUBREFRESHABLE.setActivity() activity = " + activity);
        synchronized (s) {
            if (activity == null) {
                if (p != null) {
                    safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(p);
                }
            }
            c = activity;
            synchronized (a) {
                Set<WeakReference<ck>> toRemove = new HashSet<>();
                for (WeakReference<ck> weakSession : a) {
                    ck sessionizer = weakSession.get();
                    if (sessionizer == null) {
                        toRemove.add(weakSession);
                    } else if (activity != null && sessionizer != null) {
                        sessionizer.b(activity);
                    } else {
                        b.debug("MoPub activity null");
                        if (sessionizer != null) {
                            sessionizer.e();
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
            d();
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            if ("true".equalsIgnoreCase(parsedParams.get("MOPUB_DEBUG_MODE"))) {
            }
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null && Boolean.parseBoolean(nativeModeString)) {
                this.m = true;
            }
            if (c == null) {
                b.debug("MOPUB activity = null");
                return new ac() { // from class: iqzone.cf.1
                };
            }
            if (this.m && this.j == null) {
                b.debug("MOPUB NATIVE iqZoneNativeViewBinder = null");
                return new ac() { // from class: iqzone.cf.12
                };
            }
            b.debug("MOPUB SDK COUNTER = 11");
            b.debug("MOPUB SDK 1");
            this.n = parsedParams.get("MOPUB_AD_UNIT_ID");
            this.o = parsedParams.get("MOPUB_CUSTOMER_ID");
            this.k = this.g.g();
            b.debug("MOPUB_AD_UNIT_ID = " + this.n);
            b.debug("MOPUB SDK 2");
            b.debug("MOPUB SDK 4");
            if (!safedk_MoPub_isSdkInitialized_53a124b69250aa707846f57f09f7f361() && !r) {
                r = true;
                b.debug("MOPUB SDK 5");
                Looper.getMainLooper();
                Looper.prepare();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.cf.15
                    public static void safedk_MoPub_initializeSdk_4623687f29d67ce003373aa2b4c114ca(Context p0, SdkConfiguration p1, SdkInitializationListener p2) {
                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->initializeSdk(Landroid/content/Context;Lcom/mopub/common/SdkConfiguration;Lcom/mopub/common/SdkInitializationListener;)V");
                        if (DexBridge.isSDKEnabled("com.mopub")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->initializeSdk(Landroid/content/Context;Lcom/mopub/common/SdkConfiguration;Lcom/mopub/common/SdkInitializationListener;)V");
                            MoPub.initializeSdk(p0, p1, p2);
                            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->initializeSdk(Landroid/content/Context;Lcom/mopub/common/SdkConfiguration;Lcom/mopub/common/SdkInitializationListener;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SdkConfiguration sdkConfiguration = new SdkConfiguration.Builder(cf.this.n).build();
                        new SdkInitializationListener() { // from class: iqzone.cf.15.1
                            public void onInitializationFinished() {
                                boolean unused = cf.r = false;
                            }
                        };
                        safedk_MoPub_initializeSdk_4623687f29d67ce003373aa2b4c114ca(cf.c, sdkConfiguration, cf.this.q);
                    }
                });
                b.debug("MOPUB SDK 6");
                return new ac() { // from class: iqzone.cf.16
                };
            }
            b.debug("MOPUB SDK 7");
            this.n = parsedParams.get("MOPUB_AD_UNIT_ID");
            this.o = parsedParams.get("MOPUB_CUSTOMER_ID");
            this.k = this.g.g();
            b.debug("MOPUB_AD_UNIT_ID = " + this.n);
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "16";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.cf.17
                };
            }
            if (this.m) {
                return a(parsedParams);
            }
            if (adSpec == v.f) {
                return a(FetchService.ACTION_LOGGING, 50, parsedParams);
            }
            b.debug("MoPub refresh sessionizer == null");
            b.debug("activity = " + c);
            final ck sessionizer = new ck(this.g, this.f, this.n, this.o, parsedParams, adSpec, this.i);
            synchronized (a) {
                a.add(new WeakReference<>(sessionizer));
            }
            if (c != null) {
                b.debug("MoPub refresh  activity != null");
                sessionizer.b(c);
            }
            sessionizer.d();
            sessionizer.c();
            nf watch = new nf();
            watch.a();
            do {
                b.debug("MoPub  refresh while (true)");
                if (sessionizer != null) {
                    b.debug("MoPub  refresh sessionizer != null");
                    if (sessionizer.a()) {
                        b.debug("MoPub  refresh sessionizer.failedLoad()");
                        return new ac() { // from class: iqzone.cf.18
                        };
                    }
                    b.debug("MoPub  refresh before sessionizer.isAdAvailable()");
                    if (sessionizer.f()) {
                        b.debug("MoPub  refresh after sessionizer.isAdAvailable()");
                        if (sessionizer.a()) {
                            b.debug("MoPub refresh  sessionizer.failedLoad()");
                            return new ac() { // from class: iqzone.cf.19
                            };
                        }
                        FrameLayout frameLayout = new FrameLayout(this.f);
                        b.debug("MoPub  refresh new FrameLayout(context)");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cf.20
                            @Override // iqzone.kw
                            public Void a(fi adLaunchType) {
                                cf.b.debug("starting " + adLaunchType);
                                return null;
                            }
                        };
                        b.debug("MoPub  refresh after onStart");
                        return new cg(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.cf.21
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, new kw<Void, Activity>() { // from class: iqzone.cf.2
                            @Override // iqzone.kw
                            public Void a(Activity activity) {
                                cf.b.debug("MoPub  refresh callback b4 adavail");
                                if (sessionizer != null && sessionizer.f()) {
                                    cf.b.debug("MoPub  refresh sessionizer.isAdAvailable()");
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
                } catch (InterruptedException e2) {
                    return new ac() { // from class: iqzone.cf.3
                    };
                }
            } while (watch.c() <= timeout);
            return new ac() { // from class: iqzone.cf.4
            };
        } catch (Throwable t) {
            b.error("failed to load MoPub ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
            return new ac() { // from class: iqzone.cf.5
            };
        }
    }

    private ad a(final Map<String, String> parsedParams) {
        long timeout;
        boolean interrupt;
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.cf.6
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
        mw<fs.a> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        if (c == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.cf.7
            };
        }
        this.g.a().a(new Runnable() { // from class: iqzone.cf.8
            public static MediaViewBinder safedk_MediaViewBinder$Builder_build_8fc3b89b057fb5bf631213c6d68b2eb5(MediaViewBinder.Builder p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->build()Lcom/mopub/nativeads/MediaViewBinder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->build()Lcom/mopub/nativeads/MediaViewBinder;");
                MediaViewBinder mediaViewBinderBuild = p0.build();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->build()Lcom/mopub/nativeads/MediaViewBinder;");
                return mediaViewBinderBuild;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_callToActionId_113cb99b12b55eca54592e99e362e817(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderCallToActionId = p0.callToActionId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderCallToActionId;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_iconImageId_1ea3f4dc8b0dab1390f0161eb1370813(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderIconImageId = p0.iconImageId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderIconImageId;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_init_14c9a7e7cffb48555298cf3d538cdb95(int p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;-><init>(I)V");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;-><init>(I)V");
                MediaViewBinder.Builder builder = new MediaViewBinder.Builder(p0);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;-><init>(I)V");
                return builder;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_mediaLayoutId_608236018de1b1beea42b3cae9ecd692(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->mediaLayoutId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->mediaLayoutId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderMediaLayoutId = p0.mediaLayoutId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->mediaLayoutId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderMediaLayoutId;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_privacyInformationIconImageId_0ef4a335301d608ef22564e8c240e748(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderPrivacyInformationIconImageId = p0.privacyInformationIconImageId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderPrivacyInformationIconImageId;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_textId_664e632ad67098c1348d58f1c17c5ed2(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderTextId = p0.textId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderTextId;
            }

            public static MediaViewBinder.Builder safedk_MediaViewBinder$Builder_titleId_f5e4a204eb858fddca02de28386ac3a9(MediaViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MediaViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                MediaViewBinder.Builder builderTitleId = p0.titleId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/MediaViewBinder$Builder;");
                return builderTitleId;
            }

            public static MoPubNative safedk_MoPubNative_init_caff5800ba23c185b50569b25b8c8028(Context p0, String p1, MoPubNative.MoPubNativeNetworkListener p2) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MoPubNative;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/mopub/nativeads/MoPubNative$MoPubNativeNetworkListener;)V");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubNative;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/mopub/nativeads/MoPubNative$MoPubNativeNetworkListener;)V");
                MoPubNative moPubNative = new MoPubNative(p0, p1, p2);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubNative;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/mopub/nativeads/MoPubNative$MoPubNativeNetworkListener;)V");
                return moPubNative;
            }

            public static void safedk_MoPubNative_makeRequest_ba29065dfe8742c1dd8fcdad4c8d43d7(MoPubNative p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MoPubNative;->makeRequest()V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubNative;->makeRequest()V");
                    p0.makeRequest();
                    startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubNative;->makeRequest()V");
                }
            }

            public static void safedk_MoPubNative_registerAdRenderer_f98a39036be1ee998716b6261939bdba(MoPubNative p0, MoPubAdRenderer p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MoPubNative;->registerAdRenderer(Lcom/mopub/nativeads/MoPubAdRenderer;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubNative;->registerAdRenderer(Lcom/mopub/nativeads/MoPubAdRenderer;)V");
                    p0.registerAdRenderer(p1);
                    startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubNative;->registerAdRenderer(Lcom/mopub/nativeads/MoPubAdRenderer;)V");
                }
            }

            public static MoPubStaticNativeAdRenderer safedk_MoPubStaticNativeAdRenderer_init_a56b5a473b3d80b636b2362bdbfdf0c6(ViewBinder p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MoPubStaticNativeAdRenderer;-><init>(Lcom/mopub/nativeads/ViewBinder;)V");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubStaticNativeAdRenderer;-><init>(Lcom/mopub/nativeads/ViewBinder;)V");
                MoPubStaticNativeAdRenderer moPubStaticNativeAdRenderer = new MoPubStaticNativeAdRenderer(p0);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubStaticNativeAdRenderer;-><init>(Lcom/mopub/nativeads/ViewBinder;)V");
                return moPubStaticNativeAdRenderer;
            }

            public static MoPubVideoNativeAdRenderer safedk_MoPubVideoNativeAdRenderer_init_4417d0e8a6e6321337e738c77afa5202(MediaViewBinder p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/MoPubVideoNativeAdRenderer;-><init>(Lcom/mopub/nativeads/MediaViewBinder;)V");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubVideoNativeAdRenderer;-><init>(Lcom/mopub/nativeads/MediaViewBinder;)V");
                MoPubVideoNativeAdRenderer moPubVideoNativeAdRenderer = new MoPubVideoNativeAdRenderer(p0);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubVideoNativeAdRenderer;-><init>(Lcom/mopub/nativeads/MediaViewBinder;)V");
                return moPubVideoNativeAdRenderer;
            }

            public static ViewBinder safedk_ViewBinder$Builder_build_b4a86dfcfb51da66e9c0df8cf20434bf(ViewBinder.Builder p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->build()Lcom/mopub/nativeads/ViewBinder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->build()Lcom/mopub/nativeads/ViewBinder;");
                ViewBinder viewBinderBuild = p0.build();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->build()Lcom/mopub/nativeads/ViewBinder;");
                return viewBinderBuild;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_callToActionId_805731451db52d946dbc64a8df9b0cf2(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderCallToActionId = p0.callToActionId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->callToActionId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderCallToActionId;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_iconImageId_5c30099942573c4d1e9aadf2464f762f(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderIconImageId = p0.iconImageId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->iconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderIconImageId;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_init_881b24d7426549beea582a2c79506acf(int p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;-><init>(I)V");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;-><init>(I)V");
                ViewBinder.Builder builder = new ViewBinder.Builder(p0);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;-><init>(I)V");
                return builder;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_mainImageId_ab4b3687f46963b443f6373d7515f19e(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->mainImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->mainImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderMainImageId = p0.mainImageId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->mainImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderMainImageId;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_privacyInformationIconImageId_3a32c7395a34029398a31819a1cb7bdb(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderPrivacyInformationIconImageId = p0.privacyInformationIconImageId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->privacyInformationIconImageId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderPrivacyInformationIconImageId;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_textId_e4623c40721cbf7b06b6cbdd1706ba0f(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderTextId = p0.textId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->textId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderTextId;
            }

            public static ViewBinder.Builder safedk_ViewBinder$Builder_titleId_51fe6285a53983ea934564852b02cf7b(ViewBinder.Builder p0, int p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                ViewBinder.Builder builderTitleId = p0.titleId(p1);
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/ViewBinder$Builder;->titleId(I)Lcom/mopub/nativeads/ViewBinder$Builder;");
                return builderTitleId;
            }

            @Override // java.lang.Runnable
            public void run() {
                cf.b.debug("doing request");
                final RelativeLayout parent = new RelativeLayout(cf.this.f);
                parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                MoPubNative moPubNative = safedk_MoPubNative_init_caff5800ba23c185b50569b25b8c8028(cf.this.f, cf.this.n, new MoPubNative.MoPubNativeNetworkListener() { // from class: iqzone.cf.8.1
                    @Override // com.mopub.nativeads.MoPubNative.MoPubNativeNetworkListener
                    public void onNativeLoad(NativeAd nativeAd) {
                        cf.b.debug("MoPub onNativeLoad");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cf.8.1.1
                            @Override // iqzone.kw
                            public Void a(fi value) {
                                cf.b.debug("onStart");
                                return null;
                            }
                        };
                        long loadedTime = System.currentTimeMillis();
                        ci loadedRefreshableAd = new ci(loadedTime, onStart, new ai(cf.this.g, parent), parsedParams, new go() { // from class: iqzone.cf.8.1.2
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, nativeAd);
                        pushProvider.a(loadedRefreshableAd);
                    }

                    @Override // com.mopub.nativeads.MoPubNative.MoPubNativeNetworkListener
                    public void onNativeFail(NativeErrorCode nativeErrorCode) {
                        cf.b.info("MoPub onNativeFail nativeErrorCode: " + nativeErrorCode);
                        pushProvider.a(new ac() { // from class: iqzone.cf.8.1.3
                        });
                    }
                });
                ViewBinder viewBinder = safedk_ViewBinder$Builder_build_b4a86dfcfb51da66e9c0df8cf20434bf(safedk_ViewBinder$Builder_privacyInformationIconImageId_3a32c7395a34029398a31819a1cb7bdb(safedk_ViewBinder$Builder_callToActionId_805731451db52d946dbc64a8df9b0cf2(safedk_ViewBinder$Builder_iconImageId_5c30099942573c4d1e9aadf2464f762f(safedk_ViewBinder$Builder_mainImageId_ab4b3687f46963b443f6373d7515f19e(safedk_ViewBinder$Builder_textId_e4623c40721cbf7b06b6cbdd1706ba0f(safedk_ViewBinder$Builder_titleId_51fe6285a53983ea934564852b02cf7b(safedk_ViewBinder$Builder_init_881b24d7426549beea582a2c79506acf(cf.this.j.getLayoutId().intValue()), cf.this.j.getTitleId().intValue()), cf.this.j.getTextId().intValue()), cf.this.j.getMainImageId().intValue()), cf.this.j.getIconImageId().intValue()), cf.this.j.getCallToActionId().intValue()), cf.this.j.getPrivacyInformationIconImageId().intValue()));
                MediaViewBinder mediaViewBinder = safedk_MediaViewBinder$Builder_build_8fc3b89b057fb5bf631213c6d68b2eb5(safedk_MediaViewBinder$Builder_privacyInformationIconImageId_0ef4a335301d608ef22564e8c240e748(safedk_MediaViewBinder$Builder_callToActionId_113cb99b12b55eca54592e99e362e817(safedk_MediaViewBinder$Builder_iconImageId_1ea3f4dc8b0dab1390f0161eb1370813(safedk_MediaViewBinder$Builder_mediaLayoutId_608236018de1b1beea42b3cae9ecd692(safedk_MediaViewBinder$Builder_textId_664e632ad67098c1348d58f1c17c5ed2(safedk_MediaViewBinder$Builder_titleId_f5e4a204eb858fddca02de28386ac3a9(safedk_MediaViewBinder$Builder_init_14c9a7e7cffb48555298cf3d538cdb95(cf.this.j.getLayoutId().intValue()), cf.this.j.getTitleId().intValue()), cf.this.j.getTextId().intValue()), cf.this.j.getMainImageId().intValue()), cf.this.j.getIconImageId().intValue()), cf.this.j.getCallToActionId().intValue()), cf.this.j.getPrivacyInformationIconImageId().intValue()));
                safedk_MoPubNative_registerAdRenderer_f98a39036be1ee998716b6261939bdba(moPubNative, safedk_MoPubVideoNativeAdRenderer_init_4417d0e8a6e6321337e738c77afa5202(mediaViewBinder));
                safedk_MoPubNative_registerAdRenderer_f98a39036be1ee998716b6261939bdba(moPubNative, safedk_MoPubStaticNativeAdRenderer_init_a56b5a473b3d80b636b2362bdbfdf0c6(viewBinder));
                safedk_MoPubNative_makeRequest_ba29065dfe8742c1dd8fcdad4c8d43d7(moPubNative);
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
                    } catch (InterruptedException e2) {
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
            fs.a adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.cf.9
            };
        }
    }

    private ad a(int width, int height, final Map<String, String> parsedParams) {
        long timeout;
        boolean interrupt;
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.cf.10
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
        mw<fs.a> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        if (c == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.cf.11
            };
        }
        this.g.a().a(new Runnable() { // from class: iqzone.cf.13
            public static void safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(MoPubView p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->destroy()V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->destroy()V");
                    p0.destroy();
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->destroy()V");
                }
            }

            public static void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubView p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                    p0.loadAd();
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                }
            }

            public static void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(MoPubView p0, String p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
                    p0.setAdUnitId(p1);
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
                }
            }

            public static void safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(MoPubView p0, MoPubView.BannerAdListener p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                    p0.setBannerAdListener(p1);
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                cf.b.debug("doing request");
                cf.b.debug("moPubView =" + cf.p);
                if (cf.p != null) {
                    safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(cf.p);
                }
                MoPubView unused = cf.p = new MoPubView(cf.c);
                cf.b.debug("doing request 2");
                safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(cf.p, new MoPubView.BannerAdListener() { // from class: iqzone.cf.13.1
                    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
                    public void onBannerLoaded(MoPubView moPubView) {
                        cf.b.debug("MOPUB SDK onBannerLoaded");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cf.13.1.1
                            @Override // iqzone.kw
                            public Void a(fi value) {
                                cf.b.debug("onStart");
                                return null;
                            }
                        };
                        long loadedTime = System.currentTimeMillis();
                        ch loadedRefreshableAd = new ch(loadedTime, onStart, new ai(cf.this.g, moPubView), parsedParams, new go() { // from class: iqzone.cf.13.1.2
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        });
                        pushProvider.a(loadedRefreshableAd);
                    }

                    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
                    public void onBannerFailed(MoPubView moPubView, MoPubErrorCode moPubErrorCode) {
                        cf.b.info("MoPub onBannerFailed moPubErrorCode: " + moPubErrorCode);
                        pushProvider.a(new ac() { // from class: iqzone.cf.13.1.3
                        });
                    }

                    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
                    public void onBannerClicked(MoPubView moPubView) {
                    }

                    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
                    public void onBannerExpanded(MoPubView moPubView) {
                    }

                    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
                    public void onBannerCollapsed(MoPubView moPubView) {
                    }
                });
                cf.b.debug("MOPUB SDK setAdUnitId");
                safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(cf.p, cf.this.n);
                cf.b.debug("MOPUB SDK loadAd");
                safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(cf.p);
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
                    } catch (InterruptedException e2) {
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
            fs.a adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.cf.14
            };
        }
    }

    private void d() {
        a(e, d);
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        e = consentAvailable;
        d = gdprApplies;
        if (gdprApplies && safedk_MoPub_isSdkInitialized_53a124b69250aa707846f57f09f7f361()) {
            PersonalInfoManager mPersonalInfoManager = safedk_MoPub_getPersonalInformationManager_8e1ec155c872d802c9f4a3644d6ec5a0();
            if (consentAvailable) {
                mPersonalInfoManager.grantConsent();
            } else {
                mPersonalInfoManager.revokeConsent();
            }
        }
    }
}
