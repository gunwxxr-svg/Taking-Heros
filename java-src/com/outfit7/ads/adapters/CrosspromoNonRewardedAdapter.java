package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.promo.news.NewsProvider;
import com.outfit7.promo.news.OnNewsProvider;

/* JADX INFO: loaded from: classes2.dex */
public class CrosspromoNonRewardedAdapter extends FullpageAdapter<GridParams> implements OnNewsProvider {
    private static final String TAG = Logger.createTag(CrosspromoNonRewardedAdapter.class);

    public CrosspromoNonRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        NewsProvider.init(context, this, GridManager.getBigQueryTracker());
    }

    @Override // com.outfit7.promo.news.OnNewsProvider
    public void onShowFailed() {
        Logger.debug(TAG, "onShowFailed");
        super.onAdShowFail();
    }

    @Override // com.outfit7.promo.news.OnNewsProvider
    public void onLoadFailed() {
        Logger.debug(TAG, "adFailedToLoad");
        super.onAdLoadFailed(O7LoadStatus.OTHER);
    }

    @Override // com.outfit7.promo.news.OnNewsProvider
    public void onReadyToShow(boolean b) {
        Logger.debug(TAG, "onReadyToShow");
        if (b) {
            super.onAdLoadSuccess();
        }
        super.onAdLoadFailed(O7LoadStatus.OTHER);
    }

    @Override // com.outfit7.promo.news.OnNewsProvider
    public void onWillClose() {
        Logger.debug(TAG, "onWillClose");
        super.onAdClosed(false);
        softResume();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter, com.outfit7.promo.news.OnNewsProvider
    public void onAdShowSuccess() {
        Logger.debug(TAG, "onAdShowSuccess()");
        super.onAdShowSuccess();
        softPause();
    }

    @Override // com.outfit7.promo.news.OnNewsProvider
    public void onNewsClick() {
        Logger.debug("onAdShowSuccess()");
        super.onAdClicked();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        NewsProvider.fetch();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        NewsProvider.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams() {
            this.placement = "o7promo";
        }

        public GridParams(String placement) {
            this.placement = "o7promo";
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }
}
