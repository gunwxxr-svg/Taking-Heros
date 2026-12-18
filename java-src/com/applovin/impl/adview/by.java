package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class by implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ int b;
    final /* synthetic */ bx c;

    by(bx bxVar, int i, int i2) {
        this.c = bxVar;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a.logger.e("InterActivity", "Video view error (" + this.a + "," + this.b + ").");
        this.c.a.handleMediaError();
    }
}
