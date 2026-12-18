package com.avocarrot.sdk.nativead;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.avocarrot.sdk.base.AdSource;
import com.avocarrot.sdk.base.cache.AdCache;

/* JADX INFO: loaded from: classes5.dex */
class NativeAdSource extends AdSource<NativeAd, NativeAdAdSourceWrapper> {
    protected NativeAdSource(@NonNull AdCache<String, NativeAdAdSourceWrapper> adCache) {
        super(adCache);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public synchronized NativeAdAdSourceWrapper put(@NonNull NativeAdAdSourceWrapper ad) {
        return (NativeAdAdSourceWrapper) super.put(ad);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public synchronized NativeAdAdSourceWrapper remove(@NonNull String adUnitId) {
        return (NativeAdAdSourceWrapper) super.remove(adUnitId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRemove(@NonNull NativeAd ad) {
    }
}
