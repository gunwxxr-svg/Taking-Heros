package com.google.obf;

import com.google.android.bee7.repackaged.exoplayer.util.MimeTypes;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ck {
    private final ar a;

    public ck(ar arVar) {
        this.a = arVar;
        arVar.a(q.a(null, MimeTypes.APPLICATION_EIA608, -1, -1L, null));
    }

    public void a(long j, dw dwVar) {
        int iF;
        int iF2;
        while (dwVar.b() > 1) {
            int i = 0;
            do {
                iF = dwVar.f();
                i += iF;
            } while (iF == 255);
            int i2 = 0;
            do {
                iF2 = dwVar.f();
                i2 += iF2;
            } while (iF2 == 255);
            if (cv.a(i, i2, dwVar)) {
                this.a.a(dwVar, i2);
                this.a.a(j, 1, i2, 0, null);
            } else {
                dwVar.d(i2);
            }
        }
    }
}
