package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class br {
    private final bs.b a = new bs.b();
    private final dw b = new dw(282);
    private long c = -1;
    private long d;

    br() {
    }

    public void a(long j, long j2) {
        dl.a(j > 0 && j2 > 0);
        this.c = j;
        this.d = j2;
    }

    public long a(long j, ak akVar) throws InterruptedException, IOException {
        dl.b((this.c == -1 || this.d == 0) ? false : true);
        bs.a(akVar, this.a, this.b, false);
        long j2 = j - this.a.c;
        if (j2 <= 0 || j2 > 72000) {
            return (akVar.c() - ((long) ((this.a.i + this.a.h) * (j2 <= 0 ? 2 : 1)))) + ((j2 * this.c) / this.d);
        }
        akVar.a();
        return -1L;
    }
}
