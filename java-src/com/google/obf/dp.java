package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dp {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public dp(byte[] bArr, int i) {
        dv dvVar = new dv(bArr);
        dvVar.a(i * 8);
        this.a = dvVar.c(16);
        this.b = dvVar.c(16);
        this.c = dvVar.c(24);
        this.d = dvVar.c(24);
        this.e = dvVar.c(20);
        this.f = dvVar.c(3) + 1;
        this.g = dvVar.c(5) + 1;
        this.h = dvVar.c(36);
    }

    public int a() {
        return this.g * this.e;
    }

    public long b() {
        return (this.h * 1000000) / ((long) this.e);
    }
}
