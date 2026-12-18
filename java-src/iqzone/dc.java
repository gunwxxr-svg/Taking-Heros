package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.adcolony.sdk.AdColonyAppOptions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UnitySession.java */
/* JADX INFO: loaded from: classes3.dex */
public class dc {
    private static final Logger b = null;
    public String a;
    private final v c;
    private final String d;
    private final Map<String, String> e;
    private final Context f;
    private final ExecutorService g;
    private boolean h;
    private boolean i;
    private boolean j;
    private dd.a k = new dd.a() { // from class: iqzone.dc.1
        @Override // iqzone.dd.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.dd.a
        public void a() {
        }

        @Override // iqzone.dd.a
        public void b() {
        }
    };

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dc;-><clinit>()V");
            safedk_dc_clinit_0b5bbc1b9e6af018e9b42f52ed79512d();
            startTimeStats.stopMeasure("Liqzone/dc;-><clinit>()V");
        }
    }

    public static boolean safedk_UnityAds_isReady_07d376e8b3439f9a8d959d23d7d786d2() {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->isReady()Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->isReady()Z");
        boolean zIsReady = UnityAds.isReady();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->isReady()Z");
        return zIsReady;
    }

    static void safedk_dc_clinit_0b5bbc1b9e6af018e9b42f52ed79512d() {
        b = LoggerFactory.getLogger(dc.class);
    }

    public dc(fj iQzoneContext, v adSpec, Context context, String placementID, Map<String, String> properties, ExecutorService bulkThreads) {
        this.c = adSpec;
        this.e = properties;
        this.f = context;
        this.d = placementID;
        this.g = bulkThreads;
    }

    public void a(final Activity activity) {
        if (!this.j && activity != null) {
            this.j = true;
            Handler handler = new ku(Looper.getMainLooper());
            handler.post(new Runnable() { // from class: iqzone.dc.2
                public static void safedk_UnityAds_initialize_b9f0461c3b236323d0d19c1a24e3b67f(Activity p0, String p1, IUnityAdsListener p2) {
                    com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;)V");
                    if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;)V");
                        UnityAds.initialize(p0, p1, p2);
                        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;)V");
                    }
                }

                public static void safedk_UnityAds_setListener_33ceb6001a6fca81a6afe337fd3b2d8c(IUnityAdsListener p0) {
                    com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
                    if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
                        UnityAds.setListener(p0);
                        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->setListener(Lcom/unity3d/ads/IUnityAdsListener;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    dc.b.debug("starting Unity request with placement ID: " + dc.this.d);
                    IUnityAdsListener unityAdsListener = new IUnityAdsListener() { // from class: iqzone.dc.2.1
                        public static int safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(UnityAds.FinishState p0) {
                            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
                            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                                return 0;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
                            int iOrdinal = p0.ordinal();
                            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
                            return iOrdinal;
                        }

                        @Override // com.unity3d.ads.IUnityAdsListener
                        public void onUnityAdsReady(String zoneID) {
                            dc.b.debug("Unity onUnityAdsReady zone ID = " + zoneID);
                            dc.this.a = zoneID;
                            dc.this.i = true;
                        }

                        @Override // com.unity3d.ads.IUnityAdsListener
                        public void onUnityAdsStart(String s) {
                            dc.b.debug("Unity onVideoStart");
                            dd.a myVideoListener = dc.this.k;
                            if (myVideoListener != null) {
                                myVideoListener.a();
                            }
                        }

                        @Override // com.unity3d.ads.IUnityAdsListener
                        public void onUnityAdsFinish(String s, UnityAds.FinishState finishState) {
                            dc.b.debug("Unity onUnityAdsFinish");
                            dd.a myVideoListener = dc.this.k;
                            if (myVideoListener != null) {
                                switch (AnonymousClass4.a[safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(finishState)]) {
                                    case 1:
                                        myVideoListener.a(true);
                                        myVideoListener.b();
                                        break;
                                    case 2:
                                        myVideoListener.a(true);
                                        myVideoListener.b();
                                        break;
                                    case 3:
                                        myVideoListener.a(false);
                                        break;
                                }
                            }
                        }

                        @Override // com.unity3d.ads.IUnityAdsListener
                        public void onUnityAdsError(UnityAds.UnityAdsError unityAdsError, String s) {
                            dc.b.debug("Unity onUnityAdsError");
                            dc.this.h = true;
                        }
                    };
                    safedk_UnityAds_initialize_b9f0461c3b236323d0d19c1a24e3b67f(activity, dc.this.d, unityAdsListener);
                    safedk_UnityAds_setListener_33ceb6001a6fca81a6afe337fd3b2d8c(unityAdsListener);
                    dc.b.debug("Unity after Load");
                }
            });
        }
    }

    /* JADX INFO: renamed from: iqzone.dc$4, reason: invalid class name */
    /* JADX INFO: compiled from: UnitySession.java */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dc$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/dc$4;-><clinit>()V");
                safedk_dc$4_clinit_f36c2bd03cd89654ba8611b805ccfd9f();
                startTimeStats.stopMeasure("Liqzone/dc$4;-><clinit>()V");
            }
        }

        public static int safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(UnityAds.FinishState p0) {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
            int iOrdinal = p0.ordinal();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;->ordinal()I");
            return iOrdinal;
        }

        public static UnityAds.FinishState safedk_getSField_UnityAds$FinishState_COMPLETED_f75fecac95373b73ec28cb920a948d7b() {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/UnityAds$FinishState;->COMPLETED:Lcom/unity3d/ads/UnityAds$FinishState;");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return (UnityAds.FinishState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$FinishState;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;->COMPLETED:Lcom/unity3d/ads/UnityAds$FinishState;");
            UnityAds.FinishState finishState = UnityAds.FinishState.COMPLETED;
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;->COMPLETED:Lcom/unity3d/ads/UnityAds$FinishState;");
            return finishState;
        }

        public static UnityAds.FinishState safedk_getSField_UnityAds$FinishState_ERROR_0f7827f9a742e2419ae95c85918c2230() {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/UnityAds$FinishState;->ERROR:Lcom/unity3d/ads/UnityAds$FinishState;");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return (UnityAds.FinishState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$FinishState;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;->ERROR:Lcom/unity3d/ads/UnityAds$FinishState;");
            UnityAds.FinishState finishState = UnityAds.FinishState.ERROR;
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;->ERROR:Lcom/unity3d/ads/UnityAds$FinishState;");
            return finishState;
        }

        public static UnityAds.FinishState safedk_getSField_UnityAds$FinishState_SKIPPED_c09fd2485cd5646a9815b887ed778f74() {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/UnityAds$FinishState;->SKIPPED:Lcom/unity3d/ads/UnityAds$FinishState;");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return (UnityAds.FinishState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$FinishState;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;->SKIPPED:Lcom/unity3d/ads/UnityAds$FinishState;");
            UnityAds.FinishState finishState = UnityAds.FinishState.SKIPPED;
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;->SKIPPED:Lcom/unity3d/ads/UnityAds$FinishState;");
            return finishState;
        }

        static void safedk_dc$4_clinit_f36c2bd03cd89654ba8611b805ccfd9f() {
            a = new int[UnityAds.FinishState.values().length];
            try {
                a[safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(safedk_getSField_UnityAds$FinishState_ERROR_0f7827f9a742e2419ae95c85918c2230())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(safedk_getSField_UnityAds$FinishState_SKIPPED_c09fd2485cd5646a9815b887ed778f74())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[safedk_UnityAds$FinishState_ordinal_34629e43d2411d8af1e1ae4579a3d02f(safedk_getSField_UnityAds$FinishState_COMPLETED_f75fecac95373b73ec28cb920a948d7b())] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public boolean a() {
        b.debug(AdColonyAppOptions.UNITY, "UnityAds.isReady():" + safedk_UnityAds_isReady_07d376e8b3439f9a8d959d23d7d786d2());
        return safedk_UnityAds_isReady_07d376e8b3439f9a8d959d23d7d786d2();
    }

    public boolean b() {
        return this.h;
    }

    public void a(dd.a videoListener) {
        this.k = videoListener;
    }

    public void b(final Activity activity) {
        b.debug(AdColonyAppOptions.UNITY, "ShowAd() Called");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.dc.3
            public static void safedk_UnityAds_show_d0eed13f28dcef32b5bd5d47fdff42b4(Activity p0) {
                com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;)V");
                if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;)V");
                    UnityAds.show(p0);
                    startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                safedk_UnityAds_show_d0eed13f28dcef32b5bd5d47fdff42b4(activity);
            }
        });
    }
}
