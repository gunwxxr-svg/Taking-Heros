package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ba implements az.a {
    private final long[] a;
    private final long[] b;
    private final long c;

    public static ba a(dt dtVar, dw dwVar, long j, long j2) {
        int iS;
        dwVar.d(10);
        int iM = dwVar.m();
        if (iM <= 0) {
            return null;
        }
        int i = dtVar.d;
        long jA = ea.a(iM, ((long) (i >= 32000 ? 1152 : 576)) * 1000000, i);
        int iG = dwVar.g();
        int iG2 = dwVar.g();
        int iG3 = dwVar.g();
        dwVar.d(2);
        long j3 = j + ((long) dtVar.c);
        long[] jArr = new long[iG + 1];
        long[] jArr2 = new long[iG + 1];
        jArr[0] = 0;
        jArr2[0] = j3;
        for (int i2 = 1; i2 < jArr.length; i2++) {
            switch (iG3) {
                case 1:
                    iS = dwVar.f();
                    break;
                case 2:
                    iS = dwVar.g();
                    break;
                case 3:
                    iS = dwVar.j();
                    break;
                case 4:
                    iS = dwVar.s();
                    break;
                default:
                    return null;
            }
            j3 += (long) (iS * iG2);
            jArr[i2] = (((long) i2) * jA) / ((long) iG);
            jArr2[i2] = j2 == -1 ? j3 : Math.min(j2, j3);
        }
        return new ba(jArr, jArr2, jA);
    }

    private ba(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return true;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        return this.b[ea.a(this.a, j, true, true)];
    }

    @Override // com.google.obf.az.a
    public long a(long j) {
        return this.a[ea.a(this.b, j, true, true)];
    }

    @Override // com.google.obf.az.a
    public long b() {
        return this.c;
    }
}
