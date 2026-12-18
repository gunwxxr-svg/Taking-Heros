package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.adview.InterstitialAdDialogCreatorImpl;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes3.dex */
final class b implements Runnable {
    final /* synthetic */ AppLovinSdk a;
    final /* synthetic */ Context b;
    final /* synthetic */ String c;

    b(AppLovinSdk appLovinSdk, Context context, String str) {
        this.a = appLovinSdk;
        this.b = context;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        new InterstitialAdDialogCreatorImpl().createInterstitialAdDialog(this.a, this.b).show(this.c);
    }
}
