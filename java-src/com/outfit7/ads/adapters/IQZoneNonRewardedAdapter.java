package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.IQzoneInterstitialAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes4.dex */
public class IQZoneNonRewardedAdapter extends FullpageAdapter<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IQZoneNonRewardedAdapter.class);
    private IQzoneInterstitialAdManager mIqzoneInterstitial;

    public static IQzoneInterstitialAdManager safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(Context p0, String p1, AdEventsListener p2) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        IQzoneInterstitialAdManager iQzoneInterstitialAdManager = new IQzoneInterstitialAdManager(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        return iQzoneInterstitialAdManager;
    }

    public static void safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
            p0.loadInterstitial();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(IQzoneInterstitialAdManager p0, Activity p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
            p0.onAttached(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
            p0.showInterstitial();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
        }
    }

    public IQZoneNonRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        Logger.debug(TAG, "setup()");
        IQZoneManager.updateGDPR(this);
        this.mIqzoneInterstitial = safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(activity.getApplicationContext(), getId(isTestMode()), this);
        safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(this.mIqzoneInterstitial, activity);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        IQZoneManager.updateGDPR(this);
        safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(this.mIqzoneInterstitial);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(this.mIqzoneInterstitial);
        super.onAdShowSuccess();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getId(boolean isTestMode) {
        return isTestMode ? "dUhiaTY2eitlcmx1Nk9UVHZJOFJPRW4relpxN1ordGIxVDhySWIyYlZHeUtSVXFI" : ((GridParams) getGridParams()).placement;
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        Logger.debug(TAG, "adLoaded()");
        super.onAdLoadSuccess();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        Logger.debug(TAG, "adImpression()");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        Logger.debug(TAG, "adFailedToLoad()");
        super.onAdLoadFailed(O7LoadStatus.NO_FILL);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        Logger.debug(TAG, "videoStarted()");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean b) {
        Logger.debug(TAG, "videoCompleted()");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        Logger.debug(TAG, "adDismissed()");
        super.onAdClosed(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams() {
        }

        public GridParams(String placement) {
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
