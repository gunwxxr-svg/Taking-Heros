package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bv implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ int b;
    final /* synthetic */ bu c;

    bv(bu buVar, int i, int i2) {
        this.c = buVar;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a.a.logger.e("InterActivity", "Media player error (" + this.a + "," + this.b + ").");
        this.c.a.a.handleMediaError();
    }
}
