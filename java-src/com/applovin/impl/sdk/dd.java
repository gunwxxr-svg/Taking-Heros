package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdDisplayListener;

/* JADX INFO: loaded from: classes2.dex */
class dd implements AppLovinAdDisplayListener {
    final /* synthetic */ co a;
    final /* synthetic */ MediationServiceImpl b;

    dd(MediationServiceImpl mediationServiceImpl, co coVar) {
        this.b = mediationServiceImpl;
        this.a = coVar;
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd appLovinAd) {
        this.b.b(this.a);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
    }
}
