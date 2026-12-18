package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.HyprMXPresentation;
import com.hyprmx.android.sdk.HyprMXReward;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class br {
    private static final Logger a = null;
    private final Context b;
    private final Map<String, String> c;
    private final String d;
    private final String e;
    private final String f;
    private bs.a g = new bs.a() { // from class: iqzone.br.1
        @Override // iqzone.bs.a
        public void a(boolean skipped) {
        }
    };
    private boolean h;
    private boolean i;
    private HyprMXPresentation j;
    private boolean k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/br;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/br;-><clinit>()V");
            safedk_br_clinit_e58633d700ef9719af0b26f3e01161a6();
            startTimeStats.stopMeasure("Liqzone/br;-><clinit>()V");
        }
    }

    public static HyprMXHelper safedk_HyprMXHelper_getInstance_5840ed75ea2478090b85e3d78baa9a94() {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance()Lcom/hyprmx/android/sdk/HyprMXHelper;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance()Lcom/hyprmx/android/sdk/HyprMXHelper;");
        HyprMXHelper hyprMXHelper = HyprMXHelper.getInstance();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance()Lcom/hyprmx/android/sdk/HyprMXHelper;");
        return hyprMXHelper;
    }

    public static HyprMXHelper safedk_HyprMXHelper_getInstance_d29072a094211bbcceb414180ac75c91(Context p0, String p1, String p2, String p3) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hyprmx/android/sdk/HyprMXHelper;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hyprmx/android/sdk/HyprMXHelper;");
        HyprMXHelper hyprMXHelper = HyprMXHelper.getInstance(p0, p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXHelper;->getInstance(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hyprmx/android/sdk/HyprMXHelper;");
        return hyprMXHelper;
    }

    public static void safedk_HyprMXHelper_setRewards_9cc3434c52386c89ec40f90038a6af8a(HyprMXHelper p0, HyprMXReward[] p1) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXHelper;->setRewards([Lcom/hyprmx/android/sdk/HyprMXReward;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXHelper;->setRewards([Lcom/hyprmx/android/sdk/HyprMXReward;)V");
            p0.setRewards(p1);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXHelper;->setRewards([Lcom/hyprmx/android/sdk/HyprMXReward;)V");
        }
    }

    public static HyprMXPresentation safedk_HyprMXPresentation_init_09ef141c8e597172fa2bda4a43fc70b0() {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXPresentation;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXPresentation;-><init>()V");
        HyprMXPresentation hyprMXPresentation = new HyprMXPresentation();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXPresentation;-><init>()V");
        return hyprMXPresentation;
    }

    public static void safedk_HyprMXPresentation_prepare_a55417ac2c919f67ce395ac905c8fd84(HyprMXPresentation p0, OnOffersAvailableResponseListener p1) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXPresentation;->prepare(Lcom/hyprmx/android/sdk/utility/OnOffersAvailableResponseListener;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXPresentation;->prepare(Lcom/hyprmx/android/sdk/utility/OnOffersAvailableResponseListener;)V");
            p0.prepare(p1);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXPresentation;->prepare(Lcom/hyprmx/android/sdk/utility/OnOffersAvailableResponseListener;)V");
        }
    }

    public static HyprMXReward safedk_HyprMXReward_init_848f860e95da54438d170a5c3ccfacf6(int p0, float p1, int p2, String p3) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXReward;-><init>(IFILjava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXReward;-><init>(IFILjava/lang/String;)V");
        HyprMXReward hyprMXReward = new HyprMXReward(p0, p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXReward;-><init>(IFILjava/lang/String;)V");
        return hyprMXReward;
    }

    static void safedk_br_clinit_e58633d700ef9719af0b26f3e01161a6() {
        a = LoggerFactory.getLogger(br.class);
    }

    public br(Context context, String distributorID, String propertyID, String userID, Map<String, String> properties) {
        this.c = properties;
        this.b = context;
        this.d = distributorID;
        this.e = propertyID;
        this.f = userID;
    }

    public void a(final Activity activity) {
        Handler handler = new ku(Looper.getMainLooper());
        if (activity != null && this.d != null && this.e != null && !this.k) {
            this.k = true;
            handler.post(new Runnable() { // from class: iqzone.br.2
                @Override // java.lang.Runnable
                public void run() {
                    br.a.debug("starting hypermx request");
                    OnOffersAvailableResponseListener offersAvailableResponseListener = new OnOffersAvailableResponseListener() { // from class: iqzone.br.2.1
                        public static Offer safedk_OffersAvailableResponse_getOffer_f1e6f4177ef5c3ca3e57aec7f0cef9c7(OffersAvailableResponse p0) {
                            com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/api/data/OffersAvailableResponse;->getOffer()Lcom/hyprmx/android/sdk/api/data/Offer;");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/api/data/OffersAvailableResponse;->getOffer()Lcom/hyprmx/android/sdk/api/data/Offer;");
                            Offer offer = p0.getOffer();
                            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/api/data/OffersAvailableResponse;->getOffer()Lcom/hyprmx/android/sdk/api/data/Offer;");
                            return offer;
                        }

                        @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableResponseListener
                        public void onError(int statusCode, Exception error) {
                            br.a.debug("hyprmx error " + statusCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + error.getMessage());
                            br.this.h = true;
                        }

                        @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseListener
                        public void onOffersAvailable(OffersAvailableResponse response) {
                            br.a.debug("hyprmx onOffersAvailable");
                            br.this.i = true;
                        }

                        @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseListener
                        public void onNoOffersAvailable(OffersAvailableResponse response) {
                            br.a.debug("hyprmx onNoOffersAvailable " + safedk_OffersAvailableResponse_getOffer_f1e6f4177ef5c3ca3e57aec7f0cef9c7(response));
                            br.this.h = true;
                        }
                    };
                    br.this.a(activity, br.this.d, br.this.e, br.this.f, offersAvailableResponseListener, br.this.c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, String distributorID, String propertyID, String userID, OnOffersAvailableResponseListener offersAvailableResponseListener, Map<String, String> properties) {
        safedk_HyprMXHelper_getInstance_d29072a094211bbcceb414180ac75c91(activity, distributorID, propertyID, userID);
        String setRewards = properties.get(ApiHelperImpl.PARAM_REWARDS);
        if (setRewards == null || "true".equalsIgnoreCase(setRewards.trim())) {
            String rewardValueString = properties.get("rewardValue");
            String rewardIDString = properties.get("rewardID");
            String rewardTitleString = properties.get("rewardTitle");
            if (rewardTitleString == null) {
                rewardTitleString = "sean's magic tokens";
            }
            float rewardValue = 0.005f;
            if (rewardValueString != null) {
                try {
                    rewardValue = Float.parseFloat(rewardValueString);
                } catch (Exception e) {
                    a.error("ERROR", (Throwable) e);
                }
            }
            int rewardID = 0;
            if (rewardIDString != null) {
                try {
                    rewardID = Integer.parseInt(rewardIDString);
                } catch (Exception e2) {
                    a.error("ERROR", (Throwable) e2);
                }
            }
            if (rewardValueString != null) {
                try {
                    rewardValue = Float.parseFloat(rewardValueString);
                } catch (Exception e3) {
                    a.error("ERROR", (Throwable) e3);
                }
            }
            HyprMXReward[] rewards = {safedk_HyprMXReward_init_848f860e95da54438d170a5c3ccfacf6(rewardID, rewardValue, DefaultOggSeeker.MATCH_BYTE_RANGE, rewardTitleString)};
            safedk_HyprMXHelper_setRewards_9cc3434c52386c89ec40f90038a6af8a(safedk_HyprMXHelper_getInstance_5840ed75ea2478090b85e3d78baa9a94(), rewards);
        }
        if (this.j == null) {
            this.j = safedk_HyprMXPresentation_init_09ef141c8e597172fa2bda4a43fc70b0();
        }
        safedk_HyprMXPresentation_prepare_a55417ac2c919f67ce395ac905c8fd84(this.j, offersAvailableResponseListener);
    }

    public boolean a() {
        return this.i;
    }

    public boolean b() {
        return this.h;
    }

    public void a(bs.a videoListener) {
        this.g = videoListener;
    }

    public void b(final Activity activity) {
        Log.d("HyperMX", "hyperMX ShowAd() Called");
        if (this.i) {
            activity.runOnUiThread(new Runnable() { // from class: iqzone.br.3
                public static void safedk_HyprMXPresentation_show_2345e444fd0f6d986ff6dd9f1cbe194f(HyprMXPresentation p0, Activity p1) {
                    com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXPresentation;->show(Landroid/app/Activity;)V");
                    if (DexBridge.isSDKEnabled("com.hyprmx")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXPresentation;->show(Landroid/app/Activity;)V");
                        p0.show(p1);
                        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXPresentation;->show(Landroid/app/Activity;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    Log.d("HyperMX", "hyperMX.showAd() internal called with adLoaded");
                    safedk_HyprMXPresentation_show_2345e444fd0f6d986ff6dd9f1cbe194f(br.this.j, activity);
                }
            });
        }
    }
}
