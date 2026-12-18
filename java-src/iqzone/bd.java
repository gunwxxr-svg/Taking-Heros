package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.nativeAds.AppLovinNativeAd;
import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import com.applovin.nativeAds.AppLovinNativeAdService;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.p002iqzone.android.context.module.applovin.AppLovinRefreshedNativeAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppLovinSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class bd {
    private static final Logger a = null;
    private final Context b;
    private final Map<String, String> c;
    private final String d;
    private final v e;
    private final fj f;
    private final String g;
    private final boolean h;
    private boolean i;
    private boolean j;
    private AppLovinAd k;
    private AppLovinInterstitialAdDialog l;
    private boolean m;
    private be.a n = new be.a() { // from class: iqzone.bd.1
        @Override // iqzone.be.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.be.a
        public void a() {
        }

        @Override // iqzone.be.a
        public void b() {
        }
    };
    private AppLovinAdView o;
    private AppLovinNativeAd p;
    private AppLovinIncentivizedInterstitial q;
    private AppLovinAdVideoPlaybackListener r;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bd;-><clinit>()V");
            safedk_bd_clinit_8b85afa72290d323294c1059ef70773f();
            startTimeStats.stopMeasure("Liqzone/bd;-><clinit>()V");
        }
    }

    public static boolean safedk_AppLovinIncentivizedInterstitial_isAdReadyToDisplay_6143aaf29283d6354d89a1c806f0397a(AppLovinIncentivizedInterstitial p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
        boolean zIsAdReadyToDisplay = p0.isAdReadyToDisplay();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
        return zIsAdReadyToDisplay;
    }

    public static void safedk_AppLovinNativeAdService_loadNativeAds_878e6ea7c7a8ab63a17d74454a839fcc(AppLovinNativeAdService p0, int p1, AppLovinNativeAdLoadListener p2) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAdService;->loadNativeAds(ILcom/applovin/nativeAds/AppLovinNativeAdLoadListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAdService;->loadNativeAds(ILcom/applovin/nativeAds/AppLovinNativeAdLoadListener;)V");
            p0.loadNativeAds(p1, p2);
            startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAdService;->loadNativeAds(ILcom/applovin/nativeAds/AppLovinNativeAdLoadListener;)V");
        }
    }

    public static AppLovinSdk safedk_AppLovinSdk_getInstance_ff2a53ac534b42c9d9874201ed6ff2c0(Context p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->getInstance(Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdk;->getInstance(Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(p0);
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->getInstance(Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
        return appLovinSdk;
    }

    public static AppLovinNativeAdService safedk_AppLovinSdk_getNativeAdService_fdc59052ba554f61bd86889a01bf33f6(AppLovinSdk p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->getNativeAdService()Lcom/applovin/nativeAds/AppLovinNativeAdService;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdk;->getNativeAdService()Lcom/applovin/nativeAds/AppLovinNativeAdService;");
        AppLovinNativeAdService nativeAdService = p0.getNativeAdService();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->getNativeAdService()Lcom/applovin/nativeAds/AppLovinNativeAdService;");
        return nativeAdService;
    }

    static void safedk_bd_clinit_8b85afa72290d323294c1059ef70773f() {
        a = LoggerFactory.getLogger(bd.class);
    }

    public bd(fj iQzoneContext, v adSpec, Context context, String appLovinSDKKey, String zoneID, Map<String, String> properties, boolean dontCheckLoaded) {
        this.h = dontCheckLoaded;
        this.f = iQzoneContext;
        this.e = adSpec;
        this.c = properties;
        this.b = context;
        this.d = zoneID;
        this.g = appLovinSDKKey;
    }

    public void a(Activity activity) {
        if (!this.m) {
            this.m = true;
            Handler handler = new ku(Looper.getMainLooper());
            String nativeModeString = this.c.get("NATIVE_MODE");
            if (nativeModeString != null && Boolean.parseBoolean(nativeModeString)) {
                handler.post(new Runnable() { // from class: iqzone.bd.3
                    @Override // java.lang.Runnable
                    public void run() {
                        bd.this.a(1);
                    }
                });
            } else {
                handler.post(new Runnable() { // from class: iqzone.bd.4
                    public static void safedk_AppLovinAdService_loadNextAdForZoneId_eaf3baece9c8c1dae77685e1dd9a2724(AppLovinAdService p0, String p1, AppLovinAdLoadListener p2) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdService;->loadNextAdForZoneId(Ljava/lang/String;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdService;->loadNextAdForZoneId(Ljava/lang/String;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                            p0.loadNextAdForZoneId(p1, p2);
                            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdService;->loadNextAdForZoneId(Ljava/lang/String;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        }
                    }

                    public static void safedk_AppLovinAdService_loadNextAd_42306d578739d1ce4ed83b34d61d4578(AppLovinAdService p0, AppLovinAdSize p1, AppLovinAdLoadListener p2) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                            p0.loadNextAd(p1, p2);
                            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        }
                    }

                    public static int safedk_AppLovinAdSize_getHeight_9c3425aec38a8ec3944d2c8ce8b59910(AppLovinAdSize p0) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdSize;->getHeight()I");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return 0;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->getHeight()I");
                        int height = p0.getHeight();
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->getHeight()I");
                        return height;
                    }

                    public static int safedk_AppLovinAdSize_getWidth_b71a862bdc34a7135586371b7ea5e94a(AppLovinAdSize p0) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdSize;->getWidth()I");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return 0;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->getWidth()I");
                        int width = p0.getWidth();
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->getWidth()I");
                        return width;
                    }

                    public static void safedk_AppLovinAdView_loadNextAd_adc602310b4f16577bba46f8404b507b(AppLovinAdView p0) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
                            p0.loadNextAd();
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
                        }
                    }

                    public static void safedk_AppLovinAdView_setAdClickListener_96f06b20390a67687d1c7a40e76bfebd(AppLovinAdView p0, AppLovinAdClickListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                            p0.setAdClickListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                        }
                    }

                    public static void safedk_AppLovinAdView_setAdDisplayListener_83009c552c9136f4226435c8b4ce886f(AppLovinAdView p0, AppLovinAdDisplayListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                            p0.setAdDisplayListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                        }
                    }

                    public static void safedk_AppLovinAdView_setAdLoadListener_f6909a668ecce46b2b66fbba5d983aa0(AppLovinAdView p0, AppLovinAdLoadListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                            p0.setAdLoadListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        }
                    }

                    public static void safedk_AppLovinAdView_setAdVideoPlaybackListener_70c55fe7d3e35f39681d5d3a167d55ff(AppLovinAdView p0, AppLovinAdVideoPlaybackListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                            p0.setAdVideoPlaybackListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        }
                    }

                    public static void safedk_AppLovinAdView_setLayoutParams_18ca188abcc3b26174352fbde86d58a2(AppLovinAdView p0, ViewGroup.LayoutParams p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
                            p0.setLayoutParams(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
                        }
                    }

                    public static AppLovinIncentivizedInterstitial safedk_AppLovinIncentivizedInterstitial_create_4611c1935da3976c159a4ce71413c0e8(String p0, AppLovinSdk p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialCreate = AppLovinIncentivizedInterstitial.create(p0, p1);
                        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        return appLovinIncentivizedInterstitialCreate;
                    }

                    public static AppLovinIncentivizedInterstitial safedk_AppLovinIncentivizedInterstitial_create_e40bc5df17676ad86c089673bf694a98(AppLovinSdk p0) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialCreate = AppLovinIncentivizedInterstitial.create(p0);
                        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->create(Lcom/applovin/sdk/AppLovinSdk;)Lcom/applovin/adview/AppLovinIncentivizedInterstitial;");
                        return appLovinIncentivizedInterstitialCreate;
                    }

                    public static void safedk_AppLovinIncentivizedInterstitial_preload_4f198ae6fd724f2f44a147ea9715170e(AppLovinIncentivizedInterstitial p0, AppLovinAdLoadListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->preload(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->preload(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                            p0.preload(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->preload(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
                        }
                    }

                    public static void safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(AppLovinInterstitialAdDialog p0, AppLovinAdClickListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                            p0.setAdClickListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                        }
                    }

                    public static void safedk_AppLovinInterstitialAdDialog_setAdDisplayListener_ea88c87ae09c158b16de9ce72af1beeb(AppLovinInterstitialAdDialog p0, AppLovinAdDisplayListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                            p0.setAdDisplayListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
                        }
                    }

                    public static void safedk_AppLovinInterstitialAdDialog_setAdVideoPlaybackListener_8b905c0f551bec2ca1c9e1080207757b(AppLovinInterstitialAdDialog p0, AppLovinAdVideoPlaybackListener p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                            p0.setAdVideoPlaybackListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        }
                    }

                    public static AppLovinInterstitialAdDialog safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(AppLovinSdk p0, Context p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
                        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(p0, p1);
                        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
                        return appLovinInterstitialAdDialogCreate;
                    }

                    public static AppLovinSdkSettings safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484() {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdkSettings;-><init>()V");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdkSettings;-><init>()V");
                        AppLovinSdkSettings appLovinSdkSettings = new AppLovinSdkSettings();
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdkSettings;-><init>()V");
                        return appLovinSdkSettings;
                    }

                    public static int safedk_AppLovinSdkUtils_dpToPx_be6fc5ba5072566538f10e18ac65a096(Context p0, int p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return 0;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I");
                        int iDpToPx = AppLovinSdkUtils.dpToPx(p0, p1);
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I");
                        return iDpToPx;
                    }

                    public static AppLovinAdService safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(AppLovinSdk p0) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
                        AppLovinAdService adService = p0.getAdService();
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
                        return adService;
                    }

                    public static AppLovinSdk safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(String p0, AppLovinSdkSettings p1, Context p2) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->getInstance(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdkSettings;Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinSdk;->getInstance(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdkSettings;Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
                        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(p0, p1, p2);
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->getInstance(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdkSettings;Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;");
                        return appLovinSdk;
                    }

                    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_BANNER_514538f6269c34a03a35d696a98a3a50() {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
                        AppLovinAdSize appLovinAdSize = AppLovinAdSize.BANNER;
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
                        return appLovinAdSize;
                    }

                    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_INTERSTITIAL_f658c7cd5580cc22324cf7123de24668() {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
                        AppLovinAdSize appLovinAdSize = AppLovinAdSize.INTERSTITIAL;
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
                        return appLovinAdSize;
                    }

                    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db() {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
                        AppLovinAdSize appLovinAdSize = AppLovinAdSize.MREC;
                        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
                        return appLovinAdSize;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        bd.a.debug("starting applovin request");
                        AppLovinAdLoadListener appLovinAdLoadListener = new AppLovinAdLoadListener() { // from class: iqzone.bd.4.1
                            @Override // com.applovin.sdk.AppLovinAdLoadListener
                            public void adReceived(AppLovinAd ad) {
                                bd.a.debug("applovin adReceived");
                                bd.this.k = ad;
                                bd.this.j = true;
                            }

                            @Override // com.applovin.sdk.AppLovinAdLoadListener
                            public void failedToReceiveAd(int errorCode) {
                                bd.a.debug("applovin adFailed errorCode: " + errorCode);
                                bd.this.i = true;
                            }
                        };
                        bd.this.r = new AppLovinAdVideoPlaybackListener() { // from class: iqzone.bd.4.2
                            @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
                            public void videoPlaybackBegan(AppLovinAd appLovinAd) {
                                be.a myVideoListener = bd.this.n;
                                if (myVideoListener != null) {
                                    myVideoListener.a();
                                }
                            }

                            @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
                            public void videoPlaybackEnded(AppLovinAd appLovinAd, double v, boolean fullyWatched) {
                                be.a myVideoListener = bd.this.n;
                                if (myVideoListener != null) {
                                    if (fullyWatched) {
                                        myVideoListener.a(false);
                                    } else {
                                        myVideoListener.a(true);
                                        myVideoListener.b();
                                    }
                                }
                            }
                        };
                        AppLovinAdClickListener appLovinAdClickListener = new AppLovinAdClickListener() { // from class: iqzone.bd.4.3
                            @Override // com.applovin.sdk.AppLovinAdClickListener
                            public void adClicked(AppLovinAd appLovinAd) {
                                bd.a.debug("applovin adClicked");
                            }
                        };
                        AppLovinAdDisplayListener appLovinAdDisplayListener = new AppLovinAdDisplayListener() { // from class: iqzone.bd.4.4
                            @Override // com.applovin.sdk.AppLovinAdDisplayListener
                            public void adDisplayed(AppLovinAd appLovinAd) {
                                bd.a.debug("applovin adDisplayed");
                            }

                            @Override // com.applovin.sdk.AppLovinAdDisplayListener
                            public void adHidden(AppLovinAd appLovinAd) {
                                bd.a.debug("applovin adHidden");
                            }
                        };
                        switch (AnonymousClass2.a[bd.this.e.ordinal()]) {
                            case 1:
                            case 2:
                                if (bd.this.d != null) {
                                    bd.this.q = safedk_AppLovinIncentivizedInterstitial_create_4611c1935da3976c159a4ce71413c0e8(bd.this.d, safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b));
                                } else {
                                    bd.this.q = safedk_AppLovinIncentivizedInterstitial_create_e40bc5df17676ad86c089673bf694a98(safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b));
                                }
                                safedk_AppLovinIncentivizedInterstitial_preload_4f198ae6fd724f2f44a147ea9715170e(bd.this.q, appLovinAdLoadListener);
                                break;
                            case 3:
                                bd.this.l = safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b), bd.this.b);
                                safedk_AppLovinInterstitialAdDialog_setAdDisplayListener_ea88c87ae09c158b16de9ce72af1beeb(bd.this.l, appLovinAdDisplayListener);
                                safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(bd.this.l, appLovinAdClickListener);
                                safedk_AppLovinInterstitialAdDialog_setAdVideoPlaybackListener_8b905c0f551bec2ca1c9e1080207757b(bd.this.l, bd.this.r);
                                if (bd.this.d != null) {
                                    safedk_AppLovinAdService_loadNextAdForZoneId_eaf3baece9c8c1dae77685e1dd9a2724(safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b)), bd.this.d, appLovinAdLoadListener);
                                } else {
                                    safedk_AppLovinAdService_loadNextAd_42306d578739d1ce4ed83b34d61d4578(safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b)), safedk_getSField_AppLovinAdSize_INTERSTITIAL_f658c7cd5580cc22324cf7123de24668(), appLovinAdLoadListener);
                                }
                                break;
                            case 4:
                                AppLovinSdk sdk = safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b);
                                bd.this.o = new AppLovinAdView(sdk, safedk_getSField_AppLovinAdSize_BANNER_514538f6269c34a03a35d696a98a3a50(), bd.this.b);
                                safedk_AppLovinAdView_setLayoutParams_18ca188abcc3b26174352fbde86d58a2(bd.this.o, new FrameLayout.LayoutParams(-1, safedk_AppLovinSdkUtils_dpToPx_be6fc5ba5072566538f10e18ac65a096(bd.this.b, safedk_AppLovinAdSize_getHeight_9c3425aec38a8ec3944d2c8ce8b59910(safedk_getSField_AppLovinAdSize_BANNER_514538f6269c34a03a35d696a98a3a50()))));
                                safedk_AppLovinAdView_setAdLoadListener_f6909a668ecce46b2b66fbba5d983aa0(bd.this.o, appLovinAdLoadListener);
                                safedk_AppLovinAdView_setAdDisplayListener_83009c552c9136f4226435c8b4ce886f(bd.this.o, appLovinAdDisplayListener);
                                safedk_AppLovinAdView_setAdClickListener_96f06b20390a67687d1c7a40e76bfebd(bd.this.o, appLovinAdClickListener);
                                safedk_AppLovinAdView_setAdVideoPlaybackListener_70c55fe7d3e35f39681d5d3a167d55ff(bd.this.o, bd.this.r);
                                if (bd.this.d == null) {
                                    safedk_AppLovinAdView_loadNextAd_adc602310b4f16577bba46f8404b507b(bd.this.o);
                                } else {
                                    safedk_AppLovinAdService_loadNextAdForZoneId_eaf3baece9c8c1dae77685e1dd9a2724(safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(sdk), bd.this.d, appLovinAdLoadListener);
                                }
                                break;
                            case 5:
                                AppLovinSdk sdk2 = safedk_AppLovinSdk_getInstance_08af2507946cd3232beb8475f4bb46a6(bd.this.g, safedk_AppLovinSdkSettings_init_42c213575159dfcf01659fec44efc484(), bd.this.b);
                                bd.this.o = new AppLovinAdView(sdk2, safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db(), bd.this.b);
                                safedk_AppLovinAdView_setLayoutParams_18ca188abcc3b26174352fbde86d58a2(bd.this.o, new FrameLayout.LayoutParams(safedk_AppLovinSdkUtils_dpToPx_be6fc5ba5072566538f10e18ac65a096(bd.this.b, safedk_AppLovinAdSize_getWidth_b71a862bdc34a7135586371b7ea5e94a(safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db())), safedk_AppLovinSdkUtils_dpToPx_be6fc5ba5072566538f10e18ac65a096(bd.this.b, safedk_AppLovinAdSize_getHeight_9c3425aec38a8ec3944d2c8ce8b59910(safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db()))));
                                safedk_AppLovinAdView_setAdLoadListener_f6909a668ecce46b2b66fbba5d983aa0(bd.this.o, appLovinAdLoadListener);
                                safedk_AppLovinAdView_setAdDisplayListener_83009c552c9136f4226435c8b4ce886f(bd.this.o, appLovinAdDisplayListener);
                                safedk_AppLovinAdView_setAdClickListener_96f06b20390a67687d1c7a40e76bfebd(bd.this.o, appLovinAdClickListener);
                                safedk_AppLovinAdView_setAdVideoPlaybackListener_70c55fe7d3e35f39681d5d3a167d55ff(bd.this.o, bd.this.r);
                                if (bd.this.d == null) {
                                    safedk_AppLovinAdView_loadNextAd_adc602310b4f16577bba46f8404b507b(bd.this.o);
                                } else {
                                    safedk_AppLovinAdService_loadNextAdForZoneId_eaf3baece9c8c1dae77685e1dd9a2724(safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(sdk2), bd.this.d, appLovinAdLoadListener);
                                }
                                break;
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: iqzone.bd$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppLovinSession.java */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bd$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/bd$2;-><clinit>()V");
                safedk_bd$2_clinit_d92241db36dd503571d06215832f9830();
                startTimeStats.stopMeasure("Liqzone/bd$2;-><clinit>()V");
            }
        }

        static void safedk_bd$2_clinit_d92241db36dd503571d06215832f9830() {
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

    bc a() {
        a.debug("applovin show banner");
        final RelativeLayout parent = new RelativeLayout(this.b);
        parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bd.5
            @Override // iqzone.kw
            public Void a(fi value) {
                bd.a.debug("native onStart applovin");
                new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.bd.5.1
                    public static void safedk_AppLovinAdView_renderAd_e12a2b7d1e94bdd3b26128f737ff4bb9(AppLovinAdView p0, AppLovinAd p1) {
                        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
                            p0.renderAd(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        bd.a.debug("applovin adding view " + bd.this.o);
                        RelativeLayout relativeLayout = parent;
                        AppLovinAdView appLovinAdView = bd.this.o;
                        if (appLovinAdView != null) {
                            relativeLayout.addView(appLovinAdView);
                        }
                        safedk_AppLovinAdView_renderAd_e12a2b7d1e94bdd3b26128f737ff4bb9(bd.this.o, bd.this.k);
                    }
                });
                return null;
            }
        };
        long loadedTime = System.currentTimeMillis();
        bc loadedRefreshableAd = new bc(loadedTime, onStart, new ai(this.f, parent), this.c, new go() { // from class: iqzone.bd.6
            @Override // iqzone.go
            public void a() {
            }

            @Override // iqzone.go
            public void b() {
                bd.a.debug("IQzone AppLovin", "onDismissed called");
                if (parent != null) {
                    final RelativeLayout parentFinal = parent;
                    new ku(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.bd.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            parentFinal.removeAllViews();
                        }
                    });
                }
            }
        });
        return loadedRefreshableAd;
    }

    public boolean b() {
        if (this.q == null || this.h) {
            return this.j;
        }
        return this.j && safedk_AppLovinIncentivizedInterstitial_isAdReadyToDisplay_6143aaf29283d6354d89a1c806f0397a(this.q);
    }

    public boolean c() {
        return this.i;
    }

    public void a(be.a videoListener) {
        this.n = videoListener;
    }

    public void b(final Activity activity) {
        a.debug("AppLovin", "AppLovin ShowAd() Called");
        if (this.j) {
            new ku(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.bd.7
                public static boolean safedk_AppLovinIncentivizedInterstitial_isAdReadyToDisplay_6143aaf29283d6354d89a1c806f0397a(AppLovinIncentivizedInterstitial p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
                    boolean zIsAdReadyToDisplay = p0.isAdReadyToDisplay();
                    startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->isAdReadyToDisplay()Z");
                    return zIsAdReadyToDisplay;
                }

                public static void safedk_AppLovinIncentivizedInterstitial_show_7fbade2805cc789b92a3dfcae2cb0454(AppLovinIncentivizedInterstitial p0, Context p1, AppLovinAdRewardListener p2, AppLovinAdVideoPlaybackListener p3, AppLovinAdDisplayListener p4, AppLovinAdClickListener p5) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->show(Landroid/content/Context;Lcom/applovin/sdk/AppLovinAdRewardListener;Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;Lcom/applovin/sdk/AppLovinAdDisplayListener;Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->show(Landroid/content/Context;Lcom/applovin/sdk/AppLovinAdRewardListener;Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;Lcom/applovin/sdk/AppLovinAdDisplayListener;Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                        p0.show(p1, p2, p3, p4, p5);
                        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinIncentivizedInterstitial;->show(Landroid/content/Context;Lcom/applovin/sdk/AppLovinAdRewardListener;Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;Lcom/applovin/sdk/AppLovinAdDisplayListener;Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                    }
                }

                public static void safedk_AppLovinInterstitialAdDialog_showAndRender_379c8d5dd548fa443d8c41eb60aea2d8(AppLovinInterstitialAdDialog p0, AppLovinAd p1) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
                        p0.showAndRender(p1);
                        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    bd.a.debug("AppLovin", "AppLovin.showAndRender() internal called with adLoaded");
                    bd.a.debug("AppLovin", "AppLovin.adSpec = " + bd.this.e);
                    bd.a.debug("AppLovin", "AppLovin.interstitialAd = " + bd.this.l);
                    bd.a.debug("AppLovin", "AppLovin.loadedAd = " + bd.this.k);
                    if (bd.this.e != v.g || bd.this.l == null || bd.this.k == null) {
                        bd.a.debug("AppLovin", "AppLovin.myIncent = " + bd.this.q);
                        if (bd.this.q != null && safedk_AppLovinIncentivizedInterstitial_isAdReadyToDisplay_6143aaf29283d6354d89a1c806f0397a(bd.this.q)) {
                            safedk_AppLovinIncentivizedInterstitial_show_7fbade2805cc789b92a3dfcae2cb0454(bd.this.q, activity.getApplicationContext(), null, bd.this.r, null, null);
                            return;
                        }
                        return;
                    }
                    safedk_AppLovinInterstitialAdDialog_showAndRender_379c8d5dd548fa443d8c41eb60aea2d8(bd.this.l, bd.this.k);
                }
            });
        }
    }

    void a(int numAdsToLoad) {
        a.debug("AppLovinSession loadNativeAd 1");
        AppLovinSdk sdk = safedk_AppLovinSdk_getInstance_ff2a53ac534b42c9d9874201ed6ff2c0(this.b);
        a.debug("AppLovinSession loadNativeAd 2");
        safedk_AppLovinNativeAdService_loadNativeAds_878e6ea7c7a8ab63a17d74454a839fcc(safedk_AppLovinSdk_getNativeAdService_fdc59052ba554f61bd86889a01bf33f6(sdk), numAdsToLoad, new AppLovinNativeAdLoadListener() { // from class: iqzone.bd.8
            public static String safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(AppLovinNativeAd p0) {
                com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                String videoUrl = p0.getVideoUrl();
                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                return videoUrl;
            }

            @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
            public void onNativeAdsLoaded(List<AppLovinNativeAd> nativeAds) {
                bd.a.debug("AppLovinSession onNativeAdsLoaded");
                if (nativeAds.isEmpty()) {
                    bd.a.debug("AppLovinSession onNativeAdsLoaded isEmpty");
                    bd.this.i = true;
                    return;
                }
                bd.this.p = nativeAds.get(0);
                bd.this.j = true;
                bd.a.debug("AppLovinSession onNativeAdsLoaded ad exists");
                bd.a.debug("AppLovinSession appLovinNativeAd = " + bd.this.p);
                bd.a.debug("AppLovinSession appLovinNativeAd.getVideoUrl() = " + safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(bd.this.p));
            }

            @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
            public void onNativeAdsFailedToLoad(int errorCode) {
                bd.a.debug("AppLovinSession v");
                bd.this.i = true;
            }
        });
        a.debug("AppLovinSession loadNativeAd 3");
    }

    AppLovinRefreshedNativeAd d() {
        a.debug("AppLovinSession showNative 1");
        RelativeLayout parent = new RelativeLayout(this.b);
        parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        a.debug("AppLovinSession showNative 2");
        long loadedTime = System.currentTimeMillis();
        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bd.9
            @Override // iqzone.kw
            public Void a(fi value) {
                return null;
            }
        };
        a.debug("AppLovinSession showNative 3");
        AppLovinRefreshedNativeAd loadedRefreshableAd = new AppLovinRefreshedNativeAd(loadedTime, onStart, new ai(this.f, parent), this.c, new go() { // from class: iqzone.bd.10
            @Override // iqzone.go
            public void a() {
            }

            @Override // iqzone.go
            public void b() {
            }
        }, this.p);
        a.debug("AppLovinSession showNative 4");
        return loadedRefreshableAd;
    }
}
