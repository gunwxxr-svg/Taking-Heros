package com.google.android.bee7.repackaged.exoplayer.upstream;

/* JADX INFO: loaded from: classes3.dex */
public interface BandwidthMeter extends TransferListener {
    public static final long NO_ESTIMATE = -1;

    /* JADX INFO: loaded from: classes5.dex */
    public interface EventListener {
        void onBandwidthSample(int i, long j, long j2);
    }

    long getBitrateEstimate();
}
