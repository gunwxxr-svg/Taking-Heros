package com.google.obf;

import android.util.Log;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class cf extends cb {
    private final dw b;
    private boolean c;
    private long d;
    private int e;
    private int f;

    public cf(ar arVar) {
        super(arVar);
        arVar.a(q.a());
        this.b = new dw(10);
    }

    @Override // com.google.obf.cb
    public void a() {
        this.c = false;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        if (z) {
            this.c = true;
            this.d = j;
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        if (this.c) {
            int iB = dwVar.b();
            if (this.f < 10) {
                int iMin = Math.min(iB, 10 - this.f);
                System.arraycopy(dwVar.a, dwVar.d(), this.b.a, this.f, iMin);
                if (iMin + this.f == 10) {
                    this.b.c(0);
                    if (73 != this.b.f() || 68 != this.b.f() || 51 != this.b.f()) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.c = false;
                        return;
                    } else {
                        this.b.d(3);
                        this.e = this.b.r() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iB, this.e - this.f);
            this.a.a(dwVar, iMin2);
            this.f = iMin2 + this.f;
        }
    }

    @Override // com.google.obf.cb
    public void b() {
        if (this.c && this.e != 0 && this.f == this.e) {
            this.a.a(this.d, 1, this.e, 0, null);
            this.c = false;
        }
    }
}
