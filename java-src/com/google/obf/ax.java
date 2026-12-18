package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ax implements az.a {
    private final long a;
    private final int b;
    private final long c;

    public ax(long j, int i, long j2) {
        this.a = j;
        this.b = i;
        this.c = j2 != -1 ? a(j2) : -1L;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return this.c != -1;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        if (this.c == -1) {
            return 0L;
        }
        return this.a + ((((long) this.b) * j) / 8000000);
    }

    @Override // com.google.obf.az.a
    public long a(long j) {
        return ((Math.max(0L, j - this.a) * 1000000) * 8) / ((long) this.b);
    }

    @Override // com.google.obf.az.a
    public long b() {
        return this.c;
    }
}
