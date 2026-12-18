package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class bp implements aj {
    private bt a;

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        try {
            dw dwVar = new dw(new byte[27], 0);
            bs.b bVar = new bs.b();
            if (!bs.a(akVar, bVar, dwVar, true) || (bVar.b & 2) != 2 || bVar.i < 7) {
                return false;
            }
            dwVar.a();
            akVar.c(dwVar.a, 0, 7);
            if (bo.a(dwVar)) {
                this.a = new bo();
            } else {
                dwVar.a();
                if (!bv.a(dwVar)) {
                    return false;
                }
                this.a = new bv();
            }
            return true;
        } catch (s e) {
            return false;
        }
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        ar arVarD = alVar.d(0);
        alVar.f();
        this.a.a(alVar, arVarD);
    }

    @Override // com.google.obf.aj
    public void b() {
        this.a.b();
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        return this.a.a(akVar, aoVar);
    }
}
