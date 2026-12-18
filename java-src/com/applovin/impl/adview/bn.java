package com.applovin.impl.adview;

import com.applovin.impl.sdk.fi;
import com.applovin.impl.sdk.fy;

/* JADX INFO: loaded from: classes2.dex */
class bn implements Runnable {
    final /* synthetic */ az a;

    bn(az azVar) {
        this.a = azVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.currentAd == null || this.a.currentAd.af().getAndSet(true)) {
            return;
        }
        this.a.sdk.getTaskManager().a(new fy(this.a.currentAd, this.a.sdk), fi.b);
    }
}
