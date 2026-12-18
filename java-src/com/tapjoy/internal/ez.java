package com.tapjoy.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class ez {
    public et a;
    public volatile fh.a b;
    public int c;
    public volatile fh.a d;
    public volatile fh.a e;

    public final void a() {
        a(16);
        fh.a aVar = this.d;
        if (aVar != null) {
            this.d = null;
            aVar.b().c();
        }
    }

    public final synchronized void a(int i) {
        fh.a aVar = this.b;
        if (aVar != null && this.c < i) {
            this.c |= i;
            aVar.a("state", Integer.valueOf(this.c)).b().c();
        }
    }
}
