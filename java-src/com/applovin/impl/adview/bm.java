package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bm implements cs {
    final /* synthetic */ az a;

    bm(az azVar) {
        this.a = azVar;
    }

    @Override // com.applovin.impl.adview.cs
    public void a(cq cqVar) {
        this.a.logger.d("InterActivity", "Clicking through from video button...");
        this.a.clickThroughFromVideo();
    }

    @Override // com.applovin.impl.adview.cs
    public void b(cq cqVar) {
        this.a.logger.d("InterActivity", "Closing ad from video button...");
        this.a.dismiss();
    }

    @Override // com.applovin.impl.adview.cs
    public void c(cq cqVar) {
        this.a.logger.d("InterActivity", "Skipping video from video button...");
        this.a.skipVideo();
    }
}
