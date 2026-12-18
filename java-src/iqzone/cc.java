package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IronSourceSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class cc {
    public static Set<IronSource.AD_UNIT> a;
    private static final Logger b = null;
    private final v c;
    private final String d;
    private final Map<String, String> e;
    private final Context f;
    private final ExecutorService g;
    private final String h;
    private boolean i;
    private boolean j;
    private cd.a k = new cd.a() { // from class: iqzone.cc.1
        @Override // iqzone.cd.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.cd.a
        public void a() {
        }

        @Override // iqzone.cd.a
        public void b() {
        }
    };
    private RewardedVideoListener l;
    private InterstitialListener m;
    private ISDemandOnlyRewardedVideoListener n;
    private ISDemandOnlyInterstitialListener o;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cc;-><clinit>()V");
            safedk_cc_clinit_edbae2a8c271e0f1efc4ff667369962c();
            startTimeStats.stopMeasure("Liqzone/cc;-><clinit>()V");
        }
    }

    public static boolean safedk_IronSource_isISDemandOnlyInterstitialReady_8c81aea6afbb69b10005ad0b40a0bf67(String p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyInterstitialReady(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyInterstitialReady(Ljava/lang/String;)Z");
        boolean zIsISDemandOnlyInterstitialReady = IronSource.isISDemandOnlyInterstitialReady(p0);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyInterstitialReady(Ljava/lang/String;)Z");
        return zIsISDemandOnlyInterstitialReady;
    }

    public static boolean safedk_IronSource_isISDemandOnlyRewardedVideoAvailable_9cca730ec0c6e2ced221fe6006854d4c(String p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        boolean zIsISDemandOnlyRewardedVideoAvailable = IronSource.isISDemandOnlyRewardedVideoAvailable(p0);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        return zIsISDemandOnlyRewardedVideoAvailable;
    }

    public static boolean safedk_IronSource_isInterstitialReady_c4f5d3a8ce1b852a2e2d758acd576c44() {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
        boolean zIsInterstitialReady = IronSource.isInterstitialReady();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
        return zIsInterstitialReady;
    }

    public static boolean safedk_IronSource_isRewardedVideoAvailable_47c3f31629bfac433b05eaa888343fc2() {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
        boolean zIsRewardedVideoAvailable = IronSource.isRewardedVideoAvailable();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
        return zIsRewardedVideoAvailable;
    }

    static void safedk_cc_clinit_edbae2a8c271e0f1efc4ff667369962c() {
        b = LoggerFactory.getLogger(cc.class);
        a = new HashSet();
    }

    public cc(fj iQzoneContext, v adSpec, Context context, String appKey, String instanceID, Map<String, String> properties, ExecutorService bulkThreads) {
        this.c = adSpec;
        this.e = properties;
        this.f = context;
        this.d = appKey;
        this.h = instanceID;
        this.g = bulkThreads;
    }

    public void a(Activity activity) {
        if (!this.j && activity != null) {
            this.j = true;
            Handler handler = new ku(Looper.getMainLooper());
            handler.post(new Runnable() { // from class: iqzone.cc.2
                public static void safedk_IronSource_loadISDemandOnlyInterstitial_5a517a3b763a836725c1042ee0bca30f(String p0) {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->loadISDemandOnlyInterstitial(Ljava/lang/String;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->loadISDemandOnlyInterstitial(Ljava/lang/String;)V");
                        IronSource.loadISDemandOnlyInterstitial(p0);
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->loadISDemandOnlyInterstitial(Ljava/lang/String;)V");
                    }
                }

                public static void safedk_IronSource_loadInterstitial_53dcdd939d41bfc787d140dabf1f4af2() {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->loadInterstitial()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->loadInterstitial()V");
                        IronSource.loadInterstitial();
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->loadInterstitial()V");
                    }
                }

                public static void safedk_IronSource_removeInterstitialListener_d0fd8fc5ea78275e0dfcc87872c7a345() {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->removeInterstitialListener()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->removeInterstitialListener()V");
                        IronSource.removeInterstitialListener();
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->removeInterstitialListener()V");
                    }
                }

                public static void safedk_IronSource_removeRewardedVideoListener_6b0eca28ae8dedfe520abe3f81d6d07c() {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->removeRewardedVideoListener()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->removeRewardedVideoListener()V");
                        IronSource.removeRewardedVideoListener();
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->removeRewardedVideoListener()V");
                    }
                }

                public static void safedk_IronSource_setISDemandOnlyInterstitialListener_12cd55323f2c7c79e28c9acd11830b56(ISDemandOnlyInterstitialListener p0) {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyInterstitialListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyInterstitialListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyInterstitialListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyInterstitialListener;)V");
                        IronSource.setISDemandOnlyInterstitialListener(p0);
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyInterstitialListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyInterstitialListener;)V");
                    }
                }

                public static void safedk_IronSource_setISDemandOnlyRewardedVideoListener_65af15aecbc7ec0a7e4c71380d624cc7(ISDemandOnlyRewardedVideoListener p0) {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
                        IronSource.setISDemandOnlyRewardedVideoListener(p0);
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
                    }
                }

                public static void safedk_IronSource_setInterstitialListener_3da383dc54cba4f2a7babeaa1dc68c9a(InterstitialListener p0) {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->setInterstitialListener(Lcom/ironsource/mediationsdk/sdk/InterstitialListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->setInterstitialListener(Lcom/ironsource/mediationsdk/sdk/InterstitialListener;)V");
                        IronSource.setInterstitialListener(p0);
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->setInterstitialListener(Lcom/ironsource/mediationsdk/sdk/InterstitialListener;)V");
                    }
                }

                public static void safedk_IronSource_setRewardedVideoListener_1e74c40a8186239c7a9999bc28f1c417(RewardedVideoListener p0) {
                    com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->setRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/RewardedVideoListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->setRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/RewardedVideoListener;)V");
                        IronSource.setRewardedVideoListener(p0);
                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->setRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/RewardedVideoListener;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    cc.b.debug("starting IronSource request with appKey: " + cc.this.d);
                    switch (AnonymousClass4.a[cc.this.c.ordinal()]) {
                        case 1:
                            if (cc.this.h != null && !cc.this.h.isEmpty()) {
                                cc.this.n = new ISDemandOnlyRewardedVideoListener() { // from class: iqzone.cc.2.1
                                    public static String safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(IronSourceError p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        String errorMessage = p0.getErrorMessage();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        return errorMessage;
                                    }

                                    public static String safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(Placement p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        String placementName = p0.getPlacementName();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        return placementName;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAdOpened(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAdOpened");
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAdClosed(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAdClosed");
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(true);
                                            myVideoListener.b();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAvailabilityChanged(String instanceId, boolean available) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAvailabilityChanged = " + available);
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAdRewarded(String instanceId, Placement placement) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAdRewarded placement = " + safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(placement));
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(false);
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAdShowFailed(String instanceId, IronSourceError error) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAdShowFailed ironSourceError = " + safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(error));
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.b();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
                                    public void onRewardedVideoAdClicked(String instanceId, Placement placement) {
                                        cc.b.debug("IRONSOURCE INSTANCED onRewardedVideoAdClicked placement = " + safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(placement));
                                    }
                                };
                                cc.b.debug("IRONSOURCE INSTANCED init");
                                safedk_IronSource_setISDemandOnlyRewardedVideoListener_65af15aecbc7ec0a7e4c71380d624cc7(cc.this.n);
                            } else {
                                cc.this.l = new RewardedVideoListener() { // from class: iqzone.cc.2.2
                                    public static String safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(IronSourceError p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        String errorMessage = p0.getErrorMessage();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        return errorMessage;
                                    }

                                    public static String safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(Placement p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        String placementName = p0.getPlacementName();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/model/Placement;->getPlacementName()Ljava/lang/String;");
                                        return placementName;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdOpened() {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdOpened");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdClosed() {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdClosed");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAvailabilityChanged(boolean b2) {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAvailabilityChanged = " + b2);
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdStarted() {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdStarted");
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdEnded() {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdEnded");
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(true);
                                            myVideoListener.b();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdRewarded(Placement placement) {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdRewarded placement = " + safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(placement));
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(false);
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdShowFailed ironSourceError = " + safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(ironSourceError));
                                        cd.a myVideoListener = cc.this.k;
                                        if (myVideoListener != null) {
                                            myVideoListener.b();
                                        }
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
                                    public void onRewardedVideoAdClicked(Placement placement) {
                                        cc.b.debug("IRONSOURCE onRewardedVideoAdClicked placement = " + safedk_Placement_getPlacementName_95804d98d1c752825c86202ff4802d04(placement));
                                    }
                                };
                                safedk_IronSource_removeRewardedVideoListener_6b0eca28ae8dedfe520abe3f81d6d07c();
                                safedk_IronSource_setRewardedVideoListener_1e74c40a8186239c7a9999bc28f1c417(cc.this.l);
                                cc.b.debug("IRONSOURCE non-INSTANCED init");
                            }
                            break;
                        case 2:
                            if (cc.this.h != null && !cc.this.h.isEmpty()) {
                                cc.this.o = new ISDemandOnlyInterstitialListener() { // from class: iqzone.cc.2.3
                                    public static String safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(IronSourceError p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        String errorMessage = p0.getErrorMessage();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        return errorMessage;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdReady(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdReady");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdLoadFailed(String instanceId, IronSourceError error) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdLoadFailed errorCode: " + safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(error));
                                        cc.this.i = true;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdOpened(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdOpened");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdClosed(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdClosed");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdShowSucceeded(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdShowSucceeded");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdShowFailed(String instanceId, IronSourceError error) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdShowFailed");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
                                    public void onInterstitialAdClicked(String instanceId) {
                                        cc.b.debug("IRONSOURCE INSTANCED onInterstitialAdClicked");
                                    }
                                };
                                safedk_IronSource_setISDemandOnlyInterstitialListener_12cd55323f2c7c79e28c9acd11830b56(cc.this.o);
                                cc.b.debug("IRONSOURCE_INITIALIZATION Interstitial instance pre 1");
                                if (!cc.this.a()) {
                                    cc.b.debug("IRONSOURCE_INITIALIZATION Interstitial instance pre 2");
                                    safedk_IronSource_loadISDemandOnlyInterstitial_5a517a3b763a836725c1042ee0bca30f(cc.this.h);
                                }
                            } else {
                                cc.this.m = new InterstitialListener() { // from class: iqzone.cc.2.4
                                    public static String safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(IronSourceError p0) {
                                        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        String errorMessage = p0.getErrorMessage();
                                        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;");
                                        return errorMessage;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdReady() {
                                        cc.b.debug("IRONSOURCE onInterstitialAdReady");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
                                        cc.b.debug("IRONSOURCE onInterstitialAdLoadFailed errorCode: " + safedk_IronSourceError_getErrorMessage_bb3127a9e6046048f9cbd9ecffad96e9(ironSourceError));
                                        cc.this.i = true;
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdOpened() {
                                        cc.b.debug("IRONSOURCE onInterstitialAdOpened");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdClosed() {
                                        cc.b.debug("IRONSOURCE onInterstitialAdClosed");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdShowSucceeded() {
                                        cc.b.debug("IRONSOURCE onInterstitialAdShowSucceeded");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
                                        cc.b.debug("IRONSOURCE onInterstitialAdShowFailed");
                                    }

                                    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
                                    public void onInterstitialAdClicked() {
                                        cc.b.debug("IRONSOURCE onInterstitialAdClicked");
                                    }
                                };
                                safedk_IronSource_removeInterstitialListener_d0fd8fc5ea78275e0dfcc87872c7a345();
                                safedk_IronSource_setInterstitialListener_3da383dc54cba4f2a7babeaa1dc68c9a(cc.this.m);
                                cc.b.debug("IRONSOURCE_INITIALIZATION Interstitial non-instance pre 1");
                                if (!cc.this.a()) {
                                    cc.b.debug("IRONSOURCE_INITIALIZATION Interstitial non-instance pre 2");
                                    safedk_IronSource_loadInterstitial_53dcdd939d41bfc787d140dabf1f4af2();
                                }
                            }
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: iqzone.cc$4, reason: invalid class name */
    /* JADX INFO: compiled from: IronSourceSession.java */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cc$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/cc$4;-><clinit>()V");
                safedk_cc$4_clinit_51e7d8e28fc71ca040071893b37b0c5e();
                startTimeStats.stopMeasure("Liqzone/cc$4;-><clinit>()V");
            }
        }

        static void safedk_cc$4_clinit_51e7d8e28fc71ca040071893b37b0c5e() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.g.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public boolean a() {
        b.debug("IRONSOURCE isavailable " + this.h);
        switch (AnonymousClass4.a[this.c.ordinal()]) {
            case 1:
                if (this.h != null && !this.h.isEmpty()) {
                    return safedk_IronSource_isISDemandOnlyRewardedVideoAvailable_9cca730ec0c6e2ced221fe6006854d4c(this.h);
                }
                return safedk_IronSource_isRewardedVideoAvailable_47c3f31629bfac433b05eaa888343fc2();
            case 2:
                if (this.h != null && !this.h.isEmpty()) {
                    return safedk_IronSource_isISDemandOnlyInterstitialReady_8c81aea6afbb69b10005ad0b40a0bf67(this.h);
                }
                return safedk_IronSource_isInterstitialReady_c4f5d3a8ce1b852a2e2d758acd576c44();
            default:
                return false;
        }
    }

    public boolean b() {
        return this.i;
    }

    public void a(cd.a videoListener) {
        this.k = videoListener;
    }

    public void b(Activity activity) {
        b.debug("IronSource", "ShowAd() Called");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.cc.3
            public static boolean safedk_IronSource_isInterstitialReady_c4f5d3a8ce1b852a2e2d758acd576c44() {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
                boolean zIsInterstitialReady = IronSource.isInterstitialReady();
                startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isInterstitialReady()Z");
                return zIsInterstitialReady;
            }

            public static boolean safedk_IronSource_isRewardedVideoAvailable_47c3f31629bfac433b05eaa888343fc2() {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
                boolean zIsRewardedVideoAvailable = IronSource.isRewardedVideoAvailable();
                startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isRewardedVideoAvailable()Z");
                return zIsRewardedVideoAvailable;
            }

            public static void safedk_IronSource_showISDemandOnlyInterstitial_62bfe28d4689743f0af01f02a066e462(String p0) {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyInterstitial(Ljava/lang/String;)V");
                    IronSource.showISDemandOnlyInterstitial(p0);
                    startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_IronSource_showISDemandOnlyRewardedVideo_0648d823273b426bea894841a8309aa4(String p0) {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;)V");
                    IronSource.showISDemandOnlyRewardedVideo(p0);
                    startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_IronSource_showInterstitial_3ae27daeba09a9814e12829ab27d7297() {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->showInterstitial()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->showInterstitial()V");
                    IronSource.showInterstitial();
                    startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->showInterstitial()V");
                }
            }

            public static void safedk_IronSource_showRewardedVideo_a4fbae8735913b0d3bececc3ee76d3de() {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->showRewardedVideo()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->showRewardedVideo()V");
                    IronSource.showRewardedVideo();
                    startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->showRewardedVideo()V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (AnonymousClass4.a[cc.this.c.ordinal()]) {
                    case 1:
                        if (cc.this.h != null && !cc.this.h.isEmpty()) {
                            safedk_IronSource_showISDemandOnlyRewardedVideo_0648d823273b426bea894841a8309aa4(cc.this.h);
                        } else if (safedk_IronSource_isRewardedVideoAvailable_47c3f31629bfac433b05eaa888343fc2()) {
                            safedk_IronSource_showRewardedVideo_a4fbae8735913b0d3bececc3ee76d3de();
                        }
                        break;
                    case 2:
                        if (cc.this.h != null && !cc.this.h.isEmpty()) {
                            safedk_IronSource_showISDemandOnlyInterstitial_62bfe28d4689743f0af01f02a066e462(cc.this.h);
                        } else if (safedk_IronSource_isInterstitialReady_c4f5d3a8ce1b852a2e2d758acd576c44()) {
                            safedk_IronSource_showInterstitial_3ae27daeba09a9814e12829ab27d7297();
                        }
                        break;
                }
            }
        });
    }
}
