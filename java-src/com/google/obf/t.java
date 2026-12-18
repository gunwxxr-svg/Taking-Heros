package com.google.obf;

import com.google.android.bee7.repackaged.exoplayer.C;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final e a = new e();
    public ByteBuffer b;
    public int c;
    public int d;
    public long e;
    private final int f;

    public t(int i) {
        this.f = i;
    }

    public void a(int i) throws IllegalStateException {
        if (this.b == null) {
            this.b = b(i);
            return;
        }
        int iCapacity = this.b.capacity();
        int iPosition = this.b.position();
        int i2 = iPosition + i;
        if (iCapacity < i2) {
            ByteBuffer byteBufferB = b(i2);
            if (iPosition > 0) {
                this.b.position(0);
                this.b.limit(iPosition);
                byteBufferB.put(this.b);
            }
            this.b = byteBufferB;
        }
    }

    public boolean a() {
        return (this.d & 2) != 0;
    }

    public boolean b() {
        return (this.d & C.SAMPLE_FLAG_DECODE_ONLY) != 0;
    }

    public boolean c() {
        return (this.d & 1) != 0;
    }

    public void d() {
        if (this.b != null) {
            this.b.clear();
        }
    }

    private ByteBuffer b(int i) {
        if (this.f == 1) {
            return ByteBuffer.allocate(i);
        }
        if (this.f == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        throw new IllegalStateException(new StringBuilder(44).append("Buffer too small (").append(this.b == null ? 0 : this.b.capacity()).append(" < ").append(i).append(")").toString());
    }
}
