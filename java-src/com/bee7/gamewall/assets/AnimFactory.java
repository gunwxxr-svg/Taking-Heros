package com.bee7.gamewall.assets;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import com.bee7.gamewall.video.VideoComponent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AnimFactory {
    public static final long ANIMATION_DURATION = 350;
    public static final long ANIMATION_DURATION_LONG = 550;
    public static final long ANIMATION_DURATION_SHORT = 200;
    private static final String ANIM_KEY = "anim_key";
    private static final String PREF_ANIM_CONF = "pref_anim_conf";
    private static final String TAG = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/assets/AnimFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/assets/AnimFactory;-><clinit>()V");
            safedk_AnimFactory_clinit_52b197ee0505726528f3c776a6ddd600();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/assets/AnimFactory;-><clinit>()V");
        }
    }

    static void safedk_AnimFactory_clinit_52b197ee0505726528f3c776a6ddd600() {
        TAG = AnimFactory.class.toString();
    }

    public static Animation createScaleExpansion(View view) {
        return new SizedHeightScaleAnimation(view, 0.0f, 1.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation createScaleCollapse(View view) {
        return new SizedHeightScaleAnimation(view, 1.0f, 0.0f, 1, 0.0f, 1, 0.0f);
    }

    public static Animation createTransformExpansion(View view) {
        return new SizeHeightTransformAnimation(view, 0.0f, 1.0f);
    }

    public static Animation createTransformCollapseVideo(View view, LinearLayout parent) {
        return new SizeHeightTransformAnimationVideo(view, 1.0f, 0.0f, parent);
    }

    public static Animation createTransformExpansionVideo(VideoComponent videoComponent, LinearLayout videoPlaceholder) {
        return new SizeHeightTransformAnimationVideo(videoComponent, 0.0f, 1.0f, videoPlaceholder);
    }

    public static Animation createTransformExpansion(LinearLayout view, int animateFrom, int animateTo) {
        return new SizeHeightTransformAnimationLayout(view, animateFrom, animateTo);
    }

    public static Animation createAlphaShow(View view, boolean checkAvailability) {
        if (isAnimationsEnabled(view.getContext()) || !checkAvailability) {
            return new AlphaTransformAnimation(view, 0.0f, 1.0f);
        }
        return null;
    }

    public static Animation createAlphaHide(View view) {
        return new AlphaTransformAnimation(view, 1.0f, 0.0f);
    }

    public static Animation createSlideInFromBottom(View view) {
        return new SlideVertically(view, view.getHeight(), 0);
    }

    public static Animation createSlideOutFromTop(View view) {
        return new SlideVertically(view, 0, view.getHeight());
    }

    public static int getVideoViewWidth(int height) {
        return (int) ((height / 9.0f) * 16.0f);
    }

    public static int getVideoViewHeight(View parent, int offset) {
        return ((int) ((parent.getMeasuredWidth() / 16.0f) * 9.0f)) + offset;
    }

    public static int getVideoViewHeight(int width) {
        return (int) ((width / 16.0f) * 9.0f);
    }

    public static void disableAnimations(Context context) {
        context.getSharedPreferences(PREF_ANIM_CONF, 0).edit().putBoolean(ANIM_KEY, false).commit();
    }

    public static boolean isAnimationsEnabled(Context context) {
        return context.getSharedPreferences(PREF_ANIM_CONF, 0).getBoolean(ANIM_KEY, true);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SizedHeightScaleAnimation extends ScaleAnimation {
        private float fromHeight;
        private float toHeight;
        private View viewToScale;

        public SizedHeightScaleAnimation(View viewToScale, float fromY, float toY) {
            super(1.0f, 1.0f, fromY, toY);
            init(viewToScale, fromY, toY);
        }

        public SizedHeightScaleAnimation(View viewToScale, float fromY, float toY, float pivotX, float pivotY) {
            super(1.0f, 1.0f, fromY, toY, pivotX, pivotY);
            init(viewToScale, fromY, toY);
        }

        public SizedHeightScaleAnimation(View viewToScale, float fromY, float toY, int pivotXType, float pivotXValue, int pivotYType, float pivotYValue) {
            super(1.0f, 1.0f, fromY, toY, pivotXType, pivotXValue, pivotYType, pivotYValue);
            init(viewToScale, fromY, toY);
        }

        private void init(View viewToScale, float fromY, float toY) {
            this.viewToScale = viewToScale;
            viewToScale.measure(-1, -2);
            this.fromHeight = viewToScale.getMeasuredHeight() * fromY;
            this.toHeight = viewToScale.getMeasuredHeight() * toY;
        }

        @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            int newHeight = (int) ((this.fromHeight * (1.0f - interpolatedTime)) + (this.toHeight * interpolatedTime));
            this.viewToScale.getLayoutParams().height = newHeight;
            this.viewToScale.requestLayout();
            if (this.viewToScale.getParent() != null) {
                this.viewToScale.getParent().requestLayout();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SizeHeightTransformAnimation extends Animation {
        private float fromHeight;
        private float toHeight;
        private View view;

        public SizeHeightTransformAnimation(View view, float fromY, float toY) {
            this.view = view;
            view.measure(-1, -2);
            this.fromHeight = view.getMeasuredHeight() * fromY;
            this.toHeight = view.getMeasuredHeight() * toY;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            int newHeight = (int) ((this.fromHeight * (1.0f - interpolatedTime)) + (this.toHeight * interpolatedTime));
            this.view.getLayoutParams().height = newHeight;
            this.view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeTransformationMatrix() {
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class SizeHeightTransformAnimationVideo extends Animation {
        private float fromHeight;
        private float toHeight;
        private View view;

        public SizeHeightTransformAnimationVideo(View view, float fromY, float toY, LinearLayout parent) {
            this.view = view;
            view.measure(-1, -2);
            this.fromHeight = parent.getMeasuredHeight() * fromY;
            this.toHeight = AnimFactory.getVideoViewHeight(parent, 0) * toY;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            this.view.getLayoutParams().height = (int) ((this.fromHeight * (1.0f - interpolatedTime)) + (this.toHeight * interpolatedTime));
            this.view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SizeHeightTransformAnimationLayout extends Animation {
        private float fromHeight;
        private float toHeight;
        private View view;

        public SizeHeightTransformAnimationLayout(View view, float fromHeight, float toHeight) {
            this.view = view;
            this.fromHeight = fromHeight;
            this.toHeight = toHeight;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            this.view.getLayoutParams().height = (int) ((this.fromHeight * (1.0f - interpolatedTime)) + (this.toHeight * interpolatedTime));
            this.view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class AlphaTransformAnimation extends Animation {
        private float fromAlpha;
        private float toAlpha;
        private View view;

        public AlphaTransformAnimation(View view, float fromAlpha, float toAlpha) {
            this.view = view;
            this.fromAlpha = fromAlpha;
            this.toAlpha = toAlpha;
        }

        @Override // android.view.animation.Animation
        @TargetApi(11)
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            if (interpolatedTime > 1.0f) {
                interpolatedTime = 0.0f;
            }
            float alpha = this.fromAlpha + ((this.toAlpha - this.fromAlpha) * interpolatedTime);
            this.view.setAlpha(alpha);
        }
    }

    public static class SlideVertically extends Animation {
        private int from;
        private int to;
        private View view;

        public SlideVertically(View view, int from, int to) {
            this.view = view;
            this.from = from;
            this.to = to;
        }

        @Override // android.view.animation.Animation
        @TargetApi(11)
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            this.view.setY((this.from * (1.0f - interpolatedTime)) + (this.to * interpolatedTime));
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }
}
