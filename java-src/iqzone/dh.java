package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.vungle.warren.AdConfig;
import com.vungle.warren.InitCallback;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VungleSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class dh {
    private static final Logger a = null;
    private final Context b;
    private final String c;
    private final boolean d;
    private final Map<String, String> e;
    private final String f;
    private di.a g = new di.a() { // from class: iqzone.dh.1
        @Override // iqzone.di.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.di.a
        public void a() {
        }
    };
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dh;-><clinit>()V");
            safedk_dh_clinit_f62cf289aa331ccface5ae01c4860619();
            startTimeStats.stopMeasure("Liqzone/dh;-><clinit>()V");
        }
    }

    public static AdConfig safedk_AdConfig_init_e0842b447ffb40d6f3c8214e66102f93() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/AdConfig;-><init>()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/AdConfig;-><init>()V");
        AdConfig adConfig = new AdConfig();
        startTimeStats.stopMeasure("Lcom/vungle/warren/AdConfig;-><init>()V");
        return adConfig;
    }

    public static void safedk_Vungle_init_9829c9d5aa46806c6c7e10d8a197578f(Collection p0, String p1, Context p2, InitCallback p3) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->init(Ljava/util/Collection;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->init(Ljava/util/Collection;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
            Vungle.init((Collection<String>) p0, p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->init(Ljava/util/Collection;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
        }
    }

    public static boolean safedk_Vungle_isInitialized_11a0c0ec0da9e0c047ac25c7ba501bcf() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->isInitialized()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->isInitialized()Z");
        boolean zIsInitialized = Vungle.isInitialized();
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->isInitialized()Z");
        return zIsInitialized;
    }

    public static void safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(String p0, LoadAdCallback p1) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
            Vungle.loadAd(p0, p1);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
        }
    }

    public static void safedk_Vungle_playAd_a326d25cd0b68520257f52996033ae17(String p0, AdConfig p1, PlayAdCallback p2) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
            Vungle.playAd(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
        }
    }

    static void safedk_dh_clinit_f62cf289aa331ccface5ae01c4860619() {
        a = LoggerFactory.getLogger(dh.class);
    }

    public dh(Context context, String appID, String placementID, boolean testMode, Map<String, String> properties) {
        this.f = placementID;
        this.e = properties;
        this.d = testMode;
        this.b = context;
        this.c = appID;
    }

    public void a(Activity activity) {
        if (activity != null && this.c != null && this.f != null && !this.j) {
            this.j = true;
            List<String> placement_collection = Arrays.asList(this.f);
            final LoadAdCallback vungleLoadAdCallback = new LoadAdCallback() { // from class: iqzone.dh.2
                @Override // com.vungle.warren.LoadAdCallback
                public void onAdLoad(String placementReferenceId) {
                    dh.a.debug("vungle ad loaded");
                    dh.this.k = true;
                }

                @Override // com.vungle.warren.LoadAdCallback
                public void onError(String placementReferenceId, Throwable throwable) {
                    dh.a.debug("vungle Failed to load ad placementReferenceId " + placementReferenceId);
                    dh.a.debug("vungle Failed to load ad " + throwable.getMessage());
                    dh.this.h = true;
                }
            };
            if (safedk_Vungle_isInitialized_11a0c0ec0da9e0c047ac25c7ba501bcf()) {
                df.a();
                a.debug("vungle skipping initialization");
                this.i = true;
                safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(this.f, vungleLoadAdCallback);
                return;
            }
            safedk_Vungle_init_9829c9d5aa46806c6c7e10d8a197578f(placement_collection, this.c, this.b, new InitCallback() { // from class: iqzone.dh.3
                public static void safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(String p0, LoadAdCallback p1) {
                    com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
                        Vungle.loadAd(p0, p1);
                        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
                    }
                }

                @Override // com.vungle.warren.InitCallback
                public void onSuccess() {
                    df.a();
                    dh.a.debug("vungle initializing success");
                    dh.this.i = true;
                    safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(dh.this.f, vungleLoadAdCallback);
                }

                @Override // com.vungle.warren.InitCallback
                public void onError(Throwable throwable) {
                    dh.a.debug("vungle initializing failure");
                    dh.this.h = true;
                }

                @Override // com.vungle.warren.InitCallback
                public void onAutoCacheAdAvailable(String placementId) {
                    dh.a.debug("vungle auto cache available");
                }
            });
        }
    }

    public void a() {
        e();
    }

    private void e() {
    }

    public boolean b() {
        return !this.h && this.k;
    }

    public boolean c() {
        return this.h;
    }

    public void a(di.a videoListener) {
        this.g = videoListener;
    }

    public void b(Activity activity) {
        AdConfig config = safedk_AdConfig_init_e0842b447ffb40d6f3c8214e66102f93();
        safedk_Vungle_playAd_a326d25cd0b68520257f52996033ae17(this.f, config, new PlayAdCallback() { // from class: iqzone.dh.4
            @Override // com.vungle.warren.PlayAdCallback
            public void onAdStart(String placementReferenceId) {
                if (dh.this.g != null) {
                    dh.this.g.a();
                }
            }

            @Override // com.vungle.warren.PlayAdCallback
            public void onAdEnd(String placementReferenceId, boolean completed, boolean isCTAClicked) {
                if (dh.this.g != null) {
                    dh.this.g.a((completed || isCTAClicked) ? false : true);
                }
            }

            @Override // com.vungle.warren.PlayAdCallback
            public void onError(String placementReferenceId, Throwable throwable) {
            }
        });
    }
}
