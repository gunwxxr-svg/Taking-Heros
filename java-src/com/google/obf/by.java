package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class by implements aj {
    private static final int a = ea.c("ID3");
    private final long b;
    private final dw c;
    private bz d;
    private boolean e;

    public by() {
        this(0L);
    }

    public by(long j) {
        this.b = j;
        this.c = new dw(200);
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        dw dwVar = new dw(10);
        dv dvVar = new dv(dwVar.a);
        int i = 0;
        while (true) {
            akVar.c(dwVar.a, 0, 10);
            dwVar.c(0);
            if (dwVar.j() != a) {
                break;
            }
            int i2 = ((dwVar.a[6] & 127) << 21) | ((dwVar.a[7] & 127) << 14) | ((dwVar.a[8] & 127) << 7) | (dwVar.a[9] & 127);
            i += i2 + 10;
            akVar.c(i2);
        }
        akVar.a();
        akVar.c(i);
        int i3 = 0;
        int i4 = 0;
        int i5 = i;
        while (true) {
            akVar.c(dwVar.a, 0, 2);
            dwVar.c(0);
            if ((dwVar.g() & 65526) != 65520) {
                akVar.a();
                i5++;
                if (i5 - i >= 8192) {
                    return false;
                }
                akVar.c(i5);
                i3 = 0;
                i4 = 0;
            } else {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                akVar.c(dwVar.a, 0, 4);
                dvVar.a(14);
                int iC = dvVar.c(13);
                if (iC <= 6) {
                    return false;
                }
                akVar.c(iC - 6);
                i4 += iC;
            }
        }
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.d = new bz(alVar.d(0), alVar.d(1));
        alVar.f();
        alVar.a(aq.f);
    }

    @Override // com.google.obf.aj
    public void b() {
        this.e = false;
        this.d.a();
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        int iA = akVar.a(this.c.a, 0, 200);
        if (iA == -1) {
            return -1;
        }
        this.c.c(0);
        this.c.b(iA);
        if (!this.e) {
            this.d.a(this.b, true);
            this.e = true;
        }
        this.d.a(this.c);
        return 0;
    }
}
