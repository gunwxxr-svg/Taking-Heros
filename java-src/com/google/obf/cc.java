package com.google.obf;

import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class cc extends cb {
    private static final double[] b = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private boolean c;
    private long d;
    private final boolean[] e;
    private final a f;
    private boolean g;
    private long h;
    private long i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;

    public cc(ar arVar) {
        super(arVar);
        this.e = new boolean[4];
        this.f = new a(128);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {
        public int a;
        public int b;
        public byte[] c;
        private boolean d;

        public a(int i) {
            this.c = new byte[i];
        }

        public void a() {
            this.d = false;
            this.a = 0;
            this.b = 0;
        }

        public boolean a(int i, int i2) {
            if (this.d) {
                if (this.b == 0 && i == 181) {
                    this.b = this.a;
                } else {
                    this.a -= i2;
                    this.d = false;
                    return true;
                }
            } else if (i == 179) {
                this.d = true;
            }
            return false;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.d) {
                int i3 = i2 - i;
                if (this.c.length < this.a + i3) {
                    this.c = Arrays.copyOf(this.c, (this.a + i3) * 2);
                }
                System.arraycopy(bArr, i, this.c, this.a, i3);
                this.a = i3 + this.a;
            }
        }
    }

    @Override // com.google.obf.cb
    public void a() {
        du.a(this.e);
        this.f.a();
        this.j = false;
        this.g = false;
        this.h = 0L;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.j = j != -1;
        if (this.j) {
            this.i = j;
        }
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        if (dwVar.b() > 0) {
            int iD = dwVar.d();
            int iC = dwVar.c();
            byte[] bArr = dwVar.a;
            this.h += (long) dwVar.b();
            this.a.a(dwVar, dwVar.b());
            int i = iD;
            int i2 = iD;
            while (true) {
                int iA = du.a(bArr, i, iC, this.e);
                if (iA == iC) {
                    break;
                }
                int i3 = dwVar.a[iA + 3] & 255;
                if (!this.c) {
                    int i4 = iA - i2;
                    if (i4 > 0) {
                        this.f.a(bArr, i2, iA);
                    }
                    if (this.f.a(i3, i4 < 0 ? -i4 : 0)) {
                        Pair<q, Long> pairA = a(this.f);
                        this.a.a((q) pairA.first);
                        this.d = ((Long) pairA.second).longValue();
                        this.c = true;
                    }
                }
                if (this.c && (i3 == 184 || i3 == 0)) {
                    int i5 = iC - iA;
                    if (this.g) {
                        this.a.a(this.m, this.k ? 1 : 0, ((int) (this.h - this.l)) - i5, i5, null);
                        this.k = false;
                    }
                    if (i3 == 184) {
                        this.g = false;
                        this.k = true;
                    } else {
                        this.m = this.j ? this.i : this.m + this.d;
                        this.l = this.h - ((long) i5);
                        this.j = false;
                        this.g = true;
                    }
                }
                i = iA + 3;
                i2 = iA;
            }
            if (!this.c) {
                this.f.a(bArr, i2, iC);
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private static Pair<q, Long> a(a aVar) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.c, aVar.a);
        int i = bArrCopyOf[4] & 255;
        int i2 = bArrCopyOf[5] & 255;
        int i3 = (i << 4) | (i2 >> 4);
        int i4 = ((i2 & 15) << 8) | (bArrCopyOf[6] & 255);
        float f = 1.0f;
        switch ((bArrCopyOf[7] & 240) >> 4) {
            case 2:
                f = (i4 * 4) / (i3 * 3);
                break;
            case 3:
                f = (i4 * 16) / (i3 * 9);
                break;
            case 4:
                f = (i4 * 121) / (i3 * 100);
                break;
        }
        q qVarA = q.a((String) null, MimeTypes.VIDEO_MPEG2, -1, -1, -1L, i3, i4, (List<byte[]>) Collections.singletonList(bArrCopyOf), -1, f);
        long j = 0;
        int i5 = (bArrCopyOf[7] & 15) - 1;
        if (i5 >= 0 && i5 < b.length) {
            double d = b[i5];
            int i6 = aVar.b;
            int i7 = (bArrCopyOf[i6 + 9] & 96) >> 5;
            int i8 = bArrCopyOf[i6 + 9] & 31;
            if (i7 != i8) {
                d *= (((double) i7) + 1.0d) / ((double) (i8 + 1));
            }
            j = (long) (1000000.0d / d);
        }
        return Pair.create(qVarA, Long.valueOf(j));
    }
}
