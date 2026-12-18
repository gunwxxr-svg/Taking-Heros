package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.adcolony.sdk.AdColonyAppOptions;
import com.mopub.common.MediationSettings;
import com.mopub.common.MoPubReward;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubInterstitial;
import com.mopub.mobileads.MoPubRewardedVideoListener;
import com.mopub.mobileads.MoPubRewardedVideoManager;
import com.mopub.mobileads.MoPubRewardedVideos;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class cj {
    private static final Logger b = null;
    public String a;
    private final v c;
    private final Map<String, String> d;
    private final Context e;
    private final ExecutorService f;
    private boolean g;
    private boolean h;
    private boolean i;
    private ck.a j = new ck.a() { // from class: iqzone.cj.1
        @Override // iqzone.ck.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.ck.a
        public void a() {
        }

        @Override // iqzone.ck.a
        public void b() {
        }
    };
    private MoPubInterstitial k;
    private String l;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cj;-><clinit>()V");
            safedk_cj_clinit_de4fe630f63073a859d49044bc425baa();
            startTimeStats.stopMeasure("Liqzone/cj;-><clinit>()V");
        }
    }

    public static boolean safedk_MoPubRewardedVideos_hasRewardedVideo_8e08e5c41b6b9a99fc2e1efd6178f741(String p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideos;->hasRewardedVideo(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideos;->hasRewardedVideo(Ljava/lang/String;)Z");
        boolean zHasRewardedVideo = MoPubRewardedVideos.hasRewardedVideo(p0);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideos;->hasRewardedVideo(Ljava/lang/String;)Z");
        return zHasRewardedVideo;
    }

    static void safedk_cj_clinit_de4fe630f63073a859d49044bc425baa() {
        b = LoggerFactory.getLogger(cj.class);
    }

    public cj(fj iQzoneContext, v adSpec, Context context, String adUnitId, String moPubCustomerID, Map<String, String> properties, ExecutorService bulkThreads) {
        this.c = adSpec;
        this.d = properties;
        this.e = context;
        this.a = adUnitId;
        this.l = moPubCustomerID;
        this.f = bulkThreads;
    }

    public void a(final Activity activity) {
        if (!this.i && activity != null) {
            this.i = true;
            Handler handler = new ku(Looper.getMainLooper());
            handler.post(new Runnable() { // from class: iqzone.cj.2
                public static MoPubInterstitial safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(Activity p0, String p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
                    MoPubInterstitial moPubInterstitial = new MoPubInterstitial(p0, p1);
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
                    return moPubInterstitial;
                }

                public static void safedk_MoPubInterstitial_load_2d285f37c11a6505bdc36c5b4e45ef92(MoPubInterstitial p0) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                        p0.load();
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->load()V");
                    }
                }

                public static void safedk_MoPubInterstitial_setInterstitialAdListener_3fc04eca56567ef92d1126b8a1593674(MoPubInterstitial p0, MoPubInterstitial.InterstitialAdListener p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
                        p0.setInterstitialAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->setInterstitialAdListener(Lcom/mopub/mobileads/MoPubInterstitial$InterstitialAdListener;)V");
                    }
                }

                public static MoPubRewardedVideoManager.RequestParameters safedk_MoPubRewardedVideoManager$RequestParameters_init_87d6f751abf965c3d5c3b4307e738a93(String p0) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;)V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;)V");
                    MoPubRewardedVideoManager.RequestParameters requestParameters = new MoPubRewardedVideoManager.RequestParameters(p0);
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;)V");
                    return requestParameters;
                }

                public static void safedk_MoPubRewardedVideos_loadRewardedVideo_57a429fb815550b3b2e31aef9714f7b2(String p0, MoPubRewardedVideoManager.RequestParameters p1, MediationSettings[] p2) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideos;->loadRewardedVideo(Ljava/lang/String;Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;[Lcom/mopub/common/MediationSettings;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideos;->loadRewardedVideo(Ljava/lang/String;Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;[Lcom/mopub/common/MediationSettings;)V");
                        MoPubRewardedVideos.loadRewardedVideo(p0, p1, p2);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideos;->loadRewardedVideo(Ljava/lang/String;Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;[Lcom/mopub/common/MediationSettings;)V");
                    }
                }

                public static void safedk_MoPubRewardedVideos_setRewardedVideoListener_ef4c9f0e5c4025af203022f011b58e5a(MoPubRewardedVideoListener p0) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideos;->setRewardedVideoListener(Lcom/mopub/mobileads/MoPubRewardedVideoListener;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideos;->setRewardedVideoListener(Lcom/mopub/mobileads/MoPubRewardedVideoListener;)V");
                        MoPubRewardedVideos.setRewardedVideoListener(p0);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideos;->setRewardedVideoListener(Lcom/mopub/mobileads/MoPubRewardedVideoListener;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    cj.b.debug("starting MoPub request with ad unit ID: " + cj.this.a);
                    switch (AnonymousClass4.a[cj.this.c.ordinal()]) {
                        case 1:
                            safedk_MoPubRewardedVideos_setRewardedVideoListener_ef4c9f0e5c4025af203022f011b58e5a(new MoPubRewardedVideoListener() { // from class: iqzone.cj.2.1
                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoLoadSuccess(@NonNull String s) {
                                    cj.b.debug("MoPub onRewardedVideoLoadSuccess");
                                    cj.this.h = true;
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoLoadFailure(@NonNull String s, @NonNull MoPubErrorCode moPubErrorCode) {
                                    cj.b.debug("MoPub onRewardedVideoLoadFailure: " + moPubErrorCode);
                                    cj.this.g = true;
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoStarted(@NonNull String s) {
                                    ck.a myVideoListener = cj.this.j;
                                    if (myVideoListener != null) {
                                        myVideoListener.a();
                                    }
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoPlaybackError(@NonNull String s, @NonNull MoPubErrorCode moPubErrorCode) {
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoClicked(@NonNull String s) {
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoClosed(@NonNull String s) {
                                    ck.a myVideoListener = cj.this.j;
                                    if (myVideoListener != null) {
                                        myVideoListener.a(true);
                                        myVideoListener.b();
                                    }
                                }

                                @Override // com.mopub.mobileads.MoPubRewardedVideoListener
                                public void onRewardedVideoCompleted(@NonNull Set<String> set, @NonNull MoPubReward moPubReward) {
                                    ck.a myVideoListener = cj.this.j;
                                    if (myVideoListener != null) {
                                        myVideoListener.a(false);
                                    }
                                }
                            });
                            safedk_MoPubRewardedVideos_loadRewardedVideo_57a429fb815550b3b2e31aef9714f7b2(cj.this.a, safedk_MoPubRewardedVideoManager$RequestParameters_init_87d6f751abf965c3d5c3b4307e738a93(null), new MediationSettings[0]);
                            break;
                        case 2:
                            if (cj.this.k == null) {
                                cj.b.debug("MoPub mMoPubInterstitial == null");
                                cj.this.k = safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(activity, cj.this.a);
                                cj.b.debug("MoPub mMoPubInterstitial 1");
                                safedk_MoPubInterstitial_setInterstitialAdListener_3fc04eca56567ef92d1126b8a1593674(cj.this.k, new MoPubInterstitial.InterstitialAdListener() { // from class: iqzone.cj.2.2
                                    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
                                    public void onInterstitialLoaded(MoPubInterstitial moPubInterstitial) {
                                        cj.b.debug("MoPub onInterstitialLoaded");
                                        cj.this.h = true;
                                    }

                                    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
                                    public void onInterstitialFailed(MoPubInterstitial moPubInterstitial, MoPubErrorCode moPubErrorCode) {
                                        cj.b.debug("MoPub onInterstitialFailed");
                                        cj.this.g = true;
                                    }

                                    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
                                    public void onInterstitialShown(MoPubInterstitial moPubInterstitial) {
                                        ck.a myVideoListener = cj.this.j;
                                        if (myVideoListener != null) {
                                            myVideoListener.a();
                                        }
                                    }

                                    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
                                    public void onInterstitialClicked(MoPubInterstitial moPubInterstitial) {
                                    }

                                    @Override // com.mopub.mobileads.MoPubInterstitial.InterstitialAdListener
                                    public void onInterstitialDismissed(MoPubInterstitial moPubInterstitial) {
                                        ck.a myVideoListener = cj.this.j;
                                        if (myVideoListener != null) {
                                            myVideoListener.b();
                                        }
                                    }
                                });
                            }
                            cj.b.debug("MoPub mMoPubInterstitial 2");
                            safedk_MoPubInterstitial_load_2d285f37c11a6505bdc36c5b4e45ef92(cj.this.k);
                            cj.b.debug("MoPub mMoPubInterstitial 3");
                            break;
                    }
                    cj.b.debug("MoPub after Load");
                }
            });
        }
    }

    /* JADX INFO: renamed from: iqzone.cj$4, reason: invalid class name */
    /* JADX INFO: compiled from: MoPubSession.java */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cj$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/cj$4;-><clinit>()V");
                safedk_cj$4_clinit_40a9b07323c3cfc976869df690bec4c8();
                startTimeStats.stopMeasure("Liqzone/cj$4;-><clinit>()V");
            }
        }

        static void safedk_cj$4_clinit_40a9b07323c3cfc976869df690bec4c8() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.g.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[v.f.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public boolean a() {
        b.debug(AdColonyAppOptions.MOPUB, "MoPub sdkIsAdAvailable");
        switch (AnonymousClass4.a[this.c.ordinal()]) {
            case 1:
                b.debug(AdColonyAppOptions.MOPUB, "MoPub sdkIsAdAvailable VIDEO");
                if (!safedk_MoPubRewardedVideos_hasRewardedVideo_8e08e5c41b6b9a99fc2e1efd6178f741(this.a)) {
                    return false;
                }
                b.debug(AdColonyAppOptions.MOPUB, "MoPub sdkIsAdAvailable hasRewardedVideo = true");
                return true;
            case 2:
                b.debug(AdColonyAppOptions.MOPUB, "MoPub sdkIsAdAvailable STATIC_INTERSTITIAL adLoaded = " + this.h);
                return this.h;
            default:
                return false;
        }
    }

    public boolean b() {
        return this.g;
    }

    public void a(ck.a videoListener) {
        this.j = videoListener;
    }

    public void b(Activity activity) {
        b.debug(AdColonyAppOptions.MOPUB, "ShowAd() Called");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.cj.3
            public static boolean safedk_MoPubInterstitial_show_8d1fd2b3f1ea47f767dc0c1b8bee43bb(MoPubInterstitial p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
                boolean zShow = p0.show();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;->show()Z");
                return zShow;
            }

            public static void safedk_MoPubRewardedVideos_showRewardedVideo_24b62475502ecc51bb6484554f137bb6(String p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideos;->showRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideos;->showRewardedVideo(Ljava/lang/String;)V");
                    MoPubRewardedVideos.showRewardedVideo(p0);
                    startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideos;->showRewardedVideo(Ljava/lang/String;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (AnonymousClass4.a[cj.this.c.ordinal()]) {
                    case 1:
                        safedk_MoPubRewardedVideos_showRewardedVideo_24b62475502ecc51bb6484554f137bb6(cj.this.a);
                        break;
                    case 2:
                        safedk_MoPubInterstitial_show_8d1fd2b3f1ea47f767dc0c1b8bee43bb(cj.this.k);
                        break;
                }
            }
        });
    }
}
