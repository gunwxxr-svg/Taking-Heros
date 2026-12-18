package iqzone;

import android.app.Activity;
import android.content.Context;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.appnext.appnextsdk.API.AppnextAd;
import com.appnext.appnextsdk.API.AppnextAdRequest;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppNextSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class bi {
    private static final Logger a = null;
    private final Context b;
    private final String c;
    private final Map<String, String> d;
    private final String e;
    private bj.a f = new bj.a() { // from class: iqzone.bi.1
    };
    private boolean g;
    private AppnextAd h;
    private AppnextAPI i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bi;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bi;-><clinit>()V");
            safedk_bi_clinit_7bc1202c1f8e290000a96d342a55c0b9();
            startTimeStats.stopMeasure("Liqzone/bi;-><clinit>()V");
        }
    }

    public static void safedk_AppnextAPI_finish_a7aa602b7ca0db906efc5cd910c95790(AppnextAPI p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->finish()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->finish()V");
            p0.finish();
            startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->finish()V");
        }
    }

    public static AppnextAPI safedk_AppnextAPI_init_093d2477cd07c5f77bc52dd00581aaff(Context p0, String p1) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        AppnextAPI appnextAPI = new AppnextAPI(p0, p1);
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return appnextAPI;
    }

    public static void safedk_AppnextAPI_loadAds_01c0be4dc70d4ed1d3d6fdd77a7b140f(AppnextAPI p0, AppnextAdRequest p1) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->loadAds(Lcom/appnext/appnextsdk/API/AppnextAdRequest;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->loadAds(Lcom/appnext/appnextsdk/API/AppnextAdRequest;)V");
            p0.loadAds(p1);
            startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->loadAds(Lcom/appnext/appnextsdk/API/AppnextAdRequest;)V");
        }
    }

    public static void safedk_AppnextAPI_setAdListener_b55f5a83aa62915dc954edb337599d34(AppnextAPI p0, AppnextAPI.AppnextAdListener p1) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->setAdListener(Lcom/appnext/appnextsdk/API/AppnextAPI$AppnextAdListener;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->setAdListener(Lcom/appnext/appnextsdk/API/AppnextAPI$AppnextAdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->setAdListener(Lcom/appnext/appnextsdk/API/AppnextAPI$AppnextAdListener;)V");
        }
    }

    public static void safedk_AppnextAPI_setCreativeType_b1fb91da21d169fad5320b2d924aa800(AppnextAPI p0, String p1) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->setCreativeType(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->setCreativeType(Ljava/lang/String;)V");
            p0.setCreativeType(p1);
            startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->setCreativeType(Ljava/lang/String;)V");
        }
    }

    public static AppnextAdRequest safedk_AppnextAdRequest_init_4fe414005555bfa0195362c5ece99cc2() {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAdRequest;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAdRequest;-><init>()V");
        AppnextAdRequest appnextAdRequest = new AppnextAdRequest();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAdRequest;-><init>()V");
        return appnextAdRequest;
    }

    static void safedk_bi_clinit_7bc1202c1f8e290000a96d342a55c0b9() {
        a = LoggerFactory.getLogger(bi.class);
    }

    public bi(Context context, String appID, String adType, Map<String, String> properties) {
        this.d = properties;
        this.e = adType;
        this.b = context;
        this.c = appID;
    }

    public void a(Activity activity) {
        if (activity != null && this.c != null && this.i == null) {
            this.i = safedk_AppnextAPI_init_093d2477cd07c5f77bc52dd00581aaff(activity, this.c);
            safedk_AppnextAPI_setAdListener_b55f5a83aa62915dc954edb337599d34(this.i, new AppnextAPI.AppnextAdListener() { // from class: iqzone.bi.2
                @Override // com.appnext.appnextsdk.API.AppnextAPI.AppnextAdListener
                public void onError(String error) {
                    bi.a.debug("appnext ad failed " + error);
                    bi.this.g = true;
                }

                @Override // com.appnext.appnextsdk.API.AppnextAPI.AppnextAdListener
                public void onAdsLoaded(ArrayList<AppnextAd> ads) {
                    bi.a.debug("appnext ad loaded " + ads.size());
                    if (ads.size() <= 0) {
                        bi.this.g = true;
                    } else {
                        AppnextAd ad = ads.get(0);
                        bi.this.h = ad;
                    }
                }
            });
            a.debug("appnext loading");
            safedk_AppnextAPI_setCreativeType_b1fb91da21d169fad5320b2d924aa800(this.i, this.e);
            safedk_AppnextAPI_loadAds_01c0be4dc70d4ed1d3d6fdd77a7b140f(this.i, safedk_AppnextAdRequest_init_4fe414005555bfa0195362c5ece99cc2());
            return;
        }
        if (activity == null && this.i != null) {
            a.debug("finish api");
            safedk_AppnextAPI_finish_a7aa602b7ca0db906efc5cd910c95790(this.i);
            this.i = null;
        }
    }

    public boolean a() {
        return this.h != null;
    }

    public boolean b() {
        return this.g;
    }

    public AppnextAd c() {
        return this.h;
    }

    public AppnextAPI d() {
        return this.i;
    }
}
