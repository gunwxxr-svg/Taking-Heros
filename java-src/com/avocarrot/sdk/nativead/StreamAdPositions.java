package com.avocarrot.sdk.nativead;

import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v4.util.SparseArrayCompat;
import android.text.TextUtils;
import android.util.Printer;
import android.util.SparseBooleanArray;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class StreamAdPositions {
    static final int NOT_FOUND = -1;
    private final int count;

    @NonNull
    private final SparseArrayCompat<TimedNativeAd> placedPositions;

    @Nullable
    private final StreamAdPositionTranslator positionTranslator;

    @NonNull
    private final SparseBooleanArray targetPositions;

    @VisibleForTesting
    StreamAdPositions(int count, @Nullable StreamAdPositionTranslator positionTranslator, @NonNull SparseArrayCompat<TimedNativeAd> placedPositions, @NonNull SparseBooleanArray targetPositions) {
        this.count = count;
        this.placedPositions = placedPositions;
        this.positionTranslator = positionTranslator;
        this.targetPositions = targetPositions;
    }

    @NonNull
    Builder newBuilder() {
        return new Builder();
    }

    void pause() {
        int size = this.placedPositions.size();
        for (int i = size - 1; i >= 0; i--) {
            TimedNativeAd timedNativeAd = this.placedPositions.valueAt(i);
            if (timedNativeAd != null) {
                timedNativeAd.nativeAd.onActivityPaused();
            }
        }
    }

    void resume() {
        int size = this.placedPositions.size();
        for (int i = size - 1; i >= 0; i--) {
            TimedNativeAd timedNativeAd = this.placedPositions.valueAt(i);
            if (timedNativeAd != null) {
                timedNativeAd.nativeAd.onActivityResumed();
            }
        }
    }

    void destroy(@Nullable StreamAdPlacement.DataSourceCallback dataSourceCallback) {
        int size = this.placedPositions.size();
        for (int i = size - 1; i >= 0; i--) {
            TimedNativeAd timedNativeAd = this.placedPositions.valueAt(i);
            if (timedNativeAd != null) {
                timedNativeAd.nativeAd.onActivityDestroyed();
            }
        }
        this.placedPositions.clear();
        this.targetPositions.clear();
    }

    boolean isTargetPosition(int position) {
        return this.targetPositions.get(position);
    }

    int nextInsertionPosition(int position) {
        int nextPosition = -1;
        if (this.targetPositions.size() > 0) {
            for (int i = 0; i < this.targetPositions.size(); i++) {
                int key = this.targetPositions.keyAt(i);
                if (this.targetPositions.valueAt(i) && key > position) {
                    nextPosition = nextPosition >= 0 ? Math.min(nextPosition, key) : key;
                }
            }
        }
        return nextPosition;
    }

    @Nullable
    NativeAdImpl getPlacedAd(int position) {
        TimedNativeAd timedNativeAd = this.placedPositions.get(position);
        if (timedNativeAd == null) {
            return null;
        }
        return timedNativeAd.nativeAd;
    }

    boolean isPlacedPosition(int position) {
        return this.placedPositions.indexOfKey(position) >= 0;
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

    int getAdjustedCount() {
        return this.count + this.placedPositions.size();
    }

    int getOriginalPosition(int position) {
        return Math.max(0, Math.min(this.count - 1, position - getCountAdPositions(position)));
    }

    @NonNull
    SparseArrayCompat<TimedNativeAd> getPlacedPositions() {
        return this.placedPositions;
    }

    void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "StreamAdPositions (count:" + this.count + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        ArrayList<Integer> list = new ArrayList<>();
        if (this.targetPositions.size() > 0) {
            for (int i = 0; i < this.targetPositions.size(); i++) {
                int key = this.targetPositions.keyAt(i);
                if (this.targetPositions.valueAt(i)) {
                    list.add(Integer.valueOf(key));
                }
            }
        }
        pw.println(prefix + "  targetPositions: [" + TextUtils.join(",", list) + Constants.RequestParameters.RIGHT_BRACKETS);
        pw.println(prefix + "  placedPositions (count:" + this.placedPositions.size() + "):");
        if (this.placedPositions.size() > 0) {
            for (int i2 = 0; i2 < this.placedPositions.size(); i2++) {
                TimedNativeAd timedNativeAd = this.placedPositions.valueAt(i2);
                if (timedNativeAd != null) {
                    pw.println(prefix + "    " + this.placedPositions.keyAt(i2));
                    timedNativeAd.nativeAd.dump(pw, "    " + prefix);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class TimedNativeAd {

        @NonNull
        final NativeAdImpl nativeAd;
        final long timestamp;

        TimedNativeAd(@NonNull NativeAdImpl nativeAd) {
            this(nativeAd, SystemClock.elapsedRealtime());
        }

        @VisibleForTesting
        TimedNativeAd(@NonNull NativeAdImpl nativeAd, long timestamp) {
            this.nativeAd = nativeAd;
            this.timestamp = timestamp;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Builder {

        @Nullable
        private Integer count;

        @Nullable
        private SparseArrayCompat<TimedNativeAd> placedPositions;

        @Nullable
        private StreamAdPositionTranslator translator;

        Builder() {
        }

        private Builder(@NonNull StreamAdPositions origin) {
            this.count = Integer.valueOf(origin.count);
            this.translator = origin.positionTranslator;
            this.placedPositions = origin.placedPositions.m4clone();
        }

        @NonNull
        Builder setCount(@Nullable Integer count) {
            this.count = count;
            return this;
        }

        @NonNull
        Builder setPositionTranslator(@Nullable StreamAdPositionTranslator translator) {
            this.translator = translator;
            return this;
        }

        @NonNull
        Builder addPlacedAd(int position, @NonNull NativeAdImpl nativeAd) {
            if (this.placedPositions == null) {
                this.placedPositions = new SparseArrayCompat<>();
            }
            this.placedPositions.put(position, new TimedNativeAd(nativeAd));
            return this;
        }

        @NonNull
        Builder removePlacedAd(@NonNull NativeAdImpl nativeAd, boolean destroyed) {
            if (this.placedPositions != null && this.placedPositions.size() > 0) {
                for (int i = this.placedPositions.size() - 1; i >= 0; i--) {
                    TimedNativeAd timedNativeAd = this.placedPositions.valueAt(i);
                    if (timedNativeAd != null && timedNativeAd.nativeAd.id.equals(nativeAd.id)) {
                        timedNativeAd.nativeAd.onActivityDestroyed();
                        this.placedPositions.remove(this.placedPositions.keyAt(i));
                    }
                }
            }
            return this;
        }

        @NonNull
        StreamAdPositions build() {
            if (this.count == null) {
                this.count = 0;
            }
            if (this.placedPositions == null) {
                this.placedPositions = new SparseArrayCompat<>();
            }
            SparseBooleanArray targetPositions = new SparseBooleanArray();
            if (this.count.intValue() > 0 && this.translator != null) {
                for (int position = (this.count.intValue() + this.placedPositions.size()) - 1; position >= 0; position--) {
                    if (this.translator.isAdPosition(position) && this.placedPositions.indexOfKey(position) < 0) {
                        targetPositions.put(position, true);
                    }
                }
            }
            return new StreamAdPositions(this.count.intValue(), this.translator, this.placedPositions, targetPositions);
        }
    }
}
