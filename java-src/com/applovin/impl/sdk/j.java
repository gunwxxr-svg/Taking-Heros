package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;

/* JADX INFO: loaded from: classes2.dex */
class j implements Runnable {
    final /* synthetic */ AppLovinAdClickListener a;
    final /* synthetic */ AppLovinAd b;
    final /* synthetic */ g c;

    j(g gVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd) {
        this.c = gVar;
        this.a = appLovinAdClickListener;
        this.b = appLovinAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.adClicked(this.b);
    }
}
