package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes4.dex */
class be implements AppLovinAdLoadListener {
    final /* synthetic */ bb a;
    private final AppLovinAdLoadListener b;

    be(bb bbVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a = bbVar;
        this.b = appLovinAdLoadListener;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.a.c = appLovinAd;
        if (this.b != null) {
            gh.runOnUiThread(new bf(this, appLovinAd));
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        if (this.b != null) {
            gh.runOnUiThread(new bg(this, i));
        }
    }
}
