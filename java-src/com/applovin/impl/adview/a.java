package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class a implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    a(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.s != null) {
            this.a.e.d("AppLovinAdView", "Detaching expanded ad: " + this.a.s.a());
            this.a.t = this.a.s;
            this.a.s = null;
            this.a.a(this.a.f);
        }
    }
}
