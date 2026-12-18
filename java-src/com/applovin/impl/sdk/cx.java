package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;

/* JADX INFO: loaded from: classes2.dex */
class cx implements Runnable {
    final /* synthetic */ co a;
    final /* synthetic */ ct b;

    cx(ct ctVar, co coVar) {
        this.b = ctVar;
        this.a = coVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b(this.a);
        if (this.a.getType() == AppLovinAdType.REGULAR) {
            if (this.a.getSize() == AppLovinAdSize.INTERSTITIAL) {
                this.b.b.prepareInterstitialAd(this.b.e, this.b.c.getApplicationContext());
            }
        } else if (this.a.getType() == AppLovinAdType.INCENTIVIZED) {
            this.b.b.prepareIncentivizedAd(this.b.e, this.b.c.getApplicationContext());
        }
    }
}
