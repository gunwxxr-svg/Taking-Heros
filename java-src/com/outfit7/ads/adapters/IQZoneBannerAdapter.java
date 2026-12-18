package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.IQzoneBannerView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes.dex */
public class IQZoneBannerAdapter extends BannerAdapter<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IQZoneBannerAdapter.class);
    private IQzoneBannerView adView;

    public static void safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(IQzoneBannerView p0, String p1, int p2, AdEventsListener p3) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
            p0.loadAd(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
        }
    }

    public static void safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(IQzoneBannerView p0, Activity p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
            p0.onAttached(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public IQZoneBannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BannerAdapter
    public View getView() {
        return this.adView;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        Logger.debug(TAG, "setup()");
        IQZoneManager.updateGDPR(this);
        this.adView = new IQzoneBannerView(activity);
        safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(this.adView, activity);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        IQZoneManager.updateGDPR(this);
        safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(this.adView, getId(isTestMode()), 0, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getId(boolean isTestMode) {
        return isTestMode ? "M3krZzFMamVGVXdTWUVaclNoSmt1UWxuYVppMm1oQVlqUStHYWZJeW5uQTU5ZDJW" : ((GridParams) getGridParams()).placement;
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        Logger.debug(TAG, "adLoaded");
        super.onAdLoadSuccess();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        Logger.debug(TAG, "adImpression");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        Logger.debug(TAG, "adFailedToLoad");
        super.onAdLoadFailed(O7LoadStatus.NO_FILL);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        Logger.debug(TAG, "videoStarted");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean b) {
        Logger.debug(TAG, "videoCompleted, b=%s", (Object) Boolean.valueOf(b));
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        Logger.debug(TAG, "adDismissed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams(String placement) {
            this.placement = placement;
        }

        public GridParams() {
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
