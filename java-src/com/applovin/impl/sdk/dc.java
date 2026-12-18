package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes2.dex */
class dc implements AppLovinAdLoadListener {
    final /* synthetic */ long a;
    final /* synthetic */ ct b;
    final /* synthetic */ co c;
    final /* synthetic */ AppLovinAdLoadListener d;
    final /* synthetic */ MediationServiceImpl e;

    dc(MediationServiceImpl mediationServiceImpl, long j, ct ctVar, co coVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.e = mediationServiceImpl;
        this.a = j;
        this.b = ctVar;
        this.c = coVar;
        this.d = appLovinAdLoadListener;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        synchronized (this.e.d) {
            this.e.f = this.b.a();
            this.e.e = jCurrentTimeMillis;
        }
        f.a(this.c, this.e.a);
        f.a(jCurrentTimeMillis, this.c, this.e.a);
        if (((Boolean) this.e.a.get(ee.dG)).booleanValue()) {
            this.e.c.a(this.b);
        }
        this.e.a(appLovinAd, this.d);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        this.e.a(this.c, i, this.d);
    }
}
