package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes4.dex */
class bg implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ be b;

    bg(be beVar, int i) {
        this.b = beVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b.failedToReceiveAd(this.a);
    }
}
