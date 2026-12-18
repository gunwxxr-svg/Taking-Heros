package com.google.obf;

import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class cm implements aj, aq {
    private al a;
    private ar b;
    private cn c;
    private int d;
    private int e;

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        return co.a(akVar) != null;
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.a = alVar;
        this.b = alVar.d(0);
        this.c = null;
        alVar.f();
    }

    @Override // com.google.obf.aj
    public void b() {
        this.e = 0;
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        if (this.c == null) {
            this.c = co.a(akVar);
            if (this.c == null) {
                throw new s("Error initializing WavHeader. Did you sniff first?");
            }
            this.d = this.c.b();
        }
        if (!this.c.f()) {
            co.a(akVar, this.c);
            this.b.a(q.a((String) null, MimeTypes.AUDIO_RAW, this.c.c(), 32768, this.c.a(), this.c.e(), this.c.d(), (List<byte[]>) null, (String) null, this.c.g()));
            this.a.a(this);
        }
        int iA = this.b.a(akVar, 32768 - this.e, true);
        if (iA != -1) {
            this.e += iA;
        }
        int i = (this.e / this.d) * this.d;
        if (i > 0) {
            long jC = akVar.c() - ((long) this.e);
            this.e -= i;
            this.b.a(this.c.b(jC), 1, i, this.e, null);
        }
        return iA == -1 ? -1 : 0;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return true;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        return this.c.a(j);
    }
}
