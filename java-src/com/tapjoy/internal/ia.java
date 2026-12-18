package com.tapjoy.internal;

/* JADX INFO: loaded from: classes2.dex */
final class ia {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    ia f;
    ia g;

    ia() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    ia(ia iaVar) {
        this(iaVar.a, iaVar.b, iaVar.c);
        iaVar.d = true;
    }

    ia(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.e = false;
        this.d = true;
    }

    public final ia a() {
        ia iaVar = this.f != this ? this.f : null;
        this.g.f = this.f;
        this.f.g = this.g;
        this.f = null;
        this.g = null;
        return iaVar;
    }

    public final ia a(ia iaVar) {
        iaVar.g = this;
        iaVar.f = this.f;
        this.f.g = iaVar;
        this.f = iaVar;
        return iaVar;
    }

    public final void a(ia iaVar, int i) {
        if (!iaVar.e) {
            throw new IllegalArgumentException();
        }
        if (iaVar.c + i > 8192) {
            if (iaVar.d) {
                throw new IllegalArgumentException();
            }
            if ((iaVar.c + i) - iaVar.b > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(iaVar.a, iaVar.b, iaVar.a, 0, iaVar.c - iaVar.b);
            iaVar.c -= iaVar.b;
            iaVar.b = 0;
        }
        System.arraycopy(this.a, this.b, iaVar.a, iaVar.c, i);
        iaVar.c += i;
        this.b += i;
    }
}
