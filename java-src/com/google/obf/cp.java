package com.google.obf;

import java.io.IOException;
import java.util.Stack;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
final class cp implements cq {
    private final byte[] a = new byte[8];
    private final Stack<a> b = new Stack<>();
    private final ct c = new ct();
    private cr d;
    private int e;
    private int f;
    private long g;

    cp() {
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a {
        private final int a;
        private final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @Override // com.google.obf.cq
    public void a(cr crVar) {
        this.d = crVar;
    }

    @Override // com.google.obf.cq
    public void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    @Override // com.google.obf.cq
    public boolean a(ak akVar) throws InterruptedException, IOException {
        dl.b(this.d != null);
        while (true) {
            if (!this.b.isEmpty() && akVar.c() >= this.b.peek().b) {
                this.d.c(this.b.pop().a);
                return true;
            }
            if (this.e == 0) {
                long jA = this.c.a(akVar, true, false, 4);
                if (jA == -2) {
                    jA = b(akVar);
                }
                if (jA == -1) {
                    return false;
                }
                this.f = (int) jA;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.a(akVar, false, true, 8);
                this.e = 2;
            }
            int iA = this.d.a(this.f);
            switch (iA) {
                case 0:
                    akVar.b((int) this.g);
                    this.e = 0;
                    break;
                case 1:
                    long jC = akVar.c();
                    this.b.add(new a(this.f, this.g + jC));
                    this.d.a(this.f, jC, this.g);
                    this.e = 0;
                    return true;
                case 2:
                    if (this.g > 8) {
                        throw new s(new StringBuilder(42).append("Invalid integer size: ").append(this.g).toString());
                    }
                    this.d.a(this.f, a(akVar, (int) this.g));
                    this.e = 0;
                    return true;
                case 3:
                    if (this.g > 2147483647L) {
                        throw new s(new StringBuilder(41).append("String element size: ").append(this.g).toString());
                    }
                    this.d.a(this.f, c(akVar, (int) this.g));
                    this.e = 0;
                    return true;
                case 4:
                    this.d.a(this.f, (int) this.g, akVar);
                    this.e = 0;
                    return true;
                case 5:
                    if (this.g != 4 && this.g != 8) {
                        throw new s(new StringBuilder(40).append("Invalid float size: ").append(this.g).toString());
                    }
                    this.d.a(this.f, b(akVar, (int) this.g));
                    this.e = 0;
                    return true;
                default:
                    throw new s(new StringBuilder(32).append("Invalid element type ").append(iA).toString());
            }
        }
    }

    private long b(ak akVar) throws InterruptedException, IOException {
        akVar.a();
        while (true) {
            akVar.c(this.a, 0, 4);
            int iA = ct.a(this.a[0]);
            if (iA != -1 && iA <= 4) {
                int iA2 = (int) ct.a(this.a, iA, false);
                if (this.d.b(iA2)) {
                    akVar.b(iA);
                    return iA2;
                }
            }
            akVar.b(1);
        }
    }

    private long a(ak akVar, int i) throws InterruptedException, IOException {
        akVar.b(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.a[i2] & 255));
        }
        return j;
    }

    private double b(ak akVar, int i) throws InterruptedException, IOException {
        long jA = a(akVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) jA);
        }
        return Double.longBitsToDouble(jA);
    }

    private String c(ak akVar, int i) throws InterruptedException, IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        akVar.b(bArr, 0, i);
        return new String(bArr);
    }
}
