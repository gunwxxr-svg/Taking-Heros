package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.adapters.BaseAdapter.GridParams;
import com.outfit7.ads.interfaces.O7AdType;

/* JADX INFO: loaded from: classes4.dex */
public class FloaterAdapter<T extends BaseAdapter.GridParams> extends BaseAdapter<T> {
    private long mLoadStartedTime;
    private int mPositionInWaterfall;
    private long mShownTime;

    public FloaterAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return null;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    protected T newGridParams() {
        return null;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
    }

    public void markPositionInWaterfall(int positionInWaterfall) {
        this.mPositionInWaterfall = positionInWaterfall;
    }

    public int getPositionInWaterfall() {
        return this.mPositionInWaterfall;
    }

    public long getLoadStartedTime() {
        return this.mLoadStartedTime;
    }

    public void setLoadStartedTime(long mLoadStartedTime) {
        this.mLoadStartedTime = mLoadStartedTime;
    }

    public long getShownTime() {
        return this.mShownTime;
    }

    public void setShownTime(long mShownTime) {
        this.mShownTime = mShownTime;
    }
}
