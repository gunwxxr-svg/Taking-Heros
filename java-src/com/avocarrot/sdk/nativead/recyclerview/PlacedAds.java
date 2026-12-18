package com.avocarrot.sdk.nativead.recyclerview;

import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v4.util.SparseArrayCompat;
import android.util.Printer;
import com.avocarrot.sdk.nativead.NativeAd;
import com.avocarrot.sdk.nativead.NativeAdImpl;
import com.avocarrot.sdk.nativead.StreamAdSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class PlacedAds {

    @NonNull
    private final StreamAdSource adSource;
    private int count;

    @NonNull
    private final SparseArrayCompat<NativeAdImpl> placedPositions;

    @NonNull
    private final TargetAdsPositions targetAdsPositions;

    @NonNull
    private final HashMap<NativeAdImpl, Long> timedAds;

    PlacedAds(@NonNull StreamAdSource adSource, @NonNull TargetAdsPositions targetAdsPositions) {
        this(adSource, targetAdsPositions, new SparseArrayCompat(), new HashMap());
    }

    @VisibleForTesting
    PlacedAds(@NonNull StreamAdSource adSource, @NonNull TargetAdsPositions targetAdsPositions, @NonNull SparseArrayCompat<NativeAdImpl> placedPositions, @NonNull HashMap<NativeAdImpl, Long> timedAds) {
        this.adSource = adSource;
        this.targetAdsPositions = targetAdsPositions;
        this.placedPositions = placedPositions;
        this.timedAds = timedAds;
    }

    void destroy() {
        int size = this.placedPositions.size();
        for (int i = size - 1; i >= 0; i--) {
            NativeAd nativeAd = this.placedPositions.valueAt(i);
            if (nativeAd != null) {
                nativeAd.destroy();
            }
        }
        this.placedPositions.clear();
        this.timedAds.clear();
    }

    void setCount(int count) {
        this.count = count;
    }

    int getAdjustedCount() {
        return this.count + this.placedPositions.size();
    }

    int getOriginalPosition(int position) {
        return Math.max(0, Math.min(this.count - 1, position - getCountAdPositions(position)));
    }

    int getSize() {
        return this.placedPositions.size();
    }

    boolean isPlacedPosition(int position) {
        return this.placedPositions.indexOfKey(position) >= 0;
    }

    @Nullable
    NativeAdImpl getAd(int position) {
        return this.placedPositions.get(position);
    }

    int getAdjustedPosition(int originalPosition) {
        return getCountAdPositions(originalPosition) + originalPosition;
    }

    private int getCountAdPositions(int length) {
        int count = 0;
        for (int i = 0; i < length; i++) {
            if (isPlacedPosition(i)) {
                count++;
            }
        }
        return count;
    }

    int releasePositions() {
        int size = this.placedPositions.size();
        if (size == 0) {
            return 0;
        }
        for (int i = size - 1; i >= 0; i--) {
            int position = this.placedPositions.keyAt(i);
            if (!this.targetAdsPositions.isTargetPosition(position) || position >= getAdjustedCount() - 1) {
                this.placedPositions.remove(position);
            }
        }
        return size - this.placedPositions.size();
    }

    @NonNull
    List<DiffOperation> update(@NonNull VisibleRange visibleRange) {
        List<DiffOperation> list = new ArrayList<>();
        list.addAll(placeAds(visibleRange));
        list.addAll(removeAds(UnusedAdsFilter.filter(this.timedAds.keySet(), this.placedPositions)));
        list.addAll(removeAds(MemoryOverheadAdsFilter.filter(InvisibleAdsFilter.filter(this.timedAds, this.placedPositions, visibleRange))));
        return list;
    }

    @VisibleForTesting
    @NonNull
    List<DiffOperation> placeAds(@NonNull VisibleRange visibleRange) {
        NativeAdImpl nativeAd;
        List<DiffOperation> list = new ArrayList<>();
        int position = visibleRange.start;
        int lastPosition = visibleRange.end;
        while (position <= lastPosition && position != -1) {
            boolean target = this.targetAdsPositions.isTargetPosition(position);
            boolean placed = this.placedPositions.get(position) != null;
            if (!target && placed) {
                this.placedPositions.remove(position);
            } else if (target && !placed && (nativeAd = this.adSource.dequeueAd()) != null) {
                this.placedPositions.append(position, nativeAd);
                this.timedAds.put(nativeAd, Long.valueOf(SystemClock.elapsedRealtime()));
                list.add(new DiffOperation.Add(position));
                lastPosition++;
            }
            position = this.targetAdsPositions.nextInsertionPosition(position, getAdjustedCount());
        }
        return list;
    }

    @VisibleForTesting
    @NonNull
    List<DiffOperation> removeAds(@NonNull Set<NativeAdImpl> ads) {
        if (this.placedPositions.size() == 0 || ads.isEmpty()) {
            return Collections.emptyList();
        }
        List<DiffOperation> list = new ArrayList<>();
        for (NativeAdImpl ad : ads) {
            for (int i = this.placedPositions.size() - 1; i >= 0; i--) {
                int position = this.placedPositions.keyAt(i);
                NativeAdImpl nativeAd = this.placedPositions.valueAt(i);
                if (nativeAd == null) {
                    this.placedPositions.remove(position);
                } else if (nativeAd.id.equals(ad.id)) {
                    ad.onActivityDestroyed();
                    this.placedPositions.remove(position);
                    list.add(new DiffOperation.Remove(getAdjustedPosition(position)));
                }
            }
            this.timedAds.remove(ad);
        }
        return list;
    }

    void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "StreamAdPositions (count:" + this.count + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        pw.println(prefix + "  placedPositions (count:" + this.placedPositions.size() + "):");
        if (this.placedPositions.size() > 0) {
            for (int i = 0; i < this.placedPositions.size(); i++) {
                NativeAdImpl nativeAd = this.placedPositions.valueAt(i);
                if (nativeAd != null) {
                    pw.println(prefix + "    " + this.placedPositions.keyAt(i));
                    nativeAd.dump(pw, "    " + prefix);
                }
            }
        }
    }
}
