package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
class au implements Runnable {
    final /* synthetic */ ar a;

    au(ar arVar) {
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.g.removeView(this.a.d);
        super/*android.app.Dialog*/.dismiss();
    }
}
