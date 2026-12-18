package com.applovin.impl.sdk;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
class bn extends TimerTask {
    final /* synthetic */ bm a;

    bn(bm bmVar) {
        this.a = bmVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.a.b.c.runOnUiThread(this.a.a.b.d);
    }
}
