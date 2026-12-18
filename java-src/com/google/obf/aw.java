package com.google.obf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class aw extends av {
    private final dw b;
    private final dw c;
    private int d;
    private boolean e;
    private int f;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {
        public final List<byte[]> a;
        public final int b;
        public final float c;
        public final int d;
        public final int e;

        public a(List<byte[]> list, int i, int i2, int i3, float f) {
            this.a = list;
            this.b = i;
            this.c = f;
            this.d = i2;
            this.e = i3;
        }
    }

    public aw(ar arVar) {
        super(arVar);
        this.b = new dw(du.a);
        this.c = new dw(4);
    }

    @Override // com.google.obf.av
    protected boolean a(dw dwVar) throws av.a {
        int iF = dwVar.f();
        int i = (iF >> 4) & 15;
        int i2 = iF & 15;
        if (i2 != 7) {
            throw new av.a(new StringBuilder(39).append("Video format not supported: ").append(i2).toString());
        }
        this.f = i;
        return i != 5;
    }

    @Override // com.google.obf.av
    protected void a(dw dwVar, long j) throws s {
        int iF = dwVar.f();
        long j2 = j + (((long) dwVar.j()) * 1000);
        if (iF == 0 && !this.e) {
            dw dwVar2 = new dw(new byte[dwVar.b()]);
            dwVar.a(dwVar2.a, 0, dwVar.b());
            a aVarB = b(dwVar2);
            this.d = aVarB.b;
            this.a.a(q.a((String) null, "video/avc", -1, -1, a(), aVarB.d, aVarB.e, aVarB.a, -1, aVarB.c));
            this.e = true;
            return;
        }
        if (iF == 1) {
            byte[] bArr = this.c.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.d;
            int i2 = 0;
            while (dwVar.b() > 0) {
                dwVar.a(this.c.a, i, this.d);
                this.c.c(0);
                int iS = this.c.s();
                this.b.c(0);
                this.a.a(this.b, 4);
                this.a.a(dwVar, iS);
                i2 = i2 + 4 + iS;
            }
            this.a.a(j2, this.f == 1 ? 1 : 0, i2, 0, null);
        }
    }

    private a b(dw dwVar) throws s {
        int i;
        int i2;
        dwVar.c(4);
        int iF = (dwVar.f() & 3) + 1;
        dl.b(iF != 3);
        ArrayList arrayList = new ArrayList();
        int iF2 = dwVar.f() & 31;
        for (int i3 = 0; i3 < iF2; i3++) {
            arrayList.add(du.a(dwVar));
        }
        int iF3 = dwVar.f();
        for (int i4 = 0; i4 < iF3; i4++) {
            arrayList.add(du.a(dwVar));
        }
        float f = 1.0f;
        if (iF2 > 0) {
            dv dvVar = new dv((byte[]) arrayList.get(0));
            dvVar.a((iF + 1) * 8);
            du.b bVarA = du.a(dvVar);
            i2 = bVarA.b;
            i = bVarA.c;
            f = bVarA.d;
        } else {
            i = -1;
            i2 = -1;
        }
        return new a(arrayList, iF, i2, i, f);
    }
}
