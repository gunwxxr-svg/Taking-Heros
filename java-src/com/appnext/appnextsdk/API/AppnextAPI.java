package com.appnext.appnextsdk.API;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.appnext.core.AbstractC0332r;
import com.appnext.core.Ad;
import com.appnext.core.AdsService;
import com.appnext.core.AppnextError;
import com.appnext.core.ResultActivity;
import com.appnext.core.e;
import com.appnext.core.g;
import com.mopub.common.Constants;
import com.my.target.az;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextCameraBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SetJavaScriptEnabled", "NewApi"})
public class AppnextAPI {
    public static final String TYPE_MANAGED = "managed";
    public static final String TYPE_STATIC = "static";
    public static final String TYPE_VIDEO = "video";
    private static HashMap<String, a> pv;
    private Ad ad;
    private volatile ArrayList<AppnextAd> adList;
    private AppnextAdListener adListener;
    private OnAdOpened adOpenedListener;
    private e click;
    private Context context;
    private DownloadReceiver mDownloadReceiver;
    private Messenger mMessenger;
    private AppnextAd clickedAd = null;
    private final ArrayList<AppnextAd> pviewList = new ArrayList<>();
    private int pvLoadingState = 0;
    private String creativeType = TYPE_MANAGED;
    private ServiceConnection mConnection = new ServiceConnection() { // from class: com.appnext.appnextsdk.API.AppnextAPI.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AppnextAPI.this.mMessenger = new Messenger(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AppnextAPI.this.mMessenger = null;
        }
    };

    /* JADX INFO: loaded from: classes4.dex */
    public interface AppnextAdListener {
        void onAdsLoaded(ArrayList<AppnextAd> arrayList);

        void onError(String str);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnAdOpened {
        void onError(String str);

        void storeOpened();
    }

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/appnextsdk/API/AppnextAPI;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;-><clinit>()V");
            safedk_AppnextAPI_clinit_9cafea4616e19cc36127be4257e7549c();
            startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;-><clinit>()V");
        }
    }

    public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.appnext");
        AppNextCameraBridge.activityStartActivity(p0, p1);
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_AppnextAPI_clinit_9cafea4616e19cc36127be4257e7549c() {
        CookieHandler.setDefault(new CookieManager());
        pv = new HashMap<>();
    }

    public AppnextAPI(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        if (str.contains("<") || str.contains(">")) {
            throw new IllegalArgumentException("Check your placementID.");
        }
        this.context = context.getApplicationContext();
        this.ad = createAd(this.context, str);
        this.click = e.s(this.context);
        com.appnext.appnextsdk.API.c.aD().a(new AbstractC0332r.a() { // from class: com.appnext.appnextsdk.API.AppnextAPI.2
            @Override // com.appnext.core.AbstractC0332r.a
            public void a(HashMap<String, Object> map) {
                com.appnext.appnextsdk.API.a.ay().c(Integer.parseInt(com.appnext.appnextsdk.API.c.aD().get("capRange")));
            }

            @Override // com.appnext.core.AbstractC0332r.a
            public void error(String str2) {
                com.appnext.appnextsdk.API.a.ay().c(Integer.parseInt(com.appnext.appnextsdk.API.c.aD().get("capRange")));
            }
        });
    }

    protected void finalize() throws Throwable {
        try {
            finish();
        } catch (Throwable th) {
        }
        super.finalize();
    }

    protected Ad createAd(Context context, String str) {
        return new Native(context, str);
    }

    public void finish() {
        destroy();
    }

    public void destroy() {
        try {
            this.context.unbindService(this.mConnection);
            this.mMessenger = null;
            this.mConnection = null;
        } catch (Throwable th) {
        }
        try {
            this.context = null;
            this.pviewList.clear();
            this.click = null;
            this.mDownloadReceiver = null;
            this.clickedAd = null;
            this.adOpenedListener = null;
            this.adListener = null;
        } catch (Throwable th2) {
        }
    }

    @SuppressLint({"NewApi"})
    public void loadAds(final AppnextAdRequest appnextAdRequest) {
        if (this.adListener == null) {
            throw new IllegalArgumentException("You must set ad listener before loading an ad.");
        }
        if (appnextAdRequest == null) {
            throw new IllegalArgumentException("AppnextAdRequest cannot be null.");
        }
        this.ad.setPostback(appnextAdRequest.getPostback());
        this.ad.setCategories(appnextAdRequest.getCategory());
        ((Native) this.ad).setCount(appnextAdRequest.getCount());
        com.appnext.appnextsdk.API.b.aC().a(this.context, this.ad, this.ad.getPlacementID(), new com.appnext.core.c.a() { // from class: com.appnext.appnextsdk.API.AppnextAPI.3
            /* JADX WARN: Code duplicated, block: B:19:0x006b  */
            /* JADX WARN: Code duplicated, block: B:21:0x0077  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.appnext.core.c.a
            public <T> void a(T t) {
                ArrayList<com.appnext.core.AppnextAd> arrayList = (ArrayList) t;
                AppnextAPI.this.adList = new ArrayList();
                if (arrayList == null) {
                    if (AppnextAPI.this.adListener != null) {
                        AppnextAPI.this.adListener.onError(AppnextError.NO_ADS);
                        return;
                    }
                    return;
                }
                for (com.appnext.core.AppnextAd appnextAd : arrayList) {
                    AppnextAd appnextAd2 = new AppnextAd(appnextAd);
                    switch (AppnextAPI.this.getCreativeType()) {
                        case "static":
                            if (!appnextAd.getWideImageURL().equals("")) {
                                AppnextAPI.this.adList.add(appnextAd2);
                                break;
                            }
                            break;
                        case "video":
                            if (AppnextAPI.this.hasVideo(appnextAd2)) {
                                AppnextAPI.this.adList.add(appnextAd2);
                                break;
                            }
                            break;
                        default:
                            AppnextAPI.this.adList.add(appnextAd2);
                            break;
                    }
                    if (AppnextAPI.this.adList.size() == appnextAdRequest.getCount()) {
                        if (AppnextAPI.this.adListener != null) {
                            if (AppnextAPI.this.adList.size() > 0) {
                                AppnextAPI.this.adListener.onAdsLoaded(AppnextAPI.this.adList);
                            } else {
                                AppnextAPI.this.adListener.onError(AppnextError.NO_ADS);
                            }
                        }
                    }
                }
                if (AppnextAPI.this.adListener != null) {
                    if (AppnextAPI.this.adList.size() > 0) {
                        AppnextAPI.this.adListener.onAdsLoaded(AppnextAPI.this.adList);
                    } else {
                        AppnextAPI.this.adListener.onError(AppnextError.NO_ADS);
                    }
                }
            }

            @Override // com.appnext.core.c.a
            public void error(String str) {
                if (AppnextAPI.this.adListener != null) {
                    AppnextAPI.this.adListener.onError(str);
                }
            }
        }, appnextAdRequest);
    }

    public void setAdListener(AppnextAdListener appnextAdListener) {
        this.adListener = appnextAdListener;
    }

    public void setOnAdOpenedListener(OnAdOpened onAdOpened) {
        this.adOpenedListener = onAdOpened;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openMarket(String str) {
        openMarket(str, null);
    }

    private void openMarket(String str, String str2) {
        if (this.context != null && this.clickedAd != null) {
            if (!g.h(this.context, this.clickedAd.getAdPackage())) {
                try {
                    if (this.clickedAd != null && !str.contains(this.clickedAd.getAdPackage()) && !str.startsWith(Constants.HTTP)) {
                        AppNextThreadBridge.asyncTaskExecuteOnExecutor(new c(), AsyncTask.THREAD_POOL_EXECUTOR, "", this.clickedAd.getBannerID(), this.clickedAd.getPlacementID(), str, "SetROpenV1");
                    }
                } catch (Throwable th) {
                }
                if (this.context == null) {
                    if (this.adListener != null) {
                        this.adListener.onError("context cannot be null");
                        return;
                    }
                    return;
                }
                Intent intent = new Intent(this.context, (Class<?>) AdsService.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "package", this.clickedAd.getAdPackage());
                if (str2 == null) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, TapjoyConstants.TJC_GUID, g.p("admin.appnext.com", "applink"));
                } else {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, TapjoyConstants.TJC_GUID, str2);
                }
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "bannerid", this.clickedAd.getBannerID());
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "placementid", this.clickedAd.getPlacementID());
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "zone", this.clickedAd.getZoneID());
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "added_info", AdsService.ADD_PACK);
                if (this.mDownloadReceiver == null) {
                    this.mDownloadReceiver = new DownloadReceiver(null);
                }
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "receiver", this.mDownloadReceiver);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "vid", this.ad.getVID());
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "tid", this.ad.getTID());
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "auid", this.ad.getAUID());
                safedk_Context_bindService_ee8273f64819172bf9413c425be38921(this.context, intent, this.mConnection, 1);
                try {
                    Message messageObtain = Message.obtain(null, AdsService.ADD_PACK, 0, 0);
                    messageObtain.setData(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent));
                    this.mMessenger.send(messageObtain);
                } catch (Throwable th2) {
                    safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(this.context, intent);
                }
                Intent intent2 = new Intent("android.intent.action.VIEW");
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent2, Uri.parse(str));
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent2);
                    storeOpened();
                    return;
                } catch (Throwable th3) {
                    storeError(AppnextError.NO_MARKET);
                    return;
                }
            }
            if (str.startsWith("market://")) {
                try {
                    Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(this.clickedAd.getAdPackage());
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(launchIntentForPackage, 268435456);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, launchIntentForPackage);
                    return;
                } catch (Throwable th4) {
                    g.a(this.ad.getTID(), this.ad.getVID(), this.ad.getAUID(), this.ad.getPlacementID(), str, "cannot_open_installed_app", "native_ads", this.clickedAd.getBannerID(), this.clickedAd.getCampaignID());
                    return;
                }
            }
            Intent intent3 = new Intent("android.intent.action.VIEW");
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, Uri.parse(str));
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent3, 268435456);
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent3);
            } catch (Throwable th5) {
                g.a(this.ad.getTID(), this.ad.getVID(), this.ad.getAUID(), this.ad.getPlacementID(), str, "cannot_open_deeplink", "native_ads", this.clickedAd.getBannerID(), this.clickedAd.getCampaignID());
            }
        }
    }

    public void privacyClicked(AppnextAd appnextAd) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.appnext.com/privacy_policy/index.html?z=" + new Random().nextInt(10) + appnextAd.getZoneID() + new Random().nextInt(10)));
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
        } catch (Throwable th) {
        }
    }

    public void adClicked(final AppnextAd appnextAd) {
        if (appnextAd != null && this.context != null) {
            try {
                this.clickedAd = appnextAd;
                if (pv.containsKey(appnextAd.getAppURL())) {
                    AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.appnextsdk.API.AppnextAPI.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                g.a("https://admin.appnext.com/AdminService.asmx/SetRL?guid=" + ((a) AppnextAPI.pv.get(appnextAd.getAppURL())).guid + "&bid=" + appnextAd.getBannerID() + "&zid=" + appnextAd.getZoneID() + "&pid=" + appnextAd.getPlacementID(), (HashMap<String, String>) null);
                            } catch (Throwable th) {
                                g.c(th);
                            }
                        }
                    }));
                    openMarket(pv.get(appnextAd.getAppURL()).fi, pv.get(appnextAd.getAppURL()).guid);
                    pv.remove(appnextAd.getAppURL());
                    return;
                }
                String str = appnextAd.getAppURL() + "&device=" + g.da();
                g.X("click url " + str);
                switch (appnextAd.getWebview()) {
                    case "1":
                        Intent intent = new Intent(this.context, (Class<?>) ResultActivity.class);
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "url", str);
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "title", appnextAd.getAdTitle());
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
                        storeOpened();
                        break;
                    case "2":
                        try {
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent2, Uri.parse(str));
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                            try {
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent2);
                                storeOpened();
                                break;
                            } catch (Throwable th) {
                                storeError(AppnextError.NO_MARKET);
                            }
                            break;
                        } catch (Throwable th2) {
                            return;
                        }
                        break;
                    case "0":
                    default:
                        this.click.a(appnextAd.getAppURL() + "&device=" + g.da(), appnextAd.getBannerID(), new e.a() { // from class: com.appnext.appnextsdk.API.AppnextAPI.5
                            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                if (p1 == null) {
                                    return;
                                }
                                BrandSafetyUtils.detectAdClick(p1, "com.appnext");
                                AppNextCameraBridge.activityStartActivity(p0, p1);
                            }

                            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                            }

                            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                            }

                            @Override // com.appnext.core.e.a
                            public void onMarket(String str2) {
                                AppnextAPI.this.openMarket(str2);
                            }

                            @Override // com.appnext.core.e.a
                            public void error(String str2) {
                                try {
                                    AppNextThreadBridge.asyncTaskExecuteOnExecutor(new c(), AsyncTask.THREAD_POOL_EXECUTOR, g.p("admin.appnext.com", "applink"), AppnextAPI.this.clickedAd.getBannerID(), appnextAd.getPlacementID(), str2, "SetDOpenV1");
                                } catch (Throwable th3) {
                                }
                                if (Boolean.parseBoolean(com.appnext.appnextsdk.API.c.aD().get("urlApp_protection"))) {
                                    try {
                                        Intent intent3 = new Intent("android.intent.action.VIEW");
                                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, Uri.parse("market://details?id=" + AppnextAPI.this.clickedAd.getAdPackage()));
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent3, 268435456);
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AppnextAPI.this.context, intent3);
                                        AppnextAPI.this.storeOpened();
                                        return;
                                    } catch (Throwable th4) {
                                        AppnextAPI.this.storeError(AppnextError.NO_MARKET);
                                        return;
                                    }
                                }
                                if (str2 == null) {
                                    AppnextAPI.this.storeError(AppnextError.INTERNAL_ERROR);
                                    return;
                                }
                                Intent intent4 = new Intent("android.intent.action.VIEW");
                                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent4, Uri.parse(str2));
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent4, 268435456);
                                try {
                                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AppnextAPI.this.context, intent4);
                                    AppnextAPI.this.storeOpened();
                                } catch (Throwable th5) {
                                    AppnextAPI.this.storeError(AppnextError.NO_MARKET);
                                }
                            }
                        }, Long.parseLong(com.appnext.appnextsdk.API.c.aD().get("resolve_timeout")) * 1000);
                        break;
                }
            } catch (Throwable th3) {
            }
        }
    }

    public void adImpression(AppnextAd appnextAd) {
        try {
            this.click.e(appnextAd);
            com.appnext.appnextsdk.API.b.aC().W(appnextAd.getBannerID());
            if (com.appnext.appnextsdk.API.c.aD().get("postview_location").equals("impression_pv")) {
                postview(appnextAd);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @SuppressLint({"ParcelCreator"})
    private class DownloadReceiver extends ResultReceiver {
        public DownloadReceiver(Handler handler) {
            super(handler);
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
            if (i == 8346) {
                try {
                    AppnextAPI.this.serverNotify(bundle.getString(TapjoyConstants.TJC_GUID), bundle.getString("bannerid"), bundle.getString("placementid"), AppnextAPI.this.ad.getVID());
                } catch (Throwable th) {
                    g.c(th);
                }
            }
        }
    }

    protected void serverNotify(String str, String str2, String str3, String str4) {
        AppNextThreadBridge.asyncTaskExecuteOnExecutor(new b(), AsyncTask.THREAD_POOL_EXECUTOR, str, str2, str3, str4);
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected class b extends AsyncTask<String, Void, Void> {
        protected b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            HashMap map = new HashMap();
            map.put(TapjoyConstants.TJC_GUID, strArr[0]);
            map.put("zone", "");
            map.put("adsID", AppnextAPI.this.getAdsID());
            map.put("isApk", "0");
            map.put("bannerid", strArr[1]);
            map.put("placementid", strArr[2]);
            map.put("vid", strArr[3]);
            try {
                g.X("set open " + g.a("https://admin.appnext.com/AdminService.asmx/SetOpenV1", (HashMap<String, String>) map));
                return null;
            } catch (Throwable th) {
                g.c(th);
                return null;
            }
        }
    }

    public void setParams(String str, String str2) {
        com.appnext.appnextsdk.API.c.aD().b(str, str2);
    }

    protected synchronized String getAdsID() {
        return g.u(this.context);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class c extends AsyncTask<String, Void, Void> {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            try {
                HashMap map = new HashMap();
                map.put(TapjoyConstants.TJC_GUID, strArr[0]);
                map.put(az.b.eg, strArr[1]);
                map.put("placementId", strArr[2]);
                map.put("vid", AppnextAPI.this.ad.getTID());
                map.put("url", strArr[3]);
                g.a("https://admin.appnext.com/AdminService.asmx/" + strArr[4], (HashMap<String, String>) map);
                return null;
            } catch (Throwable th) {
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class a {
        String fi;
        String guid;

        private a() {
            this.fi = "";
            this.guid = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postview(AppnextAd appnextAd) {
        if (appnextAd != null && !pv.containsKey(appnextAd.getAppURL())) {
            this.pviewList.add(appnextAd);
        }
        if (this.pviewList.size() >= 1 && this.pvLoadingState == 0) {
            this.pvLoadingState = 1;
            g.X("pview load " + this.pviewList.get(0).getAdTitle());
            this.click.a(this.pviewList.get(0).getAppURL() + "&device=" + g.da() + "&ox=0", this.pviewList.get(0).getBannerID(), new e.a() { // from class: com.appnext.appnextsdk.API.AppnextAPI.6
                @Override // com.appnext.core.e.a
                public void onMarket(String str) {
                    if (AppnextAPI.this.pviewList.size() != 0) {
                        g.X("pview loaded " + ((AppnextAd) AppnextAPI.this.pviewList.get(0)).getAdTitle());
                        a aVar = new a();
                        aVar.guid = g.p("admin.appnext.com", "applink");
                        aVar.fi = str;
                        AppnextAPI.pv.put(((AppnextAd) AppnextAPI.this.pviewList.get(0)).getAppURL(), aVar);
                        AppnextAPI.this.pvLoadingState = 0;
                        AppnextAPI.this.pviewList.remove(0);
                        AppnextAPI.this.postview(null);
                    }
                }

                @Override // com.appnext.core.e.a
                public void error(String str) {
                    if (AppnextAPI.this.pviewList.size() != 0) {
                        g.X("pview loading error " + ((AppnextAd) AppnextAPI.this.pviewList.get(0)).getAdTitle());
                        AppnextAPI.this.pvLoadingState = 0;
                        AppnextAPI.this.pviewList.remove(0);
                        AppnextAPI.this.postview(null);
                    }
                }
            });
        }
    }

    @Deprecated
    public void videoWatched(AppnextAd appnextAd) {
        videoStarted(appnextAd);
    }

    public void videoStarted(AppnextAd appnextAd) {
        try {
            g.a(this.ad.getTID(), this.ad.getVID(), this.ad.getAUID(), appnextAd.getPlacementID(), "", "play_video", "native_ads", appnextAd.getBannerID(), appnextAd.getCampaignID());
            if (com.appnext.appnextsdk.API.c.aD().get("postview_location").equals("play_video_pv")) {
                postview(appnextAd);
            }
        } catch (Throwable th) {
        }
    }

    public void videoEnded(AppnextAd appnextAd) {
        try {
            g.a(this.ad.getTID(), this.ad.getVID(), this.ad.getAUID(), appnextAd.getPlacementID(), "", "video_ended", "native_ads", appnextAd.getBannerID(), appnextAd.getCampaignID());
        } catch (Throwable th) {
        }
    }

    public String getTID() {
        return this.ad.getTID();
    }

    public String getVID() {
        return this.ad.getVID();
    }

    public void setCreativeType(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Wrong creative type");
        }
        if (str.equals(TYPE_MANAGED) || str.equals(TYPE_STATIC) || str.equals("video")) {
            this.creativeType = str;
            return;
        }
        throw new IllegalArgumentException("Wrong creative type");
    }

    public String getCreativeType() {
        return this.creativeType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasVideo(AppnextAd appnextAd) {
        return (appnextAd.getVideoUrl().equals("") && appnextAd.getVideoUrlHigh().equals("") && appnextAd.getVideoUrl30Sec().equals("") && appnextAd.getVideoUrlHigh30Sec().equals("")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeOpened() {
        new Handler().post(new Runnable() { // from class: com.appnext.appnextsdk.API.AppnextAPI.7
            @Override // java.lang.Runnable
            public void run() {
                if (AppnextAPI.this.adOpenedListener != null) {
                    AppnextAPI.this.adOpenedListener.storeOpened();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeError(final String str) {
        new Handler().post(new Runnable() { // from class: com.appnext.appnextsdk.API.AppnextAPI.8
            @Override // java.lang.Runnable
            public void run() {
                if (AppnextAPI.this.adOpenedListener != null) {
                    AppnextAPI.this.adOpenedListener.onError(str);
                }
            }
        });
    }
}
