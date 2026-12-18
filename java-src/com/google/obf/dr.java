package com.google.obf;

import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dr {
    private int a;
    private long[] b;

    public dr() {
        this(32);
    }

    public dr(int i) {
        this.b = new long[i];
    }

    public void a(long j) {
        if (this.a == this.b.length) {
            this.b = Arrays.copyOf(this.b, this.a * 2);
        }
        long[] jArr = this.b;
        int i = this.a;
        this.a = i + 1;
        jArr[i] = j;
    }

    public long a(int i) {
        if (i < 0 || i >= this.a) {
            throw new IndexOutOfBoundsException(new StringBuilder(45).append("Invalid size ").append(i).append(", size is ").append(this.a).toString());
        }
        return this.b[i];
    }

    public int a() {
        return this.a;
    }
}
