package com.avocarrot.sdk.nativead;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.support.v4.util.SparseArrayCompat;
import android.util.Printer;
import com.avocarrot.sdk.base.InFeedAdPoolSettings;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class StreamAdPlacement implements StreamAdSource.Listener {
    private static final int MAX = 0;

    @VisibleForTesting
    @NonNull
    StreamAdPositions adPositions;

    @NonNull
    private final StreamAdSource adSource;

    @Nullable
    private final NativeAdCallback callback;

    @NonNull
    private final DataSourceCallback dataSourceCallback;
    private boolean deferredPlacement;

    @NonNull
    private final Handler handler;

    @NonNull
    public final String id = UUID.randomUUID().toString();

    @Nullable
    private Listener listener;
    private boolean needsPlacement;

    @NonNull
    private final Runnable runnable;

    @VisibleForTesting
    @NonNull
    final VisibleRange visibleRange;

    /* JADX INFO: loaded from: classes4.dex */
    interface DataSourceCallback {
        boolean isViewInCache(@NonNull NativeAdImpl nativeAdImpl);
    }

    /* JADX INFO: loaded from: classes5.dex */
    interface Listener {
        void onAdSetChanged();
    }

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/StreamAdPlacement;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/StreamAdPlacement;-><clinit>()V");
            safedk_StreamAdPlacement_clinit_cc0f9195dd362e4e9352e042ccdf7f84();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/StreamAdPlacement;-><clinit>()V");
        }
    }

    static void safedk_StreamAdPlacement_clinit_cc0f9195dd362e4e9352e042ccdf7f84() {
        MAX = countMaxAds(Runtime.getRuntime().maxMemory());
    }

    @UiThread
    StreamAdPlacement(@NonNull final StreamAdSource adSource, @Nullable NativeAdCallback callback, boolean dynamicTemplate, @Nullable NativeAdConfig nativeAdConfig) {
        this.callback = callback;
        adSource.setDynamicTemplate(dynamicTemplate);
        adSource.setNativeAdConfig(nativeAdConfig);
        this.adSource = adSource;
        this.handler = new Handler();
        this.runnable = new Runnable() { // from class: com.avocarrot.sdk.nativead.StreamAdPlacement.1
            @Override // java.lang.Runnable
            public void run() {
                StreamAdPlacement.this.performPlaceAdsInRange();
            }
        };
        this.dataSourceCallback = new DataSourceCallback() { // from class: com.avocarrot.sdk.nativead.StreamAdPlacement.2
            @Override // com.avocarrot.sdk.nativead.StreamAdPlacement.DataSourceCallback
            public boolean isViewInCache(@NonNull NativeAdImpl nativeAd) {
                return adSource.hasAd(nativeAd);
            }
        };
        this.adPositions = new StreamAdPositions.Builder().build();
        this.visibleRange = new VisibleRange();
    }

    @VisibleForTesting
    static int countMaxAds(long maxMemory) {
        int maxAds = Math.round(maxMemory / 6291456);
        if (maxAds < 5) {
            return 5;
        }
        if (maxAds > 50) {
            return 50;
        }
        return maxAds;
    }

    @VisibleForTesting
    @NonNull
    static List<StreamAdPositions.TimedNativeAd> excludeSkipped(@NonNull Collection<StreamAdPositions.TimedNativeAd> timedNativeAds, @NonNull Collection<NativeAdImpl> skippedNativeAds) {
        List<StreamAdPositions.TimedNativeAd> filteredTimedNativeAds = new LinkedList<>();
        for (StreamAdPositions.TimedNativeAd timedNativeAd : timedNativeAds) {
            if (!skippedNativeAds.contains(timedNativeAd.nativeAd)) {
                filteredTimedNativeAds.add(timedNativeAd);
            }
        }
        return filteredTimedNativeAds;
    }

    @VisibleForTesting
    @NonNull
    static Collection<NativeAdImpl> filterUntil(@NonNull List<StreamAdPositions.TimedNativeAd> timedNativeAds, @NonNull Comparator<StreamAdPositions.TimedNativeAd> comparator, int trimEdge) {
        Set<NativeAdImpl> filteredNativeAds = new LinkedHashSet<>();
        if (trimEdge >= 0 && timedNativeAds.size() > trimEdge) {
            List<StreamAdPositions.TimedNativeAd> sortedTimedNativeAds = new LinkedList<>(timedNativeAds);
            Collections.sort(sortedTimedNativeAds, comparator);
            do {
                filteredNativeAds.add(sortedTimedNativeAds.remove(0).nativeAd);
            } while (sortedTimedNativeAds.size() > trimEdge);
        }
        return filteredNativeAds;
    }

    void setListener(@NonNull Listener listener) {
        this.listener = listener;
    }

    void setCount(int count) {
        this.adPositions = this.adPositions.newBuilder().setCount(Integer.valueOf(count)).build();
        tryPlaceAds();
    }

    void setPositionTranslator(@Nullable StreamAdPositionTranslator translator) {
        this.adPositions = this.adPositions.newBuilder().setPositionTranslator(translator).build();
        tryPlaceAds();
    }

    void setAdPoolSettings(@Nullable InFeedAdPoolSettings adPoolSettings) {
        if (adPoolSettings != null) {
            this.adSource.setSettings(adPoolSettings.adUnitTtlMillis, adPoolSettings.capacity);
        }
    }

    void setVisibleRange(int startPosition, int endPosition) {
        this.visibleRange.set(startPosition, endPosition);
        tryPlaceAds();
    }

    void destroy() {
        this.needsPlacement = false;
        this.deferredPlacement = false;
        this.handler.removeCallbacks(this.runnable);
        this.adSource.clear();
        this.adPositions.destroy(this.dataSourceCallback);
    }

    void loadAd() {
        this.adSource.loadAd(this.callback, this);
    }

    int getAdjustedCount() {
        return this.adPositions.getAdjustedCount();
    }

    int getOriginalPosition(int position) {
        return this.adPositions.getOriginalPosition(position);
    }

    boolean isPlacedPosition(int position) {
        return this.adPositions.isPlacedPosition(position);
    }

    @Nullable
    NativeAdImpl getPlacedAd(int position) {
        return this.adPositions.getPlacedAd(position);
    }

    private void tryPlaceAds() {
        if (this.needsPlacement) {
            this.deferredPlacement = true;
        } else {
            this.needsPlacement = true;
            this.handler.post(this.runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performPlaceAdsInRange() {
        if (this.needsPlacement) {
            placeAdsInRange();
            this.needsPlacement = false;
            if (this.deferredPlacement) {
                this.deferredPlacement = false;
                tryPlaceAds();
            }
        }
    }

    private void placeAdsInRange() {
        boolean changed = false;
        int lastPosition = this.visibleRange.end - 1;
        StreamAdPositions newAdPositions = this.adPositions.newBuilder().build();
        for (int position = this.visibleRange.start; position <= lastPosition && position != -1; position = newAdPositions.nextInsertionPosition(position)) {
            if (newAdPositions.isTargetPosition(position)) {
                NativeAdImpl nativeAd = this.adSource.dequeueAd();
                if (nativeAd != null) {
                    newAdPositions = newAdPositions.newBuilder().addPlacedAd(position, nativeAd).build();
                    changed = true;
                    if (lastPosition < this.adPositions.getAdjustedCount() - 2) {
                        lastPosition++;
                    }
                } else {
                    return;
                }
            }
        }
        Collection<NativeAdImpl> removedTimedNativeAds = getNativeAdsForRemove(newAdPositions.getPlacedPositions());
        if (!removedTimedNativeAds.isEmpty()) {
            StreamAdPositions.Builder builder = newAdPositions.newBuilder();
            for (NativeAdImpl nativeAd2 : removedTimedNativeAds) {
                builder.removePlacedAd(nativeAd2, !this.adSource.hasAd(nativeAd2));
            }
            newAdPositions = builder.build();
            changed = true;
        }
        if (changed) {
            this.adPositions = newAdPositions;
            if (this.listener != null) {
                this.listener.onAdSetChanged();
            }
        }
    }

    @Override // com.avocarrot.sdk.nativead.StreamAdSource.Listener
    public void onAdsAvailable() {
        tryPlaceAds();
    }

    @VisibleForTesting
    @NonNull
    Collection<NativeAdImpl> getNativeAdsForRemove(@NonNull SparseArrayCompat<StreamAdPositions.TimedNativeAd> placedPositions) {
        Set<NativeAdImpl> skippedNativeAds = new LinkedHashSet<>();
        Set<StreamAdPositions.TimedNativeAd> timedNativeAds = new LinkedHashSet<>(placedPositions.size());
        Set<NativeAdImpl> mandatoryRemoveAds = new LinkedHashSet<>();
        for (int i = placedPositions.size() - 1; i >= 0; i--) {
            int position = placedPositions.keyAt(i);
            StreamAdPositions.TimedNativeAd timedNativeAd = placedPositions.valueAt(i);
            if (position > this.adPositions.getAdjustedCount() - 1) {
                mandatoryRemoveAds.add(timedNativeAd.nativeAd);
            }
            if (this.visibleRange.start <= position && position < this.visibleRange.end) {
                skippedNativeAds.add(timedNativeAd.nativeAd);
            }
            timedNativeAds.add(timedNativeAd);
        }
        List<StreamAdPositions.TimedNativeAd> invisibleTimedNativeAds = excludeSkipped(timedNativeAds, skippedNativeAds);
        Collection<NativeAdImpl> timedNativeAdsToRemove = filterUntil(invisibleTimedNativeAds, new TimedNativeAdComparator(), MAX - skippedNativeAds.size());
        timedNativeAdsToRemove.addAll(mandatoryRemoveAds);
        return timedNativeAdsToRemove;
    }

    void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "StreamAdPlacement (" + this.id + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        this.visibleRange.dump(pw, prefix + "  ");
        this.adSource.dump(pw, prefix + "  ");
        this.adPositions.dump(pw, prefix + "  ");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    static class TimedNativeAdComparator implements Comparator<StreamAdPositions.TimedNativeAd> {
        TimedNativeAdComparator() {
        }

        @Override // java.util.Comparator
        public int compare(StreamAdPositions.TimedNativeAd lhsTimedNativeAd, StreamAdPositions.TimedNativeAd rhsTimedNativeAd) {
            if (lhsTimedNativeAd.timestamp < rhsTimedNativeAd.timestamp) {
                return -1;
            }
            if (lhsTimedNativeAd.timestamp > rhsTimedNativeAd.timestamp) {
                return 1;
            }
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class VisibleRange {
        private static final int MAX = 100;
        private static final int MIN = 0;
        private int end;
        private int start;

        VisibleRange() {
        }

        @VisibleForTesting
        void set(int start, int end) {
            this.start = Math.max(start, 0);
            this.end = Math.min(end, this.start + 100);
        }

        void dump(@NonNull Printer pw, @NonNull String prefix) {
            pw.println(prefix + "VisibleRange (start:" + this.start + ", end:" + this.end + ")");
        }
    }
}
