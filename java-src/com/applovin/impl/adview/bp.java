package com.applovin.impl.adview;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;

/* JADX INFO: loaded from: classes2.dex */
class bp implements AppLovinAdClickListener {
    final /* synthetic */ az a;

    bp(az azVar) {
        this.a = azVar;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        com.applovin.impl.sdk.bz.a(this.a.b.e(), appLovinAd, this.a.sdk);
    }
}
