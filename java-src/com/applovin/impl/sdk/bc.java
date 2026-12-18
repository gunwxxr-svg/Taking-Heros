package com.applovin.impl.sdk;

import android.content.Context;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes4.dex */
class bc implements Runnable {
    final /* synthetic */ s a;
    final /* synthetic */ Context b;
    final /* synthetic */ AppLovinAdRewardListener c;
    final /* synthetic */ AppLovinAdVideoPlaybackListener d;
    final /* synthetic */ AppLovinAdDisplayListener e;
    final /* synthetic */ AppLovinAdClickListener f;
    final /* synthetic */ bb g;

    bc(bb bbVar, s sVar, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        this.g = bbVar;
        this.a = sVar;
        this.b = context;
        this.c = appLovinAdRewardListener;
        this.d = appLovinAdVideoPlaybackListener;
        this.e = appLovinAdDisplayListener;
        this.f = appLovinAdClickListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppLovinAd appLovinAdA = gh.a((AppLovinAd) this.a, (AppLovinSdk) this.g.a);
        if (appLovinAdA == null) {
            this.g.a(this.a, this.d, this.e);
            return;
        }
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(this.g.a, this.b);
        bh bhVar = new bh(this.g, this.b, this.c, this.d, this.e, this.f, null);
        appLovinInterstitialAdDialogCreate.setAdDisplayListener(bhVar);
        appLovinInterstitialAdDialogCreate.setAdVideoPlaybackListener(bhVar);
        appLovinInterstitialAdDialogCreate.setAdClickListener(bhVar);
        appLovinInterstitialAdDialogCreate.showAndRender(appLovinAdA, this.g.d);
        this.g.k = new SoftReference(appLovinInterstitialAdDialogCreate);
        if (appLovinAdA instanceof ar) {
            this.g.a((ar) appLovinAdA, (AppLovinAdRewardListener) bhVar);
        }
    }
}
