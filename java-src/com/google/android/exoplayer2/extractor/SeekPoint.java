package com.google.android.exoplayer2.extractor;

import android.support.annotation.Nullable;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class SeekPoint {
    public static final SeekPoint START = null;
    public final long position;
    public final long timeUs;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/extractor/SeekPoint;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/extractor/SeekPoint;-><clinit>()V");
            safedk_SeekPoint_clinit_6403de181a9ad9b54dac4e542c7c5bae();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/extractor/SeekPoint;-><clinit>()V");
        }
    }

    static void safedk_SeekPoint_clinit_6403de181a9ad9b54dac4e542c7c5bae() {
        START = new SeekPoint(0L, 0L);
    }

    public SeekPoint(long timeUs, long position) {
        this.timeUs = timeUs;
        this.position = position;
    }

    public String toString() {
        return "[timeUs=" + this.timeUs + ", position=" + this.position + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekPoint other = (SeekPoint) obj;
        return this.timeUs == other.timeUs && this.position == other.position;
    }

    public int hashCode() {
        int result = (int) this.timeUs;
        return (result * 31) + ((int) this.position);
    }
}
