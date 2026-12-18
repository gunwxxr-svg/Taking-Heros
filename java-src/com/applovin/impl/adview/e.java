package com.applovin.impl.adview;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinLogger;

/* JADX INFO: loaded from: classes3.dex */
class e implements Runnable {
    final /* synthetic */ AppLovinAd a;
    final /* synthetic */ AdViewControllerImpl b;

    e(AdViewControllerImpl adViewControllerImpl, AppLovinAd appLovinAd) {
        this.b = adViewControllerImpl;
        this.a = appLovinAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b.z != null) {
                this.b.z.adReceived(this.a);
            }
        } catch (Throwable th) {
            this.b.e.userError(AppLovinLogger.SDK_TAG, "Exception while running ad load callback: " + th.getMessage());
        }
    }
}
