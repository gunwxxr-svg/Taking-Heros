package com.google.obf;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class du {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final float d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;

        public b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = f;
            this.e = z;
            this.f = z2;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = z3;
        }
    }

    public static int a(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int iA = 0;
            while (iA < i) {
                iA = a(bArr, iA, i);
                if (iA < i) {
                    if (d.length <= i3) {
                        d = Arrays.copyOf(d, d.length * 2);
                    }
                    d[i3] = iA;
                    iA += 3;
                    i3++;
                }
            }
            i2 = i - i3;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < i3) {
                int i7 = d[i4] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i7);
                int i8 = i5 + i7;
                int i9 = i8 + 1;
                bArr[i8] = 0;
                bArr[i9] = 0;
                i6 += i7 + 3;
                i4++;
                i5 = i9 + 1;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    public static void a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        for (int i2 = 0; i2 + 1 < iPosition; i2++) {
            int i3 = byteBuffer.get(i2) & 255;
            if (i == 3) {
                if (i3 == 1 && (byteBuffer.get(i2 + 1) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i2 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i3 == 0) {
                i++;
            }
            if (i3 != 0) {
                i = 0;
            }
        }
        byteBuffer.clear();
    }

    public static byte[] a(dw dwVar) {
        int iG = dwVar.g();
        int iD = dwVar.d();
        dwVar.d(iG);
        return dm.a(dwVar.a, iD, iG);
    }

    public static int b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    public static int c(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static b a(dv dvVar) {
        boolean z;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        int iC = dvVar.c(8);
        dvVar.b(16);
        int iD = dvVar.d();
        int i5 = 1;
        boolean zB = false;
        if (iC != 100 && iC != 110 && iC != 122 && iC != 244 && iC != 44 && iC != 83 && iC != 86 && iC != 118 && iC != 128 && iC != 138) {
            z = false;
        } else {
            int iD2 = dvVar.d();
            if (iD2 == 3) {
                zB = dvVar.b();
            }
            dvVar.d();
            dvVar.d();
            dvVar.b(1);
            if (dvVar.b()) {
                int i6 = iD2 != 3 ? 8 : 12;
                int i7 = 0;
                while (i7 < i6) {
                    if (dvVar.b()) {
                        a(dvVar, i7 < 6 ? 16 : 64);
                    }
                    i7++;
                }
            }
            z = zB;
            i5 = iD2;
        }
        int iD3 = dvVar.d() + 4;
        int iD4 = dvVar.d();
        int iD5 = 0;
        boolean zB2 = false;
        if (iD4 == 0) {
            iD5 = dvVar.d() + 4;
        } else if (iD4 == 1) {
            zB2 = dvVar.b();
            dvVar.e();
            dvVar.e();
            long jD = dvVar.d();
            for (int i8 = 0; i8 < jD; i8++) {
                dvVar.d();
            }
        }
        dvVar.d();
        dvVar.b(1);
        int iD6 = dvVar.d() + 1;
        int iD7 = dvVar.d() + 1;
        boolean zB3 = dvVar.b();
        int i9 = (2 - (zB3 ? 1 : 0)) * iD7;
        if (!zB3) {
            dvVar.b(1);
        }
        dvVar.b(1);
        int i10 = iD6 * 16;
        int i11 = i9 * 16;
        if (dvVar.b()) {
            int iD8 = dvVar.d();
            int iD9 = dvVar.d();
            int iD10 = dvVar.d();
            int iD11 = dvVar.d();
            if (i5 == 0) {
                i4 = 1;
                i3 = 2 - (zB3 ? 1 : 0);
            } else {
                int i12 = i5 == 3 ? 1 : 2;
                i3 = (2 - (zB3 ? 1 : 0)) * (i5 == 1 ? 2 : 1);
                i4 = i12;
            }
            i2 = i10 - (i4 * (iD8 + iD9));
            i = i11 - (i3 * (iD10 + iD11));
        } else {
            i = i11;
            i2 = i10;
        }
        float f2 = 1.0f;
        if (!dvVar.b() || !dvVar.b()) {
            f = 1.0f;
        } else {
            int iC2 = dvVar.c(8);
            if (iC2 == 255) {
                int iC3 = dvVar.c(16);
                int iC4 = dvVar.c(16);
                if (iC3 != 0 && iC4 != 0) {
                    f2 = iC3 / iC4;
                }
                f = f2;
            } else if (iC2 < b.length) {
                f = b[iC2];
            } else {
                Log.w("NalUnitUtil", new StringBuilder(46).append("Unexpected aspect_ratio_idc value: ").append(iC2).toString());
                f = 1.0f;
            }
        }
        return new b(iD, i2, i, f, z, zB3, iD3, iD4, iD5, zB2);
    }

    public static a b(dv dvVar) {
        int iD = dvVar.d();
        int iD2 = dvVar.d();
        dvVar.b(1);
        return new a(iD, iD2, dvVar.b());
    }

    public static int a(byte[] bArr, int i, int i2, boolean[] zArr) {
        boolean z;
        boolean z2;
        int i3 = i2 - i;
        dl.b(i3 >= 0);
        if (i3 != 0) {
            if (zArr != null) {
                if (zArr[0]) {
                    a(zArr);
                    return i - 3;
                }
                if (i3 > 1 && zArr[1] && bArr[i] == 1) {
                    a(zArr);
                    return i - 2;
                }
                if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
                    a(zArr);
                    return i - 1;
                }
            }
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    if (bArr[i5 - 2] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        if (zArr != null) {
                            a(zArr);
                        }
                        return i5 - 2;
                    }
                    i5 -= 2;
                }
                i5 += 3;
            }
            if (zArr != null) {
                if (i3 > 2) {
                    z = bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i2 + (-1)] == 1;
                } else if (i3 == 2) {
                    z = zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i2 + (-1)] == 1;
                } else {
                    z = zArr[1] && bArr[i2 + (-1)] == 1;
                }
                zArr[0] = z;
                if (i3 > 1) {
                    z2 = bArr[i2 + (-2)] == 0 && bArr[i2 + (-1)] == 0;
                } else {
                    z2 = zArr[2] && bArr[i2 + (-1)] == 0;
                }
                zArr[1] = z2;
                zArr[2] = bArr[i2 + (-1)] == 0;
                return i2;
            }
            return i2;
        }
        return i2;
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static int a(byte[] bArr, int i, int i2) {
        for (int i3 = i; i3 < i2 - 2; i3++) {
            if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                return i3;
            }
        }
        return i2;
    }

    private static void a(dv dvVar, int i) {
        int iE = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iE != 0) {
                iE = ((dvVar.e() + i2) + 256) % 256;
            }
            if (iE != 0) {
                i2 = iE;
            }
        }
    }
}
