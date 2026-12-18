package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;

/* JADX INFO: loaded from: classes2.dex */
class cy implements Runnable {
    final /* synthetic */ g a;
    final /* synthetic */ co b;
    final /* synthetic */ Activity c;
    final /* synthetic */ ct d;

    cy(ct ctVar, g gVar, co coVar, Activity activity) {
        this.d = ctVar;
        this.a = gVar;
        this.b = coVar;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        cz czVar = new cz(this);
        if (this.b.getType() == AppLovinAdType.REGULAR) {
            if (this.b.getSize() == AppLovinAdSize.INTERSTITIAL) {
                this.d.b.showInterstitialAd(this.b.d(), this.d.e, this.c, czVar);
                return;
            } else {
                this.d.d.e("MediationAdapterWrapper", "Failed to display " + this.b + ": " + this.b.getSize() + " is not a supported ad size");
                throw new IllegalArgumentException("Unsupported ad size");
            }
        }
        if (this.b.getType() == AppLovinAdType.INCENTIVIZED) {
            this.d.b.showIncentivizedAd(this.b.d(), this.d.e, this.c, czVar);
        } else {
            this.d.d.e("MediationAdapterWrapper", "Failed to display " + this.b + ": " + this.b.getType() + " is not a supported ad type");
            throw new IllegalArgumentException("Unsupported ad type");
        }
    }
}
