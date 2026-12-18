package com.facebook.ads.internal.v.b.a;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class g extends e {
    private final long a;

    public g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.a = j;
    }

    @Override // com.facebook.ads.internal.v.b.a.e, com.facebook.ads.internal.v.b.a.a
    public /* bridge */ /* synthetic */ void a(File file) {
        super.a(file);
    }

    @Override // com.facebook.ads.internal.v.b.a.e
    protected boolean a(File file, long j, int i) {
        return j <= this.a;
    }
}
