package com.google.obf;

import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dc implements cx {
    private final int a;
    private final byte[] b;
    private int c;
    private int d;
    private cw[] e;

    public dc(int i) {
        this(i, 0);
    }

    public dc(int i, int i2) {
        dl.a(i > 0);
        dl.a(i2 >= 0);
        this.a = i;
        this.d = i2;
        this.e = new cw[i2 + 100];
        if (i2 > 0) {
            this.b = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.e[i3] = new cw(this.b, i3 * i);
            }
            return;
        }
        this.b = null;
    }

    @Override // com.google.obf.cx
    public synchronized cw a() {
        cw cwVar;
        this.c++;
        if (this.d > 0) {
            cw[] cwVarArr = this.e;
            int i = this.d - 1;
            this.d = i;
            cwVar = cwVarArr[i];
            this.e[this.d] = null;
        } else {
            cwVar = new cw(new byte[this.a], 0);
        }
        return cwVar;
    }

    @Override // com.google.obf.cx
    public synchronized void a(cw cwVar) {
        dl.a(cwVar.a == this.b || cwVar.a.length == this.a);
        this.c--;
        if (this.d == this.e.length) {
            this.e = (cw[]) Arrays.copyOf(this.e, this.e.length * 2);
        }
        cw[] cwVarArr = this.e;
        int i = this.d;
        this.d = i + 1;
        cwVarArr[i] = cwVar;
        notifyAll();
    }

    @Override // com.google.obf.cx
    public synchronized void a(cw[] cwVarArr) {
        if (this.d + cwVarArr.length >= this.e.length) {
            this.e = (cw[]) Arrays.copyOf(this.e, Math.max(this.e.length * 2, this.d + cwVarArr.length));
        }
        for (cw cwVar : cwVarArr) {
            dl.a(cwVar.a == this.b || cwVar.a.length == this.a);
            cw[] cwVarArr2 = this.e;
            int i = this.d;
            this.d = i + 1;
            cwVarArr2[i] = cwVar;
        }
        this.c -= cwVarArr.length;
        notifyAll();
    }

    @Override // com.google.obf.cx
    public synchronized void a(int i) {
        int iMax;
        int i2;
        int i3 = 0;
        synchronized (this) {
            int iMax2 = Math.max(0, ea.a(i, this.a) - this.c);
            if (iMax2 < this.d) {
                if (this.b != null) {
                    int i4 = this.d - 1;
                    while (i3 <= i4) {
                        cw cwVar = this.e[i3];
                        if (cwVar.a == this.b) {
                            i2 = i3 + 1;
                        } else {
                            cw cwVar2 = this.e[i4];
                            if (cwVar2.a != this.b) {
                                i4--;
                                i2 = i3;
                            } else {
                                i2 = i3 + 1;
                                this.e[i3] = cwVar2;
                                this.e[i4] = cwVar;
                                i4--;
                            }
                        }
                        i3 = i2;
                    }
                    iMax = Math.max(iMax2, i3);
                    if (iMax < this.d) {
                    }
                } else {
                    iMax = iMax2;
                }
                Arrays.fill(this.e, iMax, this.d, (Object) null);
                this.d = iMax;
            }
        }
    }

    public synchronized int c() {
        return this.c * this.a;
    }

    @Override // com.google.obf.cx
    public synchronized void b(int i) throws InterruptedException {
        while (c() > i) {
            wait();
        }
    }

    @Override // com.google.obf.cx
    public int b() {
        return this.a;
    }
}
