package com.applovin.impl.adview;

import android.view.animation.AlphaAnimation;

/* JADX INFO: loaded from: classes2.dex */
class bf implements Runnable {
    final /* synthetic */ az a;

    bf(az azVar) {
        this.a = azVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.l || this.a.A == null) {
                return;
            }
            this.a.l = true;
            this.a.A.setVisibility(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(this.a.settingsProxy.d());
            alphaAnimation.setRepeatCount(0);
            this.a.A.startAnimation(alphaAnimation);
            if (!this.a.n() || this.a.B == null) {
                return;
            }
            this.a.B.setVisibility(0);
            this.a.B.bringToFront();
        } catch (Throwable th) {
            this.a.logger.w("InterActivity", "Unable to show skip button: " + th);
        }
    }
}
