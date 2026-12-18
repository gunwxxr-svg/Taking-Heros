package com.applovin.impl.sdk;

import android.net.Uri;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.AdViewControllerImpl;
import com.applovin.sdk.AppLovinPostbackListener;

/* JADX INFO: loaded from: classes2.dex */
class t implements AppLovinPostbackListener {
    final /* synthetic */ AdViewControllerImpl a;
    final /* synthetic */ Uri b;
    final /* synthetic */ ar c;
    final /* synthetic */ AppLovinAdView d;
    final /* synthetic */ AppLovinAdServiceImpl e;

    t(AppLovinAdServiceImpl appLovinAdServiceImpl, AdViewControllerImpl adViewControllerImpl, Uri uri, ar arVar, AppLovinAdView appLovinAdView) {
        this.e = appLovinAdServiceImpl;
        this.a = adViewControllerImpl;
        this.b = uri;
        this.c = arVar;
        this.d = appLovinAdView;
    }

    @Override // com.applovin.sdk.AppLovinPostbackListener
    public void onPostbackFailure(String str, int i) {
        this.e.c.post(new v(this));
    }

    @Override // com.applovin.sdk.AppLovinPostbackListener
    public void onPostbackSuccess(String str) {
        this.e.c.post(new u(this));
    }
}
