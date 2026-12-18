package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bq implements Runnable {
    final /* synthetic */ az a;

    bq(az azVar) {
        this.a = azVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n adWebView = ((AdViewControllerImpl) this.a.a.getAdViewController()).getAdWebView();
        if (adWebView != null) {
            adWebView.a("javascript:al_onPoststitialShow();");
        }
    }
}
