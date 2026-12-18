package com.applovin.impl.adview;

import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes.dex */
class ad implements Runnable {
    final /* synthetic */ WebSettings a;
    final /* synthetic */ WebSettings.PluginState b;
    final /* synthetic */ n c;

    ad(n nVar, WebSettings webSettings, WebSettings.PluginState pluginState) {
        this.c = nVar;
        this.a = webSettings;
        this.b = pluginState;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.setPluginState(this.b);
    }
}
