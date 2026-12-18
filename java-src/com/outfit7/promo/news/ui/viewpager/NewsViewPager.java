package com.outfit7.promo.news.ui.viewpager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class NewsViewPager extends ViewPager {
    private boolean isViewPagerSwipable;
    private NewsViewPagerScroller viewPagerScroller;

    public NewsViewPager(Context context) {
        super(context);
        this.viewPagerScroller = null;
        postInitViewPager();
    }

    public NewsViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.viewPagerScroller = null;
        postInitViewPager();
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (this.isViewPagerSwipable) {
            return super.onInterceptTouchEvent(event);
        }
        return false;
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.isViewPagerSwipable) {
            return super.onTouchEvent(event);
        }
        return false;
    }

    private void postInitViewPager() {
        try {
            Field scroller = ViewPager.class.getDeclaredField("mScroller");
            scroller.setAccessible(true);
            Field interpolator = ViewPager.class.getDeclaredField("sInterpolator");
            interpolator.setAccessible(true);
            this.viewPagerScroller = new NewsViewPagerScroller(getContext(), (Interpolator) interpolator.get(null));
            scroller.set(this, this.viewPagerScroller);
        } catch (Exception e) {
        }
    }

    public void setScrollDurationFactor(double scrollFactor) {
        this.viewPagerScroller.setScrollDurationFactor(scrollFactor);
    }

    public void setViewPagerSwipable(boolean isSwipable) {
        this.isViewPagerSwipable = isSwipable;
    }

    private class NewsViewPagerScroller extends Scroller {
        private double mScrollFactor;

        public NewsViewPagerScroller(Context context) {
            super(context);
            this.mScrollFactor = 1.0d;
        }

        public NewsViewPagerScroller(Context context, Interpolator interpolator) {
            super(context, interpolator);
            this.mScrollFactor = 1.0d;
        }

        @SuppressLint({"NewApi"})
        public NewsViewPagerScroller(Context context, Interpolator interpolator, boolean flywheel) {
            super(context, interpolator, flywheel);
            this.mScrollFactor = 1.0d;
        }

        public void setScrollDurationFactor(double scrollFactor) {
            this.mScrollFactor = scrollFactor;
        }

        @Override // android.widget.Scroller
        public void startScroll(int startX, int startY, int dx, int dy, int duration) {
            super.startScroll(startX, startY, dx, dy, (int) (((double) duration) * this.mScrollFactor));
        }
    }
}
