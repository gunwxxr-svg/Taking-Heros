package com.outfit7.promo.news.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class AnimationUtil {
    public static void pulseXYInfiniteAnimation(View view) {
        pulseXYInfiniteAnimation(view, 400, 1.15f);
    }

    public static void pulseXYInfiniteAnimation(View view, int delay, float ofFloatValue) {
        pulseXYInfiniteAnimation(view, delay, 1.0f, ofFloatValue, 1.0f, ofFloatValue);
    }

    public static void pulseXYInfiniteAnimationWithFactor(View view, int delay, float scaleFactor) {
        float onValueX = view.getScaleX();
        float onValueY = view.getScaleY();
        float ofValueX = onValueX * scaleFactor;
        float ofValueY = onValueY * scaleFactor;
        pulseXYInfiniteAnimation(view, delay, onValueX, ofValueX, onValueY, ofValueY);
    }

    protected static void pulseXYInfiniteAnimation(View view, int delay, float onValueX, float ofValueX, float onValueY, float ofValueY) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, "scaleX", onValueX, ofValueX, onValueX);
        scaleX.setRepeatCount(-1);
        scaleX.setDuration(1500L);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, "scaleY", onValueY, ofValueY, onValueY);
        scaleY.setRepeatCount(-1);
        scaleY.setDuration(1500L);
        animatorSet.playTogether(scaleX, scaleY);
        animatorSet.setStartDelay(delay);
        animatorSet.start();
    }
}
