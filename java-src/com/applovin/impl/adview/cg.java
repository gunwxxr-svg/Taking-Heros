package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class cg implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ cc b;

    cg(cc ccVar, int i) {
        this.b = ccVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.h != null) {
            this.b.h.failedToReceiveAd(this.a);
        }
    }
}
