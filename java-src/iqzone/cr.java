package iqzone;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdSettings;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.SOMA;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.interstitial.Interstitial;
import com.smaato.soma.interstitial.InterstitialAdListener;
import com.smaato.soma.mediation.MediationEventInterstitial;
import com.smaato.soma.video.RewardedVideo;
import com.smaato.soma.video.RewardedVideoListener;
import java.lang.reflect.Method;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class cr {
    public static boolean a;
    private static final Logger b = null;
    private final Context c;
    private final String d;
    private final String e;
    private final boolean f;
    private final Map<String, String> g;
    private cs.a h = new cs.a() { // from class: iqzone.cr.1
        @Override // iqzone.cs.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.cs.a
        public void a() {
        }
    };
    private Interstitial i;
    private boolean j;
    private boolean k;
    private RewardedVideo l;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cr;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cr;-><clinit>()V");
            safedk_cr_clinit_0bca72b0d4703e8f3e44960f7b4da261();
            startTimeStats.stopMeasure("Liqzone/cr;-><clinit>()V");
        }
    }

    static void safedk_cr_clinit_0bca72b0d4703e8f3e44960f7b4da261() {
        b = LoggerFactory.getLogger(cr.class);
    }

    public cr(Context context, String adSpaceID, String publisherID, boolean video, Map<String, String> parsedParams) {
        this.g = parsedParams;
        this.f = video;
        this.c = context;
        this.d = adSpaceID;
        this.e = publisherID;
    }

    public void a(Activity activity) {
        Handler handler = new af(Looper.getMainLooper());
        if (activity != null && this.i == null) {
            handler.post(new AnonymousClass2(activity, handler));
        }
    }

    /* JADX INFO: renamed from: iqzone.cr$2, reason: invalid class name */
    /* JADX INFO: compiled from: SmaatoSession.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ Handler b;

        public static void safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(AdSettings p0, long p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                p0.setAdspaceId(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
            }
        }

        public static void safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(AdSettings p0, long p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                p0.setPublisherId(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
            }
        }

        public static void safedk_Interstitial_asyncLoadNewBanner_0b92ff1055151b8d6e8254f9547a2953(Interstitial p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
                p0.asyncLoadNewBanner();
                startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
            }
        }

        public static AdSettings safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(Interstitial p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            AdSettings adSettings = p0.getAdSettings();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            return adSettings;
        }

        public static Interstitial safedk_Interstitial_init_ef701268ab5286510f9db309ab2a1176(Context p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
            Interstitial interstitial = new Interstitial(p0);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
            return interstitial;
        }

        public static void safedk_Interstitial_setInterstitialAdListener_dd8d0c572b601081ac3904045bd6d681(Interstitial p0, InterstitialAdListener p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
                p0.setInterstitialAdListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
            }
        }

        public static void safedk_Interstitial_setMediationEventInterstitialListener_1186e1d8f318f294a180eb4133df8171(Interstitial p0, MediationEventInterstitial.MediationEventInterstitialListener p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->setMediationEventInterstitialListener(Lcom/smaato/soma/mediation/MediationEventInterstitial$MediationEventInterstitialListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->setMediationEventInterstitialListener(Lcom/smaato/soma/mediation/MediationEventInterstitial$MediationEventInterstitialListener;)V");
                p0.setMediationEventInterstitialListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->setMediationEventInterstitialListener(Lcom/smaato/soma/mediation/MediationEventInterstitial$MediationEventInterstitialListener;)V");
            }
        }

        public static void safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(RewardedVideo p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
                p0.asyncLoadNewBanner();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
            }
        }

        public static AdSettings safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(RewardedVideo p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            AdSettings adSettings = p0.getAdSettings();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
            return adSettings;
        }

        public static RewardedVideo safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(Context p0) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
            RewardedVideo rewardedVideo = new RewardedVideo(p0);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
            return rewardedVideo;
        }

        public static void safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(RewardedVideo p0, RewardedVideoListener p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
                p0.setRewardedVideoListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
            }
        }

        public static UserSettings safedk_UserSettings_init_2d075192e87d9254b5df69cba4de35f6() {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
            UserSettings userSettings = new UserSettings();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
            return userSettings;
        }

        public static void safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(UserSettings p0, UserSettings.Gender p1) {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                p0.setUserGender(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
            }
        }

        public static UserSettings.Gender safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75() {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            UserSettings.Gender gender = UserSettings.Gender.FEMALE;
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            return gender;
        }

        public static UserSettings.Gender safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482() {
            com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            UserSettings.Gender gender = UserSettings.Gender.MALE;
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
            return gender;
        }

        AnonymousClass2(Activity activity, Handler handler) {
            this.a = activity;
            this.b = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!cr.a) {
                UserSettings settings = safedk_UserSettings_init_2d075192e87d9254b5df69cba4de35f6();
                if (cr.this.g.containsKey("USER_DATA_GENDER")) {
                    if (!((String) cr.this.g.get("USER_DATA_GENDER")).equalsIgnoreCase("m")) {
                        if (((String) cr.this.g.get("USER_DATA_GENDER")).equalsIgnoreCase("f")) {
                            safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(settings, safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75());
                        }
                    } else {
                        safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(settings, safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                    }
                }
                try {
                    Method method = SOMA.class.getMethod(com.my.target.m.at, Application.class, UserSettings.class);
                    method.invoke(null, this.a.getApplication(), settings);
                } catch (Exception e) {
                    cr.b.error("ERROR init 1", (Throwable) e);
                    try {
                        Method method2 = SOMA.class.getMethod(com.my.target.m.at, Application.class);
                        method2.invoke(null, this.a.getApplication());
                        cr.b.debug("init through reflection worked");
                    } catch (Exception e2) {
                        cr.b.error("ERROR", (Throwable) e);
                    }
                }
                cr.a = true;
            }
            if (cr.this.f) {
                cr.this.l = safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(this.a);
                safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(cr.this.l), Integer.parseInt(cr.this.e));
                safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(cr.this.l), Integer.parseInt(cr.this.d));
                safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(cr.this.l, new RewardedVideoListener() { // from class: iqzone.cr.2.1
                    @Override // com.smaato.soma.video.RewardedVideoListener
                    public void onRewardedVideoStarted() {
                        cs.a myVideoListener = cr.this.h;
                        if (myVideoListener != null) {
                            myVideoListener.a();
                        }
                    }

                    @Override // com.smaato.soma.video.RewardedVideoListener
                    public void onFirstQuartileCompleted() {
                    }

                    @Override // com.smaato.soma.video.RewardedVideoListener
                    public void onSecondQuartileCompleted() {
                    }

                    @Override // com.smaato.soma.video.RewardedVideoListener
                    public void onThirdQuartileCompleted() {
                    }

                    @Override // com.smaato.soma.video.RewardedVideoListener
                    public void onRewardedVideoCompleted() {
                        cs.a myVideoListener = cr.this.h;
                        if (myVideoListener != null) {
                            myVideoListener.a(false);
                        }
                    }

                    @Override // com.smaato.soma.interstitial.InterstitialAdListener
                    public void onReadyToShow() {
                        cr.this.k = true;
                    }

                    @Override // com.smaato.soma.interstitial.InterstitialAdListener
                    public void onWillShow() {
                    }

                    @Override // com.smaato.soma.interstitial.InterstitialAdListener
                    public void onWillOpenLandingPage() {
                        cs.a myVideoListener = cr.this.h;
                        if (myVideoListener != null) {
                            myVideoListener.a(false);
                        }
                    }

                    @Override // com.smaato.soma.interstitial.InterstitialAdListener
                    public void onWillClose() {
                        AnonymousClass2.this.b.postDelayed(new Runnable() { // from class: iqzone.cr.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                cs.a myVideoListener = cr.this.h;
                                if (myVideoListener != null) {
                                    myVideoListener.a(true);
                                }
                            }
                        }, 500L);
                    }

                    @Override // com.smaato.soma.interstitial.InterstitialAdListener
                    public void onFailedToLoadAd() {
                        cr.this.j = true;
                    }
                });
                safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(cr.this.l);
                return;
            }
            cr.b.debug("smaato configure " + cr.this.d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + cr.this.e);
            cr.this.i = safedk_Interstitial_init_ef701268ab5286510f9db309ab2a1176(this.a);
            safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(cr.this.i), Integer.parseInt(cr.this.e));
            safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(cr.this.i), Integer.parseInt(cr.this.d));
            safedk_Interstitial_setInterstitialAdListener_dd8d0c572b601081ac3904045bd6d681(cr.this.i, new InterstitialAdListener() { // from class: iqzone.cr.2.2
                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onReadyToShow() {
                    cr.b.debug("smaato loaded");
                    cr.this.k = true;
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillShow() {
                    cr.b.debug("smaato will show");
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillOpenLandingPage() {
                    cr.b.debug("smaato will open landing");
                    cs.a myVideoListener = cr.this.h;
                    if (myVideoListener != null) {
                        myVideoListener.a(false);
                    }
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillClose() {
                    cr.b.debug("smaato will close");
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onFailedToLoadAd() {
                    cr.b.debug("smaato failed");
                    cr.this.j = true;
                }
            });
            safedk_Interstitial_setMediationEventInterstitialListener_1186e1d8f318f294a180eb4133df8171(cr.this.i, new MediationEventInterstitial.MediationEventInterstitialListener() { // from class: iqzone.cr.2.3
                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onInterstitialLoaded() {
                    cr.b.debug("media loaded 1");
                    cr.this.k = true;
                }

                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onInterstitialFailed(ErrorCode errorCode) {
                    cr.b.debug("smaato media failed" + errorCode);
                    cr.this.j = true;
                }

                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onInterstitialShown() {
                    cr.b.debug("smaato interstitial shown");
                    cs.a myVideoListener = cr.this.h;
                    if (myVideoListener != null) {
                        myVideoListener.a();
                    }
                }

                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onInterstitialClicked() {
                    cr.b.debug("smaato interstitial clicked");
                    cs.a myVideoListener = cr.this.h;
                    if (myVideoListener != null) {
                        myVideoListener.a(false);
                    }
                }

                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onLeaveApplication() {
                    cr.b.debug("smaato leave application");
                }

                @Override // com.smaato.soma.mediation.MediationEventInterstitial.MediationEventInterstitialListener
                public void onInterstitialDismissed() {
                    cr.b.debug("smaato interstitial dismissed");
                    cs.a myVideoListener = cr.this.h;
                    if (myVideoListener != null) {
                        myVideoListener.a(true);
                    }
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onReadyToShow() {
                    cr.b.debug("ready to show media");
                    cr.this.k = true;
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillShow() {
                    cr.b.debug("smaato will show 2");
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillOpenLandingPage() {
                    cr.b.debug("smaato open landing 2");
                    cs.a myVideoListener = cr.this.h;
                    if (myVideoListener != null) {
                        myVideoListener.a(false);
                    }
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onWillClose() {
                    cr.b.debug("smaato will close 2");
                }

                @Override // com.smaato.soma.interstitial.InterstitialAdListener
                public void onFailedToLoadAd() {
                    cr.b.debug("smaato failed 2");
                    cr.this.j = true;
                }
            });
            safedk_Interstitial_asyncLoadNewBanner_0b92ff1055151b8d6e8254f9547a2953(cr.this.i);
        }
    }

    public void a() {
        e();
    }

    private void e() {
    }

    public boolean b() {
        return this.k;
    }

    public void a(cs.a videoListener) {
        this.h = videoListener;
    }

    public void b(Activity activity) {
        if (this.i != null) {
            b.debug("Showing ad 3");
            final af handler = new af(Looper.getMainLooper());
            final nf watch = new nf();
            watch.a();
            Runnable checkRunnable = new Runnable() { // from class: iqzone.cr.3
                public static boolean safedk_Interstitial_isInterstitialReady_74cd0c40c89a47d40299d2d091420519(Interstitial p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
                    boolean zIsInterstitialReady = p0.isInterstitialReady();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
                    return zIsInterstitialReady;
                }

                public static void safedk_Interstitial_show_7e4cfd654fc9292be32615dbf4f6cb07(Interstitial p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->show()V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->show()V");
                        p0.show();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->show()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (safedk_Interstitial_isInterstitialReady_74cd0c40c89a47d40299d2d091420519(cr.this.i)) {
                        safedk_Interstitial_show_7e4cfd654fc9292be32615dbf4f6cb07(cr.this.i);
                    } else if (watch.c() < 1000) {
                        handler.postDelayed(this, 100L);
                    }
                }
            };
            handler.post(checkRunnable);
            return;
        }
        if (this.l != null) {
            af handler2 = new af(Looper.getMainLooper());
            new nf().a();
            Runnable checkRunnable2 = new Runnable() { // from class: iqzone.cr.4
                public static void safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(RewardedVideo p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->show()V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->show()V");
                        p0.show();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->show()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(cr.this.l);
                }
            };
            handler2.post(checkRunnable2);
        }
    }

    public boolean c() {
        return this.j;
    }
}
