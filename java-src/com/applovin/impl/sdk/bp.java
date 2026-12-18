package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinAdRewardListener;

/* JADX INFO: loaded from: classes4.dex */
class bp {
    private AppLovinSdkImpl a;
    private bb b;
    private Activity c;
    private AppLovinAdRewardListener d;
    private Runnable e;

    private bp() {
    }

    /* synthetic */ bp(bl blVar) {
        this();
    }

    bk a() {
        return new bk(this, null);
    }

    bp a(Activity activity) {
        this.c = activity;
        return this;
    }

    bp a(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        return this;
    }

    bp a(bb bbVar) {
        this.b = bbVar;
        return this;
    }

    bp a(AppLovinAdRewardListener appLovinAdRewardListener) {
        this.d = appLovinAdRewardListener;
        return this;
    }

    bp a(Runnable runnable) {
        this.e = runnable;
        return this;
    }
}
