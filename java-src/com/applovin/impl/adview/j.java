package com.applovin.impl.adview;

import com.applovin.sdk.AppLovinAdSize;

/* JADX INFO: loaded from: classes3.dex */
class j implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    private j(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    /* synthetic */ j(AdViewControllerImpl adViewControllerImpl, a aVar) {
        this(adViewControllerImpl);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.p != null) {
            if (this.a.l == null) {
                this.a.c.getLogger().userError("AppLovinAdView", "Unable to render advertisement for ad #" + this.a.p.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                return;
            }
            this.a.e.d("AppLovinAdView", "Rendering advertisement ad for #" + this.a.p.getAdIdNumber() + " over placement: \"" + this.a.h + "\"...");
            AdViewControllerImpl.b(this.a.l, this.a.p.getSize());
            this.a.l.a(this.a.p, this.a.h);
            if (this.a.p.getSize() == AppLovinAdSize.INTERSTITIAL || this.a.x || (this.a.p instanceof com.applovin.impl.sdk.av)) {
                return;
            }
            this.a.i = new com.applovin.impl.sdk.f(this.a.p, this.a.c);
            this.a.i.a();
            this.a.l.a(this.a.i);
        }
    }
}
