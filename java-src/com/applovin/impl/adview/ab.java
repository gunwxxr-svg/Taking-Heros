package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
class ab implements Runnable {
    final /* synthetic */ com.applovin.impl.sdk.ar a;
    final /* synthetic */ n b;

    ab(n nVar, com.applovin.impl.sdk.ar arVar) {
        this.b = nVar;
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.getSettings().setMediaPlaybackRequiresUserGesture(this.a.ah());
    }
}
