package com.applovin.impl.adview;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: loaded from: classes2.dex */
class cf implements Runnable {
    final /* synthetic */ AppLovinAd a;
    final /* synthetic */ cc b;

    cf(cc ccVar, AppLovinAd appLovinAd) {
        this.b = ccVar;
        this.a = appLovinAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.h != null) {
            this.b.h.adReceived(this.a);
        }
    }
}
