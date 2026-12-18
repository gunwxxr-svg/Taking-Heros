package com.applovin.impl.adview;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class bk implements Runnable {
    final /* synthetic */ co a;
    final /* synthetic */ az b;

    bk(az azVar, co coVar) {
        this.b = azVar;
        this.a = coVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a((View) this.b.G, false, this.a.h());
    }
}
