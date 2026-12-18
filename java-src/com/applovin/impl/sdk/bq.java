package com.applovin.impl.sdk;

import android.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
public class bq {
    private final AppLovinSdkImpl a;
    private final com.applovin.impl.adview.az b;
    private AlertDialog c;

    public bq(com.applovin.impl.adview.az azVar, AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        this.b = azVar;
    }

    public void a() {
        this.b.runOnUiThread(new br(this));
    }

    public void b() {
        this.b.runOnUiThread(new bs(this));
    }

    public void c() {
        this.b.runOnUiThread(new bv(this));
    }

    public boolean d() {
        if (this.c != null) {
            return this.c.isShowing();
        }
        return false;
    }
}
