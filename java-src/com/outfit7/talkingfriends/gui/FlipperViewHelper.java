package com.outfit7.talkingfriends.gui;

import android.app.Activity;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FlipperViewHelper extends AbstractSoftViewHelper {
    private Animation.AnimationListener animationOutListener;
    private boolean blockAnimationChangeIfAnimating = false;
    protected Activity main;
    protected ViewFlipper viewFlipper;

    public FlipperViewHelper(Activity main) {
        this.main = main;
    }

    public boolean setAnimationSlideRightToLeft() {
        if (this.blockAnimationChangeIfAnimating && isTransitionAnimating()) {
            return false;
        }
        this.viewFlipper.setOutAnimation(this.main, R.anim.push_left_out);
        this.viewFlipper.setInAnimation(this.main, R.anim.push_left_in);
        if (this.animationOutListener != null) {
            this.viewFlipper.getOutAnimation().setAnimationListener(this.animationOutListener);
        }
        return true;
    }

    public boolean setAnimationSlideLeftToRight() {
        if (this.blockAnimationChangeIfAnimating && isTransitionAnimating()) {
            return false;
        }
        this.viewFlipper.setOutAnimation(this.main, R.anim.push_right_out);
        this.viewFlipper.setInAnimation(this.main, R.anim.push_right_in);
        if (this.animationOutListener != null) {
            this.viewFlipper.getOutAnimation().setAnimationListener(this.animationOutListener);
        }
        return true;
    }

    public boolean isTransitionAnimating() {
        return (this.viewFlipper.getInAnimation() == null || !this.viewFlipper.getInAnimation().hasStarted() || this.viewFlipper.getInAnimation().hasEnded()) ? false : true;
    }

    public void flipToView(int viewIndex) {
        if (this.viewFlipper.getDisplayedChild() < viewIndex) {
            setAnimationSlideRightToLeft();
        } else if (this.viewFlipper.getDisplayedChild() > viewIndex) {
            setAnimationSlideLeftToRight();
        } else {
            return;
        }
        this.viewFlipper.setDisplayedChild(viewIndex);
    }

    public void flipToView(int viewIndex, Animation inAnimation, Animation outAnimation) {
        this.viewFlipper.setInAnimation(inAnimation);
        this.viewFlipper.setOutAnimation(outAnimation);
        this.viewFlipper.setDisplayedChild(viewIndex);
    }

    public ViewFlipper getViewFlipper() {
        return this.viewFlipper;
    }

    public Activity getMain() {
        return this.main;
    }

    public Animation.AnimationListener getAnimationOutListener() {
        return this.animationOutListener;
    }

    public void setAnimationOutListener(Animation.AnimationListener animationOutListener) {
        this.animationOutListener = animationOutListener;
    }
}
