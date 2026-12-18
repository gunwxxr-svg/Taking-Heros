package com.applovin.impl.adview;

import com.applovin.adview.AppLovinAdView;

/* JADX INFO: loaded from: classes3.dex */
class g implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    g(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.l lVar = null;
        if (this.a.t == null && this.a.s == null) {
            return;
        }
        if (this.a.t != null) {
            com.applovin.impl.sdk.l lVarA = this.a.t.a();
            this.a.t.dismiss();
            this.a.t = null;
            lVar = lVarA;
        } else if (this.a.s != null) {
            com.applovin.impl.sdk.l lVarA2 = this.a.s.a();
            this.a.s.dismiss();
            this.a.s = null;
            lVar = lVarA2;
        }
        com.applovin.impl.sdk.bz.b(this.a.B, lVar, (AppLovinAdView) this.a.b, this.a.c);
    }
}
