package com.applovin.impl.sdk;

import com.applovin.mediation.AppLovinMediatedAdInfo;
import com.applovin.mediation.AppLovinMediationErrorCode;
import com.applovin.mediation.AppLovinMediationLoadListener;

/* JADX INFO: loaded from: classes2.dex */
class cw implements AppLovinMediationLoadListener {
    final /* synthetic */ cv a;

    cw(cv cvVar) {
        this.a = cvVar;
    }

    @Override // com.applovin.mediation.AppLovinMediationLoadListener
    public void adLoaded(AppLovinMediatedAdInfo appLovinMediatedAdInfo) {
        this.a.c.d.d("MediationAdapterWrapper", "Successfully loaded " + this.a.a);
        this.a.c.a(appLovinMediatedAdInfo, this.a.b);
    }

    @Override // com.applovin.mediation.AppLovinMediationLoadListener
    public void failedToLoadAd(AppLovinMediationErrorCode appLovinMediationErrorCode) {
        if (appLovinMediationErrorCode == null) {
            appLovinMediationErrorCode = AppLovinMediationErrorCode.NETWORK_UNSPECIFIED;
        }
        this.a.c.d.e("MediationAdapterWrapper", "Failed to load " + this.a.a + ": " + appLovinMediationErrorCode);
        this.a.c.a(appLovinMediationErrorCode.getErrorCode(), this.a.b);
    }
}
