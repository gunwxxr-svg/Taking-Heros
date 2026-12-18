package com.facebook.ads.internal.w.c;

import android.support.annotation.NonNull;
import java.io.BufferedInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class e extends BufferedInputStream {
    private int a;
    private boolean b;
    private int c;

    public e(InputStream inputStream) {
        super(inputStream);
        this.c = Integer.MAX_VALUE;
    }

    public boolean a() {
        return this.b;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.c = i;
        super.mark(i);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.a + 1 > this.c) {
            this.b = true;
            return -1;
        }
        this.a++;
        return super.read();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr) {
        if (this.a + bArr.length <= this.c) {
            return super.read(bArr);
        }
        this.b = true;
        return -1;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        if (this.a + i2 > this.c) {
            this.b = true;
            i3 = -1;
        } else {
            i3 = super.read(bArr, i, i2);
            this.a += i3;
        }
        return i3;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        this.c = Integer.MAX_VALUE;
        super.reset();
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        long jSkip;
        if (((long) this.a) + j > this.c) {
            this.b = true;
            jSkip = 0;
        } else {
            this.a = (int) (((long) this.a) + j);
            jSkip = super.skip(j);
        }
        return jSkip;
    }
}
