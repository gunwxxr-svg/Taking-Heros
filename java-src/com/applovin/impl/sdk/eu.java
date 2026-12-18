package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class eu extends eb {
    private final ev a;

    public eu(AppLovinSdkImpl appLovinSdkImpl, ev evVar) {
        super("TaskCollectAdvertisingId", appLovinSdkImpl);
        this.a = evVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(this.d.getDataCollector().d());
    }
}
