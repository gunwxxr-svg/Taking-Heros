package com.google.ads.interactivemedia.v3.impl.data;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class g extends j {
    private final double end;
    private final boolean played;
    private final double start;

    g(double d, double d2, boolean z) {
        this.start = d;
        this.end = d2;
        this.played = z;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.j
    public double start() {
        return this.start;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.j
    public double end() {
        return this.end;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.j
    public boolean played() {
        return this.played;
    }

    public String toString() {
        double d = this.start;
        double d2 = this.end;
        return new StringBuilder(88).append("CuePointData{start=").append(d).append(", end=").append(d2).append(", played=").append(this.played).append("}").toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Double.doubleToLongBits(this.start) == Double.doubleToLongBits(jVar.start()) && Double.doubleToLongBits(this.end) == Double.doubleToLongBits(jVar.end()) && this.played == jVar.played();
    }

    public int hashCode() {
        return (this.played ? 1231 : 1237) ^ ((((((int) ((Double.doubleToLongBits(this.start) >>> 32) ^ Double.doubleToLongBits(this.start))) ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.end) >>> 32) ^ Double.doubleToLongBits(this.end)))) * 1000003);
    }
}
