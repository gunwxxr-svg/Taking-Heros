package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.v4.util.SparseArrayCompat;
import com.avocarrot.sdk.nativead.NativeAdImpl;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class UnusedAdsFilter {
    private UnusedAdsFilter() {
    }

    @NonNull
    static Set<NativeAdImpl> filter(@NonNull Set<NativeAdImpl> nativeAds, @NonNull SparseArrayCompat<NativeAdImpl> placedPositions) {
        Set<NativeAdImpl> ads = new HashSet<>();
        for (NativeAdImpl nativeAd : nativeAds) {
            if (placedPositions.indexOfValue(nativeAd) == -1) {
                ads.add(nativeAd);
            }
        }
        return Collections.unmodifiableSet(ads);
    }
}
