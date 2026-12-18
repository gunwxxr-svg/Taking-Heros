package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
final class hz implements hv {
    public final ht a = new ht();
    public final ie b;
    boolean c;

    hz(ie ieVar) {
        if (ieVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.b = ieVar;
    }

    @Override // com.tapjoy.internal.ie
    public final long b(ht htVar, long j) {
        if (htVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.a.b(htVar, Math.min(j, this.a.b));
    }

    @Override // com.tapjoy.internal.hv
    public final boolean b() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.b() && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.tapjoy.internal.hv
    public final byte c() throws EOFException {
        a(1L);
        return this.a.c();
    }

    @Override // com.tapjoy.internal.hv
    public final hw b(long j) throws EOFException {
        a(j);
        return this.a.b(j);
    }

    @Override // com.tapjoy.internal.hv
    public final String c(long j) throws EOFException {
        a(j);
        return this.a.c(j);
    }

    @Override // com.tapjoy.internal.hv
    public final int e() throws EOFException {
        a(4L);
        return ig.a(this.a.d());
    }

    @Override // com.tapjoy.internal.hv
    public final long f() throws EOFException {
        a(8L);
        return this.a.f();
    }

    @Override // com.tapjoy.internal.hv
    public final void d(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.b == 0 && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.b);
            this.a.d(jMin);
            j -= jMin;
        }
    }

    @Override // com.tapjoy.internal.ie, java.lang.AutoCloseable
    public final void close() {
        if (!this.c) {
            this.c = true;
            this.b.close();
            ht htVar = this.a;
            try {
                htVar.d(htVar.b);
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a A[RETURN] */
    @Override // com.tapjoy.internal.hv
    public final void a(long j) throws EOFException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < j) {
            if (this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                z = false;
                if (!z) {
                    throw new EOFException();
                }
            }
        }
        z = true;
        if (!z) {
            throw new EOFException();
        }
    }
}
