package com.facebook.ads.internal.v.b;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class c {
    public final File a;
    public final com.facebook.ads.internal.v.b.a.c b;
    public final com.facebook.ads.internal.v.b.a.a c;

    c(File file, com.facebook.ads.internal.v.b.a.c cVar, com.facebook.ads.internal.v.b.a.a aVar) {
        this.a = file;
        this.b = cVar;
        this.c = aVar;
    }

    File a(String str) {
        return new File(this.a, this.b.a(str));
    }
}
