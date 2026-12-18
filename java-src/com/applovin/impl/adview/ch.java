package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class ch implements Runnable {
    final /* synthetic */ cc a;

    ch(cc ccVar) {
        this.a = ccVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.n.dismiss();
    }
}
