package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: classes4.dex */
public interface BandwidthMeter {

    /* JADX INFO: loaded from: classes.dex */
    public interface EventListener {
        void onBandwidthSample(int i, long j, long j2);
    }

    long getBitrateEstimate();
}
