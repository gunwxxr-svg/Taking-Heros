package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import android.support.v4.util.SparseArrayCompat;
import com.avocarrot.sdk.nativead.NativeAdImpl;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class InvisibleAdsFilter {
    private InvisibleAdsFilter() {
    }

    @NonNull
    static Map<NativeAdImpl, Long> filter(@NonNull Map<NativeAdImpl, Long> nativeAds, @NonNull SparseArrayCompat<NativeAdImpl> placedPositions, @NonNull VisibleRange visibleRange) {
        return Collections.unmodifiableMap(filter(nativeAds, getSkippedAds(placedPositions, visibleRange)));
    }

    @NonNull
    static HashMap<NativeAdImpl, Long> filter(@NonNull Map<NativeAdImpl, Long> nativeAds, @NonNull Set<NativeAdImpl> skippedAds) {
        HashMap<NativeAdImpl, Long> ads = new HashMap<>();
        for (Map.Entry<NativeAdImpl, Long> entry : nativeAds.entrySet()) {
            if (!skippedAds.contains(entry.getKey())) {
                ads.put(entry.getKey(), entry.getValue());
            }
        }
        return ads;
    }

    @VisibleForTesting
    @NonNull
    static Set<NativeAdImpl> getSkippedAds(@NonNull SparseArrayCompat<NativeAdImpl> placedPositions, @NonNull VisibleRange visibleRange) {
        int start = visibleRange.start;
        int end = visibleRange.end;
        Set<NativeAdImpl> ads = new HashSet<>();
        for (int i = placedPositions.size() - 1; i >= 0; i--) {
            int position = placedPositions.keyAt(i);
            NativeAdImpl nativeAd = placedPositions.valueAt(i);
            if (nativeAd != null && start <= position && position <= end) {
                ads.add(nativeAd);
            }
        }
        return ads;
    }
}
