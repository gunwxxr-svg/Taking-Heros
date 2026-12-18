package com.applovin.impl.sdk;

import android.app.AlertDialog;
import com.applovin.sdk.AppLovinAd;

/* JADX INFO: loaded from: classes4.dex */
class bl implements Runnable {
    final /* synthetic */ AppLovinAd a;
    final /* synthetic */ bk b;

    bl(bk bkVar, AppLovinAd appLovinAd) {
        this.b = bkVar;
        this.a = appLovinAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.b.c);
        builder.setTitle((CharSequence) this.b.a.get(ee.V));
        builder.setMessage((CharSequence) this.b.a.get(ee.W));
        builder.setCancelable(false);
        builder.setPositiveButton((CharSequence) this.b.a.get(ee.X), new bm(this));
        builder.setNegativeButton((CharSequence) this.b.a.get(ee.Y), new bo(this));
        builder.show();
    }
}
