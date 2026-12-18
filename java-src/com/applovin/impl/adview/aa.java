package com.applovin.impl.adview;

import com.safedk.android.internal.partials.AppLovinNetworkBridge;

/* JADX INFO: loaded from: classes.dex */
class aa implements Runnable {
    final /* synthetic */ n a;

    aa(n nVar) {
        this.a = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppLovinNetworkBridge.webviewLoadUrl(this.a, "about:blank");
    }
}
