package com.tapjoy.internal;

/* JADX INFO: loaded from: classes.dex */
final class hy implements hu {
    public final ht a = new ht();
    public final id b;
    boolean c;

    hy(id idVar) {
        if (idVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.b = idVar;
    }

    @Override // com.tapjoy.internal.id
    public final void a(ht htVar, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(htVar, j);
        b();
    }

    @Override // com.tapjoy.internal.hu
    public final hu b(hw hwVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(hwVar);
        return b();
    }

    @Override // com.tapjoy.internal.hu
    public final hu b(String str) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(str);
        return b();
    }

    @Override // com.tapjoy.internal.hu
    public final hu e(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.e(i);
        return b();
    }

    @Override // com.tapjoy.internal.hu
    public final hu d(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.d(i);
        return b();
    }

    @Override // com.tapjoy.internal.hu
    public final hu f(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.f(j);
        return b();
    }

    private hu b() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ht htVar = this.a;
        long j = htVar.b;
        if (j == 0) {
            j = 0;
        } else {
            ia iaVar = htVar.a.g;
            if (iaVar.c < 8192 && iaVar.e) {
                j -= (long) (iaVar.c - iaVar.b);
            }
        }
        if (j > 0) {
            this.b.a(this.a, j);
        }
        return this;
    }

    @Override // com.tapjoy.internal.hu
    public final hu a() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long j = this.a.b;
        if (j > 0) {
            this.b.a(this.a, j);
        }
        return this;
    }

    @Override // com.tapjoy.internal.id, java.io.Flushable
    public final void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b > 0) {
            this.b.a(this.a, this.a.b);
        }
        this.b.flush();
    }

    @Override // com.tapjoy.internal.id, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.ie
    public final void close() throws Throwable {
        if (!this.c) {
            Throwable th = null;
            try {
                if (this.a.b > 0) {
                    this.b.a(this.a, this.a.b);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.c = true;
            if (th != null) {
                ig.a(th);
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
