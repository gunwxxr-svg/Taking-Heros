package com.applovin.impl.adview;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
class ac implements Runnable {
    final /* synthetic */ n a;

    ac(n nVar) {
        this.a = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView.setWebContentsDebuggingEnabled(true);
    }
}
