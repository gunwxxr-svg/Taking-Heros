package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bs implements Runnable {
    final /* synthetic */ az a;

    bs(az azVar) {
        this.a = azVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.handleMediaError();
    }
}
