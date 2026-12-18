package com.google.obf;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class bg implements aj {
    private static final int a = ea.c("seig");
    private static final byte[] b = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private final int c;
    private final bk d;
    private final SparseArray<a> e;
    private final dw f;
    private final dw g;
    private final dw h;
    private final dw i;
    private final byte[] j;
    private final Stack<bc.a> k;
    private int l;
    private int m;
    private long n;
    private int o;
    private dw p;
    private long q;
    private a r;
    private int s;
    private int t;
    private int u;
    private al v;
    private boolean w;

    public bg() {
        this(0);
    }

    public bg(int i) {
        this(i, null);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {
        public final bm a = new bm();
        public final ar b;
        public bk c;
        public be d;
        public int e;

        public a(ar arVar) {
            this.b = arVar;
        }

        public void a(bk bkVar, be beVar) {
            this.c = (bk) dl.a(bkVar);
            this.d = (be) dl.a(beVar);
            this.b.a(bkVar.l);
            a();
        }

        public void a() {
            this.a.a();
            this.e = 0;
        }
    }

    public bg(int i, bk bkVar) {
        this.d = bkVar;
        this.c = (bkVar != null ? 4 : 0) | i;
        this.i = new dw(16);
        this.f = new dw(du.a);
        this.g = new dw(4);
        this.h = new dw(1);
        this.j = new byte[16];
        this.k = new Stack<>();
        this.e = new SparseArray<>();
        a();
    }

    @Override // com.google.obf.aj
    public final boolean a(ak akVar) throws InterruptedException, IOException {
        return bj.a(akVar);
    }

    @Override // com.google.obf.aj
    public final void a(al alVar) {
        this.v = alVar;
        if (this.d != null) {
            a aVar = new a(alVar.d(0));
            aVar.a(this.d, new be(0, 0, 0, 0));
            this.e.put(0, aVar);
            this.v.f();
        }
    }

    @Override // com.google.obf.aj
    public final void b() {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.valueAt(i).a();
        }
        this.k.clear();
        a();
    }

    @Override // com.google.obf.aj
    public final void c() {
    }

    @Override // com.google.obf.aj
    public final int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        while (true) {
            switch (this.l) {
                case 0:
                    if (!b(akVar)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    c(akVar);
                    break;
                case 2:
                    d(akVar);
                    break;
                default:
                    if (e(akVar)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    private void a() {
        this.l = 0;
        this.o = 0;
    }

    private boolean b(ak akVar) throws InterruptedException, IOException {
        if (this.o == 0) {
            if (!akVar.a(this.i.a, 0, 8, true)) {
                return false;
            }
            this.o = 8;
            this.i.c(0);
            this.n = this.i.k();
            this.m = this.i.m();
        }
        if (this.n == 1) {
            akVar.b(this.i.a, 8, 8);
            this.o += 8;
            this.n = this.i.u();
        }
        if (this.n < this.o) {
            throw new s("Atom size less than header length (unsupported).");
        }
        long jC = akVar.c() - ((long) this.o);
        if (this.m == bc.K) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                bm bmVar = this.e.valueAt(i).a;
                bmVar.c = jC;
                bmVar.b = jC;
            }
        }
        if (this.m == bc.h) {
            this.r = null;
            this.q = this.n + jC;
            if (!this.w) {
                this.v.a(aq.f);
                this.w = true;
            }
            this.l = 2;
            return true;
        }
        if (b(this.m)) {
            long jC2 = (akVar.c() + this.n) - 8;
            this.k.add(new bc.a(this.m, jC2));
            if (this.n == this.o) {
                a(jC2);
            } else {
                a();
            }
        } else if (a(this.m)) {
            if (this.o != 8) {
                throw new s("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.n > 2147483647L) {
                throw new s("Leaf atom with length > 2147483647 (unsupported).");
            }
            this.p = new dw((int) this.n);
            System.arraycopy(this.i.a, 0, this.p.a, 0, 8);
            this.l = 1;
        } else {
            if (this.n > 2147483647L) {
                throw new s("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.p = null;
            this.l = 1;
        }
        return true;
    }

    private void c(ak akVar) throws InterruptedException, IOException {
        int i = ((int) this.n) - this.o;
        if (this.p != null) {
            akVar.b(this.p.a, 8, i);
            a(new bc.b(this.m, this.p), akVar.c());
        } else {
            akVar.b(i);
        }
        a(akVar.c());
    }

    private void a(long j) throws s {
        while (!this.k.isEmpty() && this.k.peek().aP == j) {
            a(this.k.pop());
        }
        a();
    }

    private void a(bc.b bVar, long j) throws s {
        if (!this.k.isEmpty()) {
            this.k.peek().a(bVar);
            return;
        }
        if (bVar.aO == bc.A) {
            this.v.a(b(bVar.aP, j));
            this.w = true;
        } else if (bVar.aO == bc.aF) {
            a(bVar.aP, j);
        }
    }

    private void a(bc.a aVar) throws s {
        if (aVar.aO == bc.B) {
            b(aVar);
        } else if (aVar.aO == bc.K) {
            c(aVar);
        } else if (!this.k.isEmpty()) {
            this.k.peek().a(aVar);
        }
    }

    private void b(bc.a aVar) {
        bk bkVarA;
        dl.b(this.d == null, "Unexpected moov box.");
        ab.a aVarA = a(aVar.aQ);
        if (aVarA != null) {
            this.v.a(aVarA);
        }
        bc.a aVarE = aVar.e(bc.M);
        SparseArray sparseArray = new SparseArray();
        long jB = -1;
        int size = aVarE.aQ.size();
        for (int i = 0; i < size; i++) {
            bc.b bVar = aVarE.aQ.get(i);
            if (bVar.aO == bc.y) {
                Pair<Integer, be> pairA = a(bVar.aP);
                sparseArray.put(((Integer) pairA.first).intValue(), (be) pairA.second);
            } else if (bVar.aO == bc.N) {
                jB = b(bVar.aP);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.aR.size();
        for (int i2 = 0; i2 < size2; i2++) {
            bc.a aVar2 = aVar.aR.get(i2);
            if (aVar2.aO == bc.D && (bkVarA = bd.a(aVar2, aVar.d(bc.C), jB, false)) != null) {
                sparseArray2.put(bkVarA.g, bkVarA);
            }
        }
        int size3 = sparseArray2.size();
        if (this.e.size() == 0) {
            for (int i3 = 0; i3 < size3; i3++) {
                this.e.put(((bk) sparseArray2.valueAt(i3)).g, new a(this.v.d(i3)));
            }
            this.v.f();
        } else {
            dl.b(this.e.size() == size3);
        }
        for (int i4 = 0; i4 < size3; i4++) {
            bk bkVar = (bk) sparseArray2.valueAt(i4);
            this.e.get(bkVar.g).a(bkVar, (be) sparseArray.get(bkVar.g));
        }
    }

    private void c(bc.a aVar) throws s {
        a(aVar, this.e, this.c, this.j);
        ab.a aVarA = a(aVar.aQ);
        if (aVarA != null) {
            this.v.a(aVarA);
        }
    }

    private static Pair<Integer, be> a(dw dwVar) {
        dwVar.c(12);
        return Pair.create(Integer.valueOf(dwVar.m()), new be(dwVar.s() - 1, dwVar.s(), dwVar.s(), dwVar.m()));
    }

    private static long b(dw dwVar) {
        dwVar.c(8);
        return bc.a(dwVar.m()) == 0 ? dwVar.k() : dwVar.u();
    }

    private static void a(bc.a aVar, SparseArray<a> sparseArray, int i, byte[] bArr) throws s {
        int size = aVar.aR.size();
        for (int i2 = 0; i2 < size; i2++) {
            bc.a aVar2 = aVar.aR.get(i2);
            if (aVar2.aO == bc.L) {
                b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    private static void b(bc.a aVar, SparseArray<a> sparseArray, int i, byte[] bArr) throws s {
        if (aVar.f(bc.z) != 1) {
            throw new s("Trun count in traf != 1 (unsupported).");
        }
        a aVarA = a(aVar.d(bc.x).aP, sparseArray, i);
        if (aVarA != null) {
            bm bmVar = aVarA.a;
            long jC = bmVar.o;
            aVarA.a();
            if (aVar.d(bc.w) != null && (i & 2) == 0) {
                jC = c(aVar.d(bc.w).aP);
            }
            a(aVarA, jC, i, aVar.d(bc.z).aP);
            bc.b bVarD = aVar.d(bc.ac);
            if (bVarD != null) {
                a(aVarA.c.m[bmVar.a.a], bVarD.aP, bmVar);
            }
            bc.b bVarD2 = aVar.d(bc.ad);
            if (bVarD2 != null) {
                a(bVarD2.aP, bmVar);
            }
            bc.b bVarD3 = aVar.d(bc.ah);
            if (bVarD3 != null) {
                b(bVarD3.aP, bmVar);
            }
            bc.b bVarD4 = aVar.d(bc.ae);
            bc.b bVarD5 = aVar.d(bc.af);
            if (bVarD4 != null && bVarD5 != null) {
                a(bVarD4.aP, bVarD5.aP, bmVar);
            }
            int size = aVar.aQ.size();
            for (int i2 = 0; i2 < size; i2++) {
                bc.b bVar = aVar.aQ.get(i2);
                if (bVar.aO == bc.ag) {
                    a(bVar.aP, bmVar, bArr);
                }
            }
        }
    }

    private static void a(bl blVar, dw dwVar, bm bmVar) throws s {
        int i;
        int i2 = blVar.b;
        dwVar.c(8);
        if ((bc.b(dwVar.m()) & 1) == 1) {
            dwVar.d(8);
        }
        int iF = dwVar.f();
        int iS = dwVar.s();
        if (iS != bmVar.d) {
            throw new s(new StringBuilder(41).append("Length mismatch: ").append(iS).append(", ").append(bmVar.d).toString());
        }
        if (iF == 0) {
            boolean[] zArr = bmVar.j;
            int i3 = 0;
            i = 0;
            while (i3 < iS) {
                int iF2 = dwVar.f();
                int i4 = i + iF2;
                zArr[i3] = iF2 > i2;
                i3++;
                i = i4;
            }
        } else {
            boolean z = iF > i2;
            i = (iF * iS) + 0;
            Arrays.fill(bmVar.j, 0, iS, z);
        }
        bmVar.b(i);
    }

    private static void a(dw dwVar, bm bmVar) throws s {
        dwVar.c(8);
        int iM = dwVar.m();
        if ((bc.b(iM) & 1) == 1) {
            dwVar.d(8);
        }
        int iS = dwVar.s();
        if (iS != 1) {
            throw new s(new StringBuilder(40).append("Unexpected saio entry count: ").append(iS).toString());
        }
        int iA = bc.a(iM);
        bmVar.c = (iA == 0 ? dwVar.k() : dwVar.u()) + bmVar.c;
    }

    private static a a(dw dwVar, SparseArray<a> sparseArray, int i) {
        dwVar.c(8);
        int iB = bc.b(dwVar.m());
        int iM = dwVar.m();
        if ((i & 4) != 0) {
            iM = 0;
        }
        a aVar = sparseArray.get(iM);
        if (aVar == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jU = dwVar.u();
            aVar.a.b = jU;
            aVar.a.c = jU;
        }
        be beVar = aVar.d;
        aVar.a.a = new be((iB & 2) != 0 ? dwVar.s() - 1 : beVar.a, (iB & 8) != 0 ? dwVar.s() : beVar.b, (iB & 16) != 0 ? dwVar.s() : beVar.c, (iB & 32) != 0 ? dwVar.s() : beVar.d);
        return aVar;
    }

    private static long c(dw dwVar) {
        dwVar.c(8);
        return bc.a(dwVar.m()) == 1 ? dwVar.u() : dwVar.k();
    }

    private static void a(a aVar, long j, int i, dw dwVar) {
        long jA;
        int iM;
        dwVar.c(8);
        int iB = bc.b(dwVar.m());
        bk bkVar = aVar.c;
        bm bmVar = aVar.a;
        be beVar = bmVar.a;
        int iS = dwVar.s();
        if ((iB & 1) != 0) {
            bmVar.b += (long) dwVar.m();
        }
        boolean z = (iB & 4) != 0;
        int iS2 = beVar.d;
        if (z) {
            iS2 = dwVar.s();
        }
        boolean z2 = (iB & 256) != 0;
        boolean z3 = (iB & 512) != 0;
        boolean z4 = (iB & 1024) != 0;
        boolean z5 = (iB & 2048) != 0;
        if (bkVar.n == null || bkVar.n.length != 1 || bkVar.n[0] != 0) {
            jA = 0;
        } else {
            jA = ea.a(bkVar.o[0], 1000L, bkVar.i);
        }
        bmVar.a(iS);
        int[] iArr = bmVar.e;
        int[] iArr2 = bmVar.f;
        long[] jArr = bmVar.g;
        boolean[] zArr = bmVar.h;
        long j2 = bkVar.i;
        boolean z6 = bkVar.h == bk.a && (i & 1) != 0;
        int i2 = 0;
        long j3 = j;
        while (i2 < iS) {
            int iS3 = z2 ? dwVar.s() : beVar.b;
            int iS4 = z3 ? dwVar.s() : beVar.c;
            if (i2 == 0 && z) {
                iM = iS2;
            } else {
                iM = z4 ? dwVar.m() : beVar.d;
            }
            if (z5) {
                iArr2[i2] = (int) (((long) (dwVar.m() * 1000)) / j2);
            } else {
                iArr2[i2] = 0;
            }
            jArr[i2] = ea.a(j3, 1000L, j2) - jA;
            iArr[i2] = iS4;
            zArr[i2] = ((iM >> 16) & 1) == 0 && (!z6 || i2 == 0);
            j3 += (long) iS3;
            i2++;
        }
        bmVar.o = j3;
    }

    private static void a(dw dwVar, bm bmVar, byte[] bArr) throws s {
        dwVar.c(8);
        dwVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, b)) {
            a(dwVar, 16, bmVar);
        }
    }

    private static void b(dw dwVar, bm bmVar) throws s {
        a(dwVar, 0, bmVar);
    }

    private static void a(dw dwVar, int i, bm bmVar) throws s {
        dwVar.c(i + 8);
        int iB = bc.b(dwVar.m());
        if ((iB & 1) != 0) {
            throw new s("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iB & 2) != 0;
        int iS = dwVar.s();
        if (iS != bmVar.d) {
            throw new s(new StringBuilder(41).append("Length mismatch: ").append(iS).append(", ").append(bmVar.d).toString());
        }
        Arrays.fill(bmVar.j, 0, iS, z);
        bmVar.b(dwVar.b());
        bmVar.a(dwVar);
    }

    private static void a(dw dwVar, dw dwVar2, bm bmVar) throws s {
        dwVar.c(8);
        int iM = dwVar.m();
        if (dwVar.m() == a) {
            if (bc.a(iM) == 1) {
                dwVar.d(4);
            }
            if (dwVar.m() != 1) {
                throw new s("Entry count in sbgp != 1 (unsupported).");
            }
            dwVar2.c(8);
            int iM2 = dwVar2.m();
            if (dwVar2.m() == a) {
                int iA = bc.a(iM2);
                if (iA == 1) {
                    if (dwVar2.k() == 0) {
                        throw new s("Variable length decription in sgpd found (unsupported)");
                    }
                } else if (iA >= 2) {
                    dwVar2.d(4);
                }
                if (dwVar2.k() != 1) {
                    throw new s("Entry count in sgpd != 1 (unsupported).");
                }
                dwVar2.d(2);
                boolean z = dwVar2.f() == 1;
                if (z) {
                    int iF = dwVar2.f();
                    byte[] bArr = new byte[16];
                    dwVar2.a(bArr, 0, bArr.length);
                    bmVar.i = true;
                    bmVar.n = new bl(z, iF, bArr);
                }
            }
        }
    }

    protected void a(dw dwVar, long j) throws s {
    }

    private static af b(dw dwVar, long j) throws s {
        long jU;
        long jU2;
        dwVar.c(8);
        int iA = bc.a(dwVar.m());
        dwVar.d(4);
        long jK = dwVar.k();
        if (iA == 0) {
            jU = dwVar.k();
            jU2 = dwVar.k() + j;
        } else {
            jU = dwVar.u();
            jU2 = dwVar.u() + j;
        }
        dwVar.d(2);
        int iG = dwVar.g();
        int[] iArr = new int[iG];
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        long[] jArr3 = new long[iG];
        long jA = ea.a(jU, 1000000L, jK);
        int i = 0;
        long j2 = jU2;
        while (i < iG) {
            int iM = dwVar.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw new s("Unhandled indirect reference");
            }
            long jK2 = dwVar.k();
            iArr[i] = iM & Integer.MAX_VALUE;
            jArr[i] = j2;
            jArr3[i] = jA;
            jU += jK2;
            long jA2 = ea.a(jU, 1000000L, jK);
            jArr2[i] = jA2 - jArr3[i];
            dwVar.d(4);
            j2 += (long) iArr[i];
            i++;
            jA = jA2;
        }
        return new af(iArr, jArr, jArr2, jArr3);
    }

    private void d(ak akVar) throws InterruptedException, IOException {
        a aVarValueAt;
        a aVar = null;
        long j = Long.MAX_VALUE;
        int size = this.e.size();
        int i = 0;
        while (i < size) {
            bm bmVar = this.e.valueAt(i).a;
            if (!bmVar.m || bmVar.c >= j) {
                aVarValueAt = aVar;
            } else {
                j = bmVar.c;
                aVarValueAt = this.e.valueAt(i);
            }
            i++;
            aVar = aVarValueAt;
        }
        if (aVar == null) {
            this.l = 3;
            return;
        }
        int iC = (int) (j - akVar.c());
        if (iC < 0) {
            throw new s("Offset to encryption data was negative.");
        }
        akVar.b(iC);
        aVar.a.a(akVar);
    }

    private boolean e(ak akVar) throws InterruptedException, IOException {
        byte[] bArr;
        if (this.l == 3) {
            if (this.r == null) {
                this.r = a(this.e);
                if (this.r == null) {
                    int iC = (int) (this.q - akVar.c());
                    if (iC < 0) {
                        throw new s("Offset to end of mdat was negative.");
                    }
                    akVar.b(iC);
                    a();
                    return false;
                }
                int iC2 = (int) (this.r.a.b - akVar.c());
                if (iC2 < 0) {
                    Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    iC2 = 0;
                }
                akVar.b(iC2);
            }
            this.s = this.r.a.e[this.r.e];
            if (this.r.a.i) {
                this.t = a(this.r);
                this.s += this.t;
            } else {
                this.t = 0;
            }
            this.l = 4;
            this.u = 0;
        }
        bm bmVar = this.r.a;
        bk bkVar = this.r.c;
        ar arVar = this.r.b;
        int i = this.r.e;
        if (bkVar.p != -1) {
            byte[] bArr2 = this.g.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i2 = bkVar.p;
            int i3 = 4 - bkVar.p;
            while (this.t < this.s) {
                if (this.u == 0) {
                    akVar.b(this.g.a, i3, i2);
                    this.g.c(0);
                    this.u = this.g.s();
                    this.f.c(0);
                    arVar.a(this.f, 4);
                    this.t += 4;
                    this.s += i3;
                } else {
                    int iA = arVar.a(akVar, this.u, false);
                    this.t += iA;
                    this.u -= iA;
                }
            }
        } else {
            while (this.t < this.s) {
                this.t = arVar.a(akVar, this.s - this.t, false) + this.t;
            }
        }
        long jC = bmVar.c(i) * 1000;
        int i4 = (bmVar.h[i] ? 1 : 0) | (bmVar.i ? 2 : 0);
        int i5 = bmVar.a.a;
        byte[] bArr3 = null;
        if (bmVar.i) {
            if (bmVar.n != null) {
                bArr = bmVar.n.c;
            } else {
                bArr = bkVar.m[i5].c;
            }
            bArr3 = bArr;
        }
        arVar.a(jC, i4, this.s, 0, bArr3);
        this.r.e++;
        if (this.r.e == bmVar.d) {
            this.r = null;
        }
        this.l = 3;
        return true;
    }

    private static a a(SparseArray<a> sparseArray) {
        a aVar = null;
        long j = Long.MAX_VALUE;
        int size = sparseArray.size();
        int i = 0;
        while (i < size) {
            a aVarValueAt = sparseArray.valueAt(i);
            if (aVarValueAt.e == aVarValueAt.a.d) {
                aVarValueAt = aVar;
            } else {
                long j2 = aVarValueAt.a.b;
                if (j2 < j) {
                    j = j2;
                } else {
                    aVarValueAt = aVar;
                }
            }
            i++;
            aVar = aVarValueAt;
        }
        return aVar;
    }

    private int a(a aVar) {
        bl blVar;
        bm bmVar = aVar.a;
        dw dwVar = bmVar.l;
        int i = bmVar.a.a;
        if (bmVar.n != null) {
            blVar = bmVar.n;
        } else {
            blVar = aVar.c.m[i];
        }
        int i2 = blVar.b;
        boolean z = bmVar.j[aVar.e];
        this.h.a[0] = (byte) ((z ? 128 : 0) | i2);
        this.h.c(0);
        ar arVar = aVar.b;
        arVar.a(this.h, 1);
        arVar.a(dwVar, i2);
        if (!z) {
            return i2 + 1;
        }
        int iG = dwVar.g();
        dwVar.d(-2);
        int i3 = (iG * 6) + 2;
        arVar.a(dwVar, i3);
        return i2 + 1 + i3;
    }

    private static ab.a a(List<bc.b> list) {
        ab.a aVar = null;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bc.b bVar = list.get(i);
            if (bVar.aO == bc.U) {
                if (aVar == null) {
                    aVar = new ab.a();
                }
                byte[] bArr = bVar.aP.a;
                if (bi.a(bArr) == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    aVar.a(bi.a(bArr), new ab.b("video/mp4", bArr));
                }
            }
        }
        return aVar;
    }

    private static boolean a(int i) {
        return i == bc.S || i == bc.R || i == bc.C || i == bc.A || i == bc.T || i == bc.w || i == bc.x || i == bc.O || i == bc.y || i == bc.z || i == bc.U || i == bc.ac || i == bc.ad || i == bc.ah || i == bc.ae || i == bc.af || i == bc.ag || i == bc.Q || i == bc.N || i == bc.aF;
    }

    private static boolean b(int i) {
        return i == bc.B || i == bc.D || i == bc.E || i == bc.F || i == bc.G || i == bc.K || i == bc.L || i == bc.M || i == bc.P;
    }
}
