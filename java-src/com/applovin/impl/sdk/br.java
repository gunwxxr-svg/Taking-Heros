package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes4.dex */
class br implements Runnable {
    final /* synthetic */ bq a;

    br(bq bqVar) {
        this.a = bqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.c != null) {
            this.a.c.dismiss();
        }
    }
}
