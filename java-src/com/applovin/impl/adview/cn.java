package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes2.dex */
class cn implements ao {
    final /* synthetic */ cm a;

    cn(cm cmVar) {
        this.a = cmVar;
    }

    @Override // com.applovin.impl.adview.ao
    public void a() {
        this.a.handleCountdownStep();
    }

    @Override // com.applovin.impl.adview.ao
    public boolean b() {
        return this.a.shouldContinueFullLengthVideoCountdown();
    }
}
