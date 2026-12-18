package com.vungle.warren;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.presenter.AdvertisementPresenter;
import com.vungle.warren.presenter.LocalAdPresenter;
import com.vungle.warren.presenter.WebAdPresenter;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class AdvertisementPresenterFactory {
    private static final String EXTRA_ADVERTISEMENT = "ADV_FACTORY_ADVERTISEMENT";
    private static final String TAG = null;
    private Advertisement advertisement;
    private final Storage storage = Vungle._instance.storage;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/AdvertisementPresenterFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/AdvertisementPresenterFactory;-><clinit>()V");
            safedk_AdvertisementPresenterFactory_clinit_0c9d160e723d2c40d7de216d3cab1eee();
            startTimeStats.stopMeasure("Lcom/vungle/warren/AdvertisementPresenterFactory;-><clinit>()V");
        }
    }

    static void safedk_AdvertisementPresenterFactory_clinit_0c9d160e723d2c40d7de216d3cab1eee() {
        TAG = AdvertisementPresenterFactory.class.getSimpleName();
    }

    public AdvertisementPresenter getAdPresenter(String placementId, Bundle savedInstanceState, String userId) throws IllegalStateException, IllegalArgumentException {
        if (TextUtils.isEmpty(placementId)) {
            throw new IllegalArgumentException("Missing placementID! Cannot play advertisement.");
        }
        if (this.storage == null || !Vungle.isInitialized()) {
            throw new IllegalStateException("Vungle SDK is not initialized");
        }
        Placement placement = (Placement) this.storage.load(placementId, Placement.class);
        if (placement == null) {
            throw new IllegalArgumentException("No placement for ID " + placementId + " found. Please use a valid placement ID");
        }
        if (savedInstanceState == null) {
            this.advertisement = this.storage.findValidAdvertisementForPlacement(placementId);
        } else {
            String adId = savedInstanceState.getString(EXTRA_ADVERTISEMENT);
            if (!TextUtils.isEmpty(adId)) {
                this.advertisement = (Advertisement) this.storage.load(adId, Advertisement.class);
            }
        }
        if (!Vungle.canPlayAd(this.advertisement)) {
            Log.e(TAG, "Advertisement is null or assets are missing");
            return null;
        }
        File assetDir = this.storage.getAdvertisementAssetDirectory(this.advertisement.getId());
        if (!assetDir.isDirectory()) {
            throw new IllegalStateException("No asset directory for " + placementId + " exists!");
        }
        switch (this.advertisement.getAdType()) {
            case 0:
                return new LocalAdPresenter(this.advertisement, placement, this.storage, assetDir, userId);
            case 1:
                return new WebAdPresenter(this.advertisement, placement, this.storage, assetDir, userId);
            default:
                throw new IllegalArgumentException("No presenter available for ad type!");
        }
    }

    public void saveState(Bundle bundle) {
        bundle.putString(EXTRA_ADVERTISEMENT, this.advertisement == null ? null : this.advertisement.getId());
    }
}
