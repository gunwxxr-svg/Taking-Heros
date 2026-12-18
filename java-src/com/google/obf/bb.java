package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bb implements az.a {
    private final long a;
    private final long b;
    private final long c;
    private final long[] d;
    private final long e;
    private final int g;

    public static bb a(dt dtVar, dw dwVar, long j, long j2) {
        int iS;
        int i = dtVar.g;
        int i2 = dtVar.d;
        long j3 = j + ((long) dtVar.c);
        int iM = dwVar.m();
        if ((iM & 1) != 1 || (iS = dwVar.s()) == 0) {
            return null;
        }
        long jA = ea.a(iS, ((long) i) * 1000000, i2);
        if ((iM & 6) != 6) {
            return new bb(j3, jA, j2);
        }
        long jS = dwVar.s();
        dwVar.d(1);
        long[] jArr = new long[99];
        for (int i3 = 0; i3 < 99; i3++) {
            jArr[i3] = dwVar.f();
        }
        return new bb(j3, jA, j2, jArr, jS, dtVar.c);
    }

    private bb(long j, long j2, long j3) {
        this(j, j2, j3, null, 0L, 0);
    }

    private bb(long j, long j2, long j3, long[] jArr, long j4, int i) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = jArr;
        this.e = j4;
        this.g = i;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return this.d != null;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        float f = 256.0f;
        if (!a()) {
            return this.a;
        }
        float f2 = (j * 100.0f) / this.b;
        if (f2 <= 0.0f) {
            f = 0.0f;
        } else if (f2 < 100.0f) {
            int i = (int) f2;
            float f3 = i != 0 ? this.d[i - 1] : 0.0f;
            f = (((i < 99 ? this.d[i] : 256.0f) - f3) * (f2 - i)) + f3;
        }
        return Math.min(this.a + Math.round(((double) f) * 0.00390625d * this.e), this.c != -1 ? this.c - 1 : ((this.a - ((long) this.g)) + this.e) - 1);
    }

    @Override // com.google.obf.az.a
    public long a(long j) {
        if (!a() || j < this.a) {
            return 0L;
        }
        double d = (256.0d * (j - this.a)) / this.e;
        int iA = ea.a(this.d, (long) d, true, false) + 1;
        long jA = a(iA);
        long j2 = iA == 0 ? 0L : this.d[iA - 1];
        long j3 = iA == 99 ? 256L : this.d[iA];
        return jA + (j3 == j2 ? 0L : (long) (((a(iA + 1) - jA) * (d - j2)) / (j3 - j2)));
    }

    @Override // com.google.obf.az.a
    public long b() {
        return this.b;
    }

    private long a(int i) {
        return (this.b * ((long) i)) / 100;
    }
}
