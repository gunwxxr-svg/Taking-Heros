package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyZone;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdColonySession.java */
/* JADX INFO: loaded from: classes3.dex */
public class as {
    private static final Logger a = null;
    private static boolean j;
    private final Context b;
    private final kw<Void, Void> c;
    private final String d;
    private final String e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private Activity i;
    private boolean k;
    private AdColonyInterstitial l;
    private boolean m;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/as;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/as;-><clinit>()V");
            safedk_as_clinit_f329e15a05aa95306198da059ca50218();
            startTimeStats.stopMeasure("Liqzone/as;-><clinit>()V");
        }
    }

    public static boolean safedk_AdColony_removeRewardListener_419824d9ad995456e1a1b624f9590858() {
        com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
        boolean zRemoveRewardListener = AdColony.removeRewardListener();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
        return zRemoveRewardListener;
    }

    static void safedk_as_clinit_f329e15a05aa95306198da059ca50218() {
        a = LoggerFactory.getLogger(as.class);
    }

    public as(Context context, String zoneID, String zoneIDs, String appID, boolean consentAvailable, boolean gdprApplies, kw<Void, Void> initFailedCallback) {
        this.b = context;
        this.g = consentAvailable;
        this.h = gdprApplies;
        this.c = initFailedCallback;
        this.d = zoneID;
        this.e = appID;
        this.f = zoneIDs == null ? zoneID : zoneIDs;
    }

    public void a(final Activity activity) {
        this.i = activity;
        Handler handler = new ku(Looper.getMainLooper());
        if (activity != null && !this.k) {
            this.k = true;
            handler.post(new Runnable() { // from class: iqzone.as.1
                public static AdColonyAppOptions safedk_AdColonyAppOptions_init_04aa3ac4e71131dfdc08e06bced7cf22() {
                    com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColonyAppOptions;-><init>()V");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyAppOptions;-><init>()V");
                    AdColonyAppOptions adColonyAppOptions = new AdColonyAppOptions();
                    startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAppOptions;-><init>()V");
                    return adColonyAppOptions;
                }

                public static AdColonyAppOptions safedk_AdColonyAppOptions_setOption_348985f4a39af0416906fa0284836057(AdColonyAppOptions p0, String p1, boolean p2) {
                    com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColonyAppOptions;->setOption(Ljava/lang/String;Z)Lcom/adcolony/sdk/AdColonyAppOptions;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyAppOptions;->setOption(Ljava/lang/String;Z)Lcom/adcolony/sdk/AdColonyAppOptions;");
                    AdColonyAppOptions option = p0.setOption(p1, p2);
                    startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAppOptions;->setOption(Ljava/lang/String;Z)Lcom/adcolony/sdk/AdColonyAppOptions;");
                    return option;
                }

                public static boolean safedk_AdColony_configure_a89e215689dac2bfd05409641f1d0596(Activity p0, String p1, String[] p2) {
                    com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Ljava/lang/String;[Ljava/lang/String;)Z");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Ljava/lang/String;[Ljava/lang/String;)Z");
                    boolean zConfigure = AdColony.configure(p0, p1, p2);
                    startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Ljava/lang/String;[Ljava/lang/String;)Z");
                    return zConfigure;
                }

                public static boolean safedk_AdColony_configure_edad8ba4beed72454160e23cf2ce4dca(Activity p0, AdColonyAppOptions p1, String p2, String[] p3) {
                    com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Lcom/adcolony/sdk/AdColonyAppOptions;Ljava/lang/String;[Ljava/lang/String;)Z");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Lcom/adcolony/sdk/AdColonyAppOptions;Ljava/lang/String;[Ljava/lang/String;)Z");
                    boolean zConfigure = AdColony.configure(p0, p1, p2, p3);
                    startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->configure(Landroid/app/Activity;Lcom/adcolony/sdk/AdColonyAppOptions;Ljava/lang/String;[Ljava/lang/String;)Z");
                    return zConfigure;
                }

                public static boolean safedk_AdColony_requestInterstitial_b087ef50362f6276d8c451a09f009652(String p0, AdColonyInterstitialListener p1) {
                    com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->requestInterstitial(Ljava/lang/String;Lcom/adcolony/sdk/AdColonyInterstitialListener;)Z");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->requestInterstitial(Ljava/lang/String;Lcom/adcolony/sdk/AdColonyInterstitialListener;)Z");
                    boolean zRequestInterstitial = AdColony.requestInterstitial(p0, p1);
                    startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->requestInterstitial(Ljava/lang/String;Lcom/adcolony/sdk/AdColonyInterstitialListener;)Z");
                    return zRequestInterstitial;
                }

                @Override // java.lang.Runnable
                public void run() {
                    as.a.debug("AdColony configure " + as.this.e + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + as.this.d);
                    if (!as.j) {
                        boolean unused = as.j = true;
                        safedk_AdColony_configure_a89e215689dac2bfd05409641f1d0596(activity, as.this.e, new String[]{as.this.f});
                    }
                    if (as.this.h) {
                        AdColonyAppOptions options = safedk_AdColonyAppOptions_setOption_348985f4a39af0416906fa0284836057(safedk_AdColonyAppOptions_setOption_348985f4a39af0416906fa0284836057(safedk_AdColonyAppOptions_setOption_348985f4a39af0416906fa0284836057(safedk_AdColonyAppOptions_init_04aa3ac4e71131dfdc08e06bced7cf22(), "forget_device", !as.this.g), "disable_processing", !as.this.g), "disable_storage", !as.this.g);
                        safedk_AdColony_configure_edad8ba4beed72454160e23cf2ce4dca(activity, options, as.this.e, new String[]{as.this.d});
                    }
                    AdColonyInterstitialListener listener = new AdColonyInterstitialListener() { // from class: iqzone.as.1.1
                        @Override // com.adcolony.sdk.AdColonyInterstitialListener
                        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
                            as.a.debug("ADCOLONY AVAILABLE " + adColonyInterstitial);
                            as.this.l = adColonyInterstitial;
                        }

                        @Override // com.adcolony.sdk.AdColonyInterstitialListener
                        public void onRequestNotFilled(AdColonyZone zone) {
                            as.this.m = true;
                        }
                    };
                    safedk_AdColony_requestInterstitial_b087ef50362f6276d8c451a09f009652(as.this.d, listener);
                }
            });
        }
    }

    public void a() {
        safedk_AdColony_removeRewardListener_419824d9ad995456e1a1b624f9590858();
        f();
    }

    private void f() {
    }

    public boolean a(boolean realEvent) {
        return (this.l == null || this.m) ? false : true;
    }

    public boolean b() {
        return this.m;
    }

    public AdColonyInterstitial c() {
        return this.l;
    }
}
