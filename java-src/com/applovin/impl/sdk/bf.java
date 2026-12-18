package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: loaded from: classes4.dex */
class bf implements Runnable {
    final /* synthetic */ AppLovinAd a;
    final /* synthetic */ be b;

    bf(be beVar, AppLovinAd appLovinAd) {
        this.b = beVar;
        this.a = appLovinAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b.adReceived(this.a);
    }
}
