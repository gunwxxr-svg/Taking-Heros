package com.google.obf;

import android.util.Pair;
import java.util.Collections;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class as extends av {
    private static final int[] b = {5500, 11000, 22000, 44000};
    private boolean c;
    private boolean d;

    public as(ar arVar) {
        super(arVar);
    }

    @Override // com.google.obf.av
    protected boolean a(dw dwVar) throws av.a {
        if (!this.c) {
            int iF = dwVar.f();
            int i = (iF >> 4) & 15;
            int i2 = (iF >> 2) & 3;
            if (i2 < 0 || i2 >= b.length) {
                throw new av.a(new StringBuilder(38).append("Invalid sample rate index: ").append(i2).toString());
            }
            if (i != 10) {
                throw new av.a(new StringBuilder(39).append("Audio format not supported: ").append(i).toString());
            }
            this.c = true;
        } else {
            dwVar.d(1);
        }
        return true;
    }

    @Override // com.google.obf.av
    protected void a(dw dwVar, long j) {
        int iF = dwVar.f();
        if (iF == 0 && !this.d) {
            byte[] bArr = new byte[dwVar.b()];
            dwVar.a(bArr, 0, bArr.length);
            Pair<Integer, Integer> pairA = dm.a(bArr);
            this.a.a(q.a(null, "audio/mp4a-latm", -1, -1, a(), ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArr), null));
            this.d = true;
            return;
        }
        if (iF == 1) {
            int iB = dwVar.b();
            this.a.a(dwVar, iB);
            this.a.a(j, 1, iB, 0, null);
        }
    }
}
