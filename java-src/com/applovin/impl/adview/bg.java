package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bg implements Runnable {
    final /* synthetic */ ak a;
    final /* synthetic */ az b;

    bg(az azVar, ak akVar) {
        this.b = azVar;
        this.a = akVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.equals(this.b.y)) {
            this.b.m();
        } else if (this.a.equals(this.b.A)) {
            this.b.o();
        }
    }
}
