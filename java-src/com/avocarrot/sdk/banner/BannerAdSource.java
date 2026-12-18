package com.avocarrot.sdk.banner;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.avocarrot.sdk.base.LifecycleAdSource;
import com.avocarrot.sdk.base.cache.AdCache;

/* JADX INFO: loaded from: classes3.dex */
class BannerAdSource extends LifecycleAdSource<BannerAd, BannerAdAdSourceWrapper> {
    BannerAdSource(@NonNull AdCache<String, BannerAdAdSourceWrapper> adCache) {
        super(adCache);
    }

    @Nullable
    public synchronized BannerAdAdSourceWrapper put(@NonNull BannerAdAdSourceWrapper ad) {
        return (BannerAdAdSourceWrapper) super.put(ad);
    }

    @Nullable
    /* JADX INFO: renamed from: remove, reason: merged with bridge method [inline-methods] */
    public synchronized BannerAdAdSourceWrapper m11remove(@NonNull String adUnitId) {
        return (BannerAdAdSourceWrapper) super.remove(adUnitId);
    }
}
