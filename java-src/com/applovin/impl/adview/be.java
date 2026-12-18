package com.applovin.impl.adview;

import android.view.animation.AlphaAnimation;

/* JADX INFO: loaded from: classes2.dex */
class be implements Runnable {
    final /* synthetic */ az a;

    be(az azVar) {
        this.a = azVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.k) {
                this.a.y.setVisibility(0);
                return;
            }
            this.a.k = true;
            if (this.a.n() && this.a.z != null) {
                this.a.z.setVisibility(0);
                this.a.z.bringToFront();
            }
            this.a.y.setVisibility(0);
            this.a.y.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(this.a.settingsProxy.d());
            alphaAnimation.setRepeatCount(0);
            this.a.y.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            this.a.dismiss();
        }
    }
}
