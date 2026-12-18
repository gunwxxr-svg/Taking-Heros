package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class bi implements ao {
    final /* synthetic */ az a;

    bi(az azVar) {
        this.a = azVar;
    }

    @Override // com.applovin.impl.adview.ao
    public void a() {
        if (this.a.H != null) {
            if (!this.a.shouldContinueFullLengthVideoCountdown()) {
                this.a.H.setVisibility(8);
                return;
            }
            this.a.H.setProgress((int) (this.a.settingsProxy.af() * (this.a.videoView.getCurrentPosition() / this.a.videoView.getDuration())));
        }
    }

    @Override // com.applovin.impl.adview.ao
    public boolean b() {
        return this.a.shouldContinueFullLengthVideoCountdown();
    }
}
