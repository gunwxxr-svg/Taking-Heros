package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes3.dex */
class h implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    private h(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    /* synthetic */ h(AdViewControllerImpl adViewControllerImpl, a aVar) {
        this(adViewControllerImpl);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.l != null) {
            this.a.l.setVisibility(8);
        }
    }
}
