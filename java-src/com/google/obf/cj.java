package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class cj {
    private final long a;
    private long b;
    private volatile long c = Long.MIN_VALUE;

    public cj(long j) {
        this.a = j;
    }

    public void a() {
        this.c = Long.MIN_VALUE;
    }

    public long a(long j) {
        long j2;
        if (this.c != Long.MIN_VALUE) {
            long j3 = (this.c + 4294967296L) / 8589934592L;
            j2 = ((j3 - 1) * 8589934592L) + j;
            long j4 = (j3 * 8589934592L) + j;
            if (Math.abs(j2 - this.c) >= Math.abs(j4 - this.c)) {
                j2 = j4;
            }
        } else {
            j2 = j;
        }
        long jB = b(j2);
        if (this.a != Long.MAX_VALUE && this.c == Long.MIN_VALUE) {
            this.b = this.a - jB;
        }
        this.c = j2;
        return this.b + jB;
    }

    public static long b(long j) {
        return (1000000 * j) / 90000;
    }
}
