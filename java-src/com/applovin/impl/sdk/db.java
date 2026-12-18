package com.applovin.impl.sdk;

import com.applovin.mediation.AppLovinMediationAdapter;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinErrorCodes;

/* JADX INFO: loaded from: classes2.dex */
class db extends eb {
    final /* synthetic */ ct a;
    private final da b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private db(ct ctVar, da daVar) {
        super("TaskTimeoutMediatedAd", ctVar.c);
        this.a = ctVar;
        if (daVar == null) {
            throw new IllegalArgumentException("No loadState specified");
        }
        this.b = daVar;
    }

    /* synthetic */ db(ct ctVar, da daVar, cu cuVar) {
        this(ctVar, daVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.w(this.c, "Timing out " + this.b.a + "...");
        AppLovinMediationAdapter appLovinMediationAdapterD = this.a.d();
        if (this.b.a.getType().equals(AppLovinAdType.INCENTIVIZED)) {
            appLovinMediationAdapterD.processIncentivizedAdLoadTimeout();
        } else {
            appLovinMediationAdapterD.processInterstitialAdLoadTimeout();
        }
        this.a.a(AppLovinErrorCodes.MEDIATION_ADAPTER_TIMEOUT, this.b);
    }
}
