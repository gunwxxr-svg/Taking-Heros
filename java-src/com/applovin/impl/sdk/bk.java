package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Timer;

/* JADX INFO: loaded from: classes4.dex */
class bk {
    private final AppLovinSdkImpl a;
    private final bb b;
    private final Activity c;
    private final Runnable d;
    private final AppLovinAdRewardListener e;
    private final Timer f;

    private bk(bp bpVar) {
        this.a = bpVar.a;
        this.b = bpVar.b;
        this.c = bpVar.c;
        this.d = bpVar.e;
        this.e = bpVar.d;
        this.f = new Timer("IncentivizedAdLauncher");
    }

    /* synthetic */ bk(bp bpVar, bl blVar) {
        this(bpVar);
    }

    static bp a() {
        return new bp(null);
    }

    void a(AppLovinAd appLovinAd) {
        this.c.runOnUiThread(new bl(this, appLovinAd));
    }
}
