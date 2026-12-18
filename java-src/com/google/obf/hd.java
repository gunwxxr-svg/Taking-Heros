package com.google.obf;

import com.google.ads.interactivemedia.v3.api.CuePoint;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class hd implements CuePoint {
    private final double a;
    private final double b;
    private final boolean c;

    hd(double d, double d2, boolean z) {
        this.a = d;
        this.b = d2;
        this.c = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CuePoint
    public double getStartTime() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CuePoint
    public double getEndTime() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CuePoint
    public boolean isPlayed() {
        return this.c;
    }
}
