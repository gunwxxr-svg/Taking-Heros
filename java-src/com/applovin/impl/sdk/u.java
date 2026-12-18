package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class u implements Runnable {
    final /* synthetic */ t a;

    u(t tVar) {
        this.a = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.a.isForegroundClickInvalidated()) {
            return;
        }
        this.a.e.a(this.a.b, this.a.c, this.a.d, this.a.a);
    }
}
