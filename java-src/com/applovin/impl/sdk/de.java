package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;

/* JADX INFO: loaded from: classes2.dex */
class de implements AppLovinAdClickListener {
    final /* synthetic */ co a;
    final /* synthetic */ MediationServiceImpl b;

    de(MediationServiceImpl mediationServiceImpl, co coVar) {
        this.b = mediationServiceImpl;
        this.a = coVar;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        this.b.c(this.a);
    }
}
