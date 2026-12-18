package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.sdk.bb;
import com.applovin.impl.sdk.cp;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinMediatedIncentivizedInterstitial extends AppLovinIncentivizedInterstitial {
    public AppLovinMediatedIncentivizedInterstitial(Context context) {
        super(context);
    }

    public AppLovinMediatedIncentivizedInterstitial(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    public static AppLovinMediatedIncentivizedInterstitial create(Context context) {
        return create(AppLovinSdk.getInstance(context));
    }

    public static AppLovinMediatedIncentivizedInterstitial create(AppLovinSdk appLovinSdk) {
        return new AppLovinMediatedIncentivizedInterstitial(appLovinSdk);
    }

    @Override // com.applovin.adview.AppLovinIncentivizedInterstitial
    protected bb createIncentivizedAdController(String str, AppLovinSdk appLovinSdk) {
        return new cp(appLovinSdk);
    }
}
