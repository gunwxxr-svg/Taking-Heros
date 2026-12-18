package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAd;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class k extends dw {
    k(AppLovinSdkImpl appLovinSdkImpl) {
        super(appLovinSdkImpl);
    }

    @Override // com.applovin.impl.sdk.dw
    eb a(p pVar) {
        fb fbVar = new fb(pVar, this, this.a);
        fbVar.a(true);
        return fbVar;
    }

    @Override // com.applovin.impl.sdk.dw
    p a(cn cnVar) {
        return ((s) cnVar).t();
    }

    @Override // com.applovin.impl.sdk.dw
    void a() {
        for (p pVar : p.b(this.a)) {
            if (!pVar.e()) {
                i(pVar);
            }
        }
    }

    @Override // com.applovin.impl.sdk.ax
    public void a(p pVar, int i) {
        c(pVar, i);
    }

    @Override // com.applovin.impl.sdk.dw
    void a(Object obj, cn cnVar) {
        ((AppLovinAdLoadListener) obj).adReceived((AppLovinAd) cnVar);
    }

    @Override // com.applovin.impl.sdk.dw
    void a(Object obj, p pVar, int i) {
        if (obj instanceof ax) {
            ((ax) obj).a(pVar, i);
        }
        if (obj instanceof AppLovinAdLoadListener) {
            ((AppLovinAdLoadListener) obj).failedToReceiveAd(i);
        }
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void a(LinkedHashSet linkedHashSet) {
        super.a((LinkedHashSet<p>) linkedHashSet);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ boolean a(p pVar, Object obj) {
        return super.a(pVar, obj);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        c((cn) appLovinAd);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void b(p pVar, int i) {
        super.b(pVar, i);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void b(p pVar, Object obj) {
        super.b(pVar, obj);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ boolean b(p pVar) {
        return super.b(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ cn c(p pVar) {
        return super.c(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ cn d(p pVar) {
        return super.d(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ cn e(p pVar) {
        return super.e(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ boolean f(p pVar) {
        return super.f(pVar);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void g(p pVar) {
        super.g(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ boolean h(p pVar) {
        return super.h(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void i(p pVar) {
        super.i(pVar);
    }

    @Override // com.applovin.impl.sdk.dw
    public /* bridge */ /* synthetic */ void j(p pVar) {
        super.j(pVar);
    }

    @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
    public void onNativeAdsFailedToLoad(int i) {
    }

    @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
    public void onNativeAdsLoaded(List<AppLovinNativeAd> list) {
    }
}
