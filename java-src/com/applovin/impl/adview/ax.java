package com.applovin.impl.adview;

import android.view.animation.AlphaAnimation;
import com.applovin.impl.sdk.ei;

/* JADX INFO: loaded from: classes2.dex */
class ax implements Runnable {
    final /* synthetic */ ar a;

    ax(ar arVar) {
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.h == null) {
                this.a.c();
            }
            this.a.h.setVisibility(0);
            this.a.h.bringToFront();
            ei eiVar = new ei(this.a.b);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(eiVar.Q());
            alphaAnimation.setAnimationListener(new ay(this));
            this.a.h.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            this.a.c.e("ExpandedAdDialog", "Unable to fade in close button", th);
            this.a.c();
        }
    }
}
