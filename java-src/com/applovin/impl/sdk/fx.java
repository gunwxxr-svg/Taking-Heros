package com.applovin.impl.sdk;

import android.text.TextUtils;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
class fx<T> implements ai<T> {
    final /* synthetic */ String a;
    final /* synthetic */ AppLovinSdkImpl b;
    final /* synthetic */ fw c;

    fx(fw fwVar, String str, AppLovinSdkImpl appLovinSdkImpl) {
        this.c = fwVar;
        this.a = str;
        this.b = appLovinSdkImpl;
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(int i) {
        boolean z = i < 200 || i >= 500;
        boolean z2 = i != -103;
        if (!z || !z2) {
            this.c.a(i);
            return;
        }
        if (this.c.o <= 0) {
            if (this.c.k == null || !this.c.k.equals(this.c.j)) {
                this.c.c(this.c.q);
            } else {
                this.c.c(this.c.r);
            }
            this.c.a(i);
            return;
        }
        this.c.e.w(this.a, "Unable to send request due to server failure (code " + i + "). " + this.c.o + " attempts left, retrying in " + (this.c.p / 1000.0d) + " seconds...");
        this.c.o--;
        if (this.c.o == 0) {
            this.c.c(this.c.q);
            if (!TextUtils.isEmpty(this.c.k) && this.c.k.length() >= 4) {
                this.c.j = this.c.k;
                this.c.e.i(this.c.a(), "Switching to backup endpoint " + this.c.k);
            }
        }
        this.b.getTaskManager().a(this.c, fi.b, this.c.p);
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(T t, int i) {
        this.c.o = 0;
        this.c.a(t, i);
    }
}
