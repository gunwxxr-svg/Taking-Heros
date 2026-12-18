package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class gb extends fw<gj> {
    final /* synthetic */ ga a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    gb(ga gaVar, String str, gj gjVar, String str2, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, gjVar, str2, appLovinSdkImpl);
        this.a = gaVar;
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(int i) {
        this.e.e(this.c, "Unable to resolve VAST wrapper. Server returned " + i);
        this.a.a(i);
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(gj gjVar, int i) {
        this.d.getTaskManager().a(fp.a(gjVar, this.a.a, this.a.b, this.d));
    }
}
