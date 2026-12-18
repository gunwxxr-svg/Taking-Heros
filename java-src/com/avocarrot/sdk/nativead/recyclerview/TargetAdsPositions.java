package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.nativead.StreamAdPositioning;

/* JADX INFO: loaded from: classes4.dex */
class TargetAdsPositions {
    static final int NOT_FOUND = -1;

    @NonNull
    private final AdUnitStorage adUnitStorage;

    @Nullable
    private StreamAdPositioning streamAdPositioning;

    TargetAdsPositions(@NonNull AdUnitStorage adUnitStorage) {
        this.adUnitStorage = adUnitStorage;
    }

    boolean isTargetPosition(int position) {
        if (this.streamAdPositioning == null) {
            this.streamAdPositioning = this.adUnitStorage.getStreamAdPositioning();
        }
        return this.streamAdPositioning != null && this.streamAdPositioning.isAdPosition(position);
    }

    int nextInsertionPosition(int position, int itemCount) {
        if (this.streamAdPositioning == null) {
            this.streamAdPositioning = this.adUnitStorage.getStreamAdPositioning();
        }
        if (this.streamAdPositioning == null) {
            return -1;
        }
        int adPosition = this.streamAdPositioning.nextAdPosition(position, itemCount);
        if (adPosition == -1) {
            adPosition = -1;
        }
        return adPosition;
    }
}
