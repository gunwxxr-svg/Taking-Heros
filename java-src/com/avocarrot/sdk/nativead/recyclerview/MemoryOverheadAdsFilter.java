package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.avocarrot.sdk.nativead.NativeAdImpl;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class MemoryOverheadAdsFilter {
    private static final double AVERAGE_AD_SIZE_BYTES = 6291456.0d;
    private static final int MAX_PLACED_ADS = 0;

    @NonNull
    private static final Comparator<Map.Entry<NativeAdImpl, Long>> TIME_COMPARATOR = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/recyclerview/MemoryOverheadAdsFilter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/recyclerview/MemoryOverheadAdsFilter;-><clinit>()V");
            safedk_MemoryOverheadAdsFilter_clinit_9734f1790d548589ba17e3c9762f8fb6();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/recyclerview/MemoryOverheadAdsFilter;-><clinit>()V");
        }
    }

    static void safedk_MemoryOverheadAdsFilter_clinit_9734f1790d548589ba17e3c9762f8fb6() {
        TIME_COMPARATOR = new Comparator<Map.Entry<NativeAdImpl, Long>>() { // from class: com.avocarrot.sdk.nativead.recyclerview.MemoryOverheadAdsFilter.1
            @Override // java.util.Comparator
            public int compare(Map.Entry<NativeAdImpl, Long> lhsEntry, Map.Entry<NativeAdImpl, Long> rhsEntry) {
                if (lhsEntry.getValue().longValue() < rhsEntry.getValue().longValue()) {
                    return -1;
                }
                if (lhsEntry.getValue().longValue() > rhsEntry.getValue().longValue()) {
                    return 1;
                }
                return 0;
            }
        };
        MAX_PLACED_ADS = (int) Math.min(50L, Math.max(5L, Math.round(Runtime.getRuntime().maxMemory() / AVERAGE_AD_SIZE_BYTES)));
    }

    private MemoryOverheadAdsFilter() {
    }

    @NonNull
    static Set<NativeAdImpl> filter(@NonNull Map<NativeAdImpl, Long> timedAds) {
        int trimEdge = timedAds.size() - MAX_PLACED_ADS;
        if (trimEdge <= 0) {
            return Collections.emptySet();
        }
        List<Map.Entry<NativeAdImpl, Long>> sortedAds = sort(timedAds);
        Set<NativeAdImpl> ads = new LinkedHashSet<>();
        do {
            ads.add(sortedAds.remove(0).getKey());
        } while (sortedAds.size() > trimEdge);
        return Collections.unmodifiableSet(ads);
    }

    @NonNull
    static List<Map.Entry<NativeAdImpl, Long>> sort(@NonNull Map<NativeAdImpl, Long> ads) {
        List<Map.Entry<NativeAdImpl, Long>> list = new ArrayList<>(ads.size());
        for (Map.Entry<NativeAdImpl, Long> entry : ads.entrySet()) {
            list.add(new ImmutableEntry(entry));
        }
        Collections.sort(list, TIME_COMPARATOR);
        return list;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class ImmutableEntry implements Map.Entry<NativeAdImpl, Long> {

        @Nullable
        private final NativeAdImpl key;

        @Nullable
        private final Long value;

        private ImmutableEntry(@NonNull Map.Entry<NativeAdImpl, Long> entry) {
            this.key = entry.getKey();
            this.value = entry.getValue();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map.Entry
        @Nullable
        public final NativeAdImpl getKey() {
            return this.key;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map.Entry
        @Nullable
        public final Long getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final Long setValue(@Nullable Long value) {
            throw new UnsupportedOperationException();
        }
    }
}
