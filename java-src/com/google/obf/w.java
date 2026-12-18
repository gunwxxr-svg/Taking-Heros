package com.google.obf;

import android.os.SystemClock;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class w implements k {
    private boolean a;
    private long b;
    private long c;

    w() {
    }

    public void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        this.c = b(this.b);
    }

    public void c() {
        if (this.a) {
            this.b = b(this.c);
            this.a = false;
        }
    }

    public void a(long j) {
        this.b = j;
        this.c = b(j);
    }

    @Override // com.google.obf.k
    public long a() {
        return this.a ? b(this.c) : this.b;
    }

    private long b(long j) {
        return (SystemClock.elapsedRealtime() * 1000) - j;
    }
}
