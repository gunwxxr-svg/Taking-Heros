package com.applovin.impl.adview;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
class ce implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ cc b;

    ce(cc ccVar, Context context) {
        this.b = ccVar;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(this.a);
    }
}
