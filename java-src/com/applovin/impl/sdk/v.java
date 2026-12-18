package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class v implements Runnable {
    final /* synthetic */ t a;

    v(t tVar) {
        this.a = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a.removeClickTrackingOverlay();
    }
}
