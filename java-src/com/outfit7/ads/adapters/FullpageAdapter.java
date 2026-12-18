package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.adapters.BaseAdapter.GridParams;
import com.outfit7.ads.interfaces.O7AdType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FullpageAdapter<T extends BaseAdapter.GridParams> extends BaseAdapter<T> {
    public FullpageAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity, AdOpenCloseCallback adOpenCloseCallback) {
        super.show(activity, adOpenCloseCallback);
    }
}
