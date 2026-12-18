package com.applovin.impl.sdk;

import com.applovin.mediation.AppLovinMediationErrorCode;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class cv implements Runnable {
    final /* synthetic */ co a;
    final /* synthetic */ da b;
    final /* synthetic */ ct c;

    cv(ct ctVar, co coVar, da daVar) {
        this.c = ctVar;
        this.a = coVar;
        this.b = daVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.b(this.a);
        cw cwVar = new cw(this);
        if (this.a.getType() == AppLovinAdType.REGULAR) {
            if (this.a.getSize() == AppLovinAdSize.INTERSTITIAL) {
                this.c.b.loadInterstitialAd(this.c.e, this.c.c.getApplicationContext(), cwVar);
            } else {
                this.c.d.e("MediationAdapterWrapper", "Failed to load " + this.a + ": " + this.a.getSize() + "> is not a supported ad size");
                this.c.a(AppLovinMediationErrorCode.INTERNAL_AD_SIZE_NOT_SUPPORTED.getErrorCode(), this.b);
            }
        } else if (this.a.getType() == AppLovinAdType.INCENTIVIZED) {
            this.c.b.loadIncentivizedAd(this.c.e, this.c.c.getApplicationContext(), cwVar);
        } else {
            this.c.d.e("MediationAdapterWrapper", "Failed to load " + this.a + ": " + this.a.getType() + " is not a supported ad type");
            this.c.a(AppLovinMediationErrorCode.INTERNAL_AD_TYPE_NOT_SUPPORTED.getErrorCode(), this.b);
        }
        if (this.b.c.get()) {
            return;
        }
        if (this.a.g() == 0) {
            this.c.d.d("MediationAdapterWrapper", "Failing ad " + this.a + " since it has 0 timeout");
            this.c.a(AppLovinErrorCodes.MEDIATION_ADAPTER_IMMEDIATE_TIMEOUT, this.b);
        } else {
            if (this.a.g() <= 0) {
                this.c.d.d("MediationAdapterWrapper", "Negative timeout set for " + this.a + ", not scheduling a timeout");
                return;
            }
            this.c.d.d("MediationAdapterWrapper", "Setting timeout " + this.a.g() + " sec. for " + this.a);
            this.c.c.getTaskManager().a(new db(this.c, this.b, null), fi.a, TimeUnit.SECONDS.toMillis(this.a.g()));
        }
    }
}
