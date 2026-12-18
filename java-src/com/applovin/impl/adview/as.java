package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
class as implements Runnable {
    final /* synthetic */ ar a;

    as(ar arVar) {
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.dismiss();
    }
}
