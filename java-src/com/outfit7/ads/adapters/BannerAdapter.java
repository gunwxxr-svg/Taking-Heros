package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.outfit7.ads.R;
import com.outfit7.ads.adapters.BaseAdapter.GridParams;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.Stopwatch;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BannerAdapter<T extends BaseAdapter.GridParams> extends BaseAdapter<T> {
    public static int SMART_BANNER_WIDTH = -1;
    private boolean isSmartBannerEnabled;
    private Stopwatch mStopwatch;

    public abstract View getView();

    public BannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.mStopwatch = new Stopwatch(getClass().getSimpleName());
        this.isSmartBannerEnabled = context.getResources().getBoolean(R.bool.isSmartBannerEnabled);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity, AdOpenCloseCallback adOpenCloseCallback) {
        super.show(activity, adOpenCloseCallback);
        this.mStopwatch.resume();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void hide() {
        super.hide();
        this.mStopwatch.pause();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void resetOperationCount() {
        super.resetOperationCount();
        this.mStopwatch.clear();
    }

    public long getShownTime() {
        long elapsedTimeMillis = this.mStopwatch.getElapsedTimeMillis();
        return elapsedTimeMillis;
    }

    public int getWidth() {
        return FetchService.ACTION_LOGGING;
    }

    public int getHeight() {
        return 50;
    }

    public boolean isTablet() {
        return false;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
    }

    public boolean isSmartBannerEnabled() {
        return this.isSmartBannerEnabled;
    }
}
