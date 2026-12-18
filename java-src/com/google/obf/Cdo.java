package com.google.obf;

/* JADX INFO: renamed from: com.google.obf.do, reason: invalid class name */
/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class Cdo {
    private final long[] a;
    private final long[] b;

    public static Cdo a(dw dwVar) {
        dwVar.d(1);
        int iJ = dwVar.j() / 18;
        long[] jArr = new long[iJ];
        long[] jArr2 = new long[iJ];
        for (int i = 0; i < iJ; i++) {
            jArr[i] = dwVar.o();
            jArr2[i] = dwVar.o();
            dwVar.d(2);
        }
        return new Cdo(jArr, jArr2);
    }

    private Cdo(long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
    }

    public aq a(final long j, final long j2) {
        return new aq() { // from class: com.google.obf.do.1
            @Override // com.google.obf.aq
            public boolean a() {
                return true;
            }

            @Override // com.google.obf.aq
            public long b(long j3) {
                int iA = ea.a(Cdo.this.a, (j2 * j3) / 1000000, true, true);
                return Cdo.this.b[iA] + j;
            }
        };
    }
}
