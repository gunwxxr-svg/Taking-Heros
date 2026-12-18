package okio.hyprmx;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class d {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    d f;
    d g;

    d() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    d(d dVar) {
        this(dVar.a, dVar.b, dVar.c);
        dVar.d = true;
    }

    d(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.e = false;
        this.d = true;
    }

    @Nullable
    public final d a() {
        d dVar = this.f != this ? this.f : null;
        this.g.f = this.f;
        this.f.g = this.g;
        this.f = null;
        this.g = null;
        return dVar;
    }

    public final d a(d dVar) {
        dVar.g = this;
        dVar.f = this.f;
        this.f.g = dVar;
        this.f = dVar;
        return dVar;
    }

    public final void a(d dVar, int i) {
        if (!dVar.e) {
            throw new IllegalArgumentException();
        }
        if (dVar.c + i > 8192) {
            if (dVar.d) {
                throw new IllegalArgumentException();
            }
            if ((dVar.c + i) - dVar.b > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(dVar.a, dVar.b, dVar.a, 0, dVar.c - dVar.b);
            dVar.c -= dVar.b;
            dVar.b = 0;
        }
        System.arraycopy(this.a, this.b, dVar.a, dVar.c, i);
        dVar.c += i;
        this.b += i;
    }
}
