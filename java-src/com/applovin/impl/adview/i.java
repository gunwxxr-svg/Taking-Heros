package com.applovin.impl.adview;

import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;

/* JADX INFO: loaded from: classes3.dex */
class i implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    private i(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    /* synthetic */ i(AdViewControllerImpl adViewControllerImpl, a aVar) {
        this(adViewControllerImpl);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.l != null) {
            try {
                AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this.a.l, "/", "<html></html>", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
            } catch (Exception e) {
            }
        }
    }
}
