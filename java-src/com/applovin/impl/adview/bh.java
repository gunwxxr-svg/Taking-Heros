package com.applovin.impl.adview;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class bh implements ao {
    final /* synthetic */ long a;
    final /* synthetic */ az b;

    bh(az azVar, long j) {
        this.b = azVar;
        this.a = j;
    }

    @Override // com.applovin.impl.adview.ao
    public void a() {
        if (this.b.C != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(this.a - ((long) this.b.videoView.getCurrentPosition()));
            if (seconds <= 0) {
                this.b.C.setVisibility(8);
                this.b.p = true;
            } else if (this.b.r()) {
                this.b.C.a((int) seconds);
            }
        }
    }

    @Override // com.applovin.impl.adview.ao
    public boolean b() {
        return this.b.r();
    }
}
