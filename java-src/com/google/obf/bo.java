package com.google.obf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bo extends bt {
    private dp e;
    private Cdo f;
    private boolean g;

    bo() {
    }

    static boolean a(dw dwVar) {
        return dwVar.f() == 127 && dwVar.k() == 1179402563;
    }

    @Override // com.google.obf.bt
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        long jC = akVar.c();
        if (!this.b.a(akVar, this.a)) {
            return -1;
        }
        byte[] bArr = this.a.a;
        if (this.e == null) {
            this.e = new dp(bArr, 17);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 9, this.a.c());
            bArrCopyOfRange[4] = -128;
            this.c.a(q.a(null, "audio/x-flac", this.e.a(), -1, this.e.b(), this.e.f, this.e.e, Collections.singletonList(bArrCopyOfRange), null));
        } else if (bArr[0] == -1) {
            if (!this.g) {
                if (this.f != null) {
                    this.d.a(this.f.a(jC, this.e.e));
                    this.f = null;
                } else {
                    this.d.a(aq.f);
                }
                this.g = true;
            }
            this.c.a(this.a, this.a.c());
            this.a.c(0);
            this.c.a(dq.a(this.e, this.a), 1, this.a.c(), 0, null);
        } else if ((bArr[0] & 127) == 3 && this.f == null) {
            this.f = Cdo.a(this.a);
        }
        this.a.a();
        return 0;
    }
}
