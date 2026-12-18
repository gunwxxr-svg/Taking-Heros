package com.applovin.impl.adview;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes2.dex */
class ay implements Animation.AnimationListener {
    final /* synthetic */ ax a;

    ay(ax axVar) {
        this.a = axVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.a.a.h.setClickable(true);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
