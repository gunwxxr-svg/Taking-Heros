package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
class at implements Runnable {
    final /* synthetic */ ar a;

    at(ar arVar) {
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.dismiss();
    }
}
