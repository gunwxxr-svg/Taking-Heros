package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {
    private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION = 0.01f;
    public static final int RESIZE_MODE_FILL = 3;
    public static final int RESIZE_MODE_FIT = 0;
    public static final int RESIZE_MODE_FIXED_HEIGHT = 2;
    public static final int RESIZE_MODE_FIXED_WIDTH = 1;
    public static final int RESIZE_MODE_ZOOM = 4;
    private AspectRatioListener aspectRatioListener;
    private final AspectRatioUpdateDispatcher aspectRatioUpdateDispatcher;
    private int resizeMode;
    private float videoAspectRatio;

    public interface AspectRatioListener {
        void onAspectRatioUpdated(float f, float f2, boolean z);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResizeMode {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AspectRatioFrameLayout(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AspectRatioFrameLayout(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ AspectRatioListener access$100(AspectRatioFrameLayout x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->access$100(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->access$100(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;");
        AspectRatioListener aspectRatioListener = x0.aspectRatioListener;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->access$100(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;");
        return aspectRatioListener;
    }

    public int getResizeMode() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->getResizeMode()I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->getResizeMode()I");
        int iSafedk_AspectRatioFrameLayout_getResizeMode_1444babe6f0e2bbd347d65e52e4e316a = safedk_AspectRatioFrameLayout_getResizeMode_1444babe6f0e2bbd347d65e52e4e316a();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->getResizeMode()I");
        return iSafedk_AspectRatioFrameLayout_getResizeMode_1444babe6f0e2bbd347d65e52e4e316a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->onMeasure(II)V");
            safedk_AspectRatioFrameLayout_onMeasure_adbc8f4af8b96bed777cc68e472ba6e5(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->onMeasure(II)V");
        }
    }

    public void setAspectRatio(float widthHeightRatio) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatio(F)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatio(F)V");
            safedk_AspectRatioFrameLayout_setAspectRatio_03032b0aea54c8e1e5cbc4654290f9e2(widthHeightRatio);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatio(F)V");
        }
    }

    public void setAspectRatioListener(AspectRatioListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
            safedk_AspectRatioFrameLayout_setAspectRatioListener_3e92fba54523f71e8bf26a3af1c7f8ec(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
        }
    }

    public void setResizeMode(int resizeMode) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setResizeMode(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setResizeMode(I)V");
            safedk_AspectRatioFrameLayout_setResizeMode_71e76133424dd508343b7c5db5e3cd78(resizeMode);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;->setResizeMode(I)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AspectRatioFrameLayout(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AspectRatioFrameLayout(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.resizeMode = 0;
        if (p2 != null) {
            TypedArray a = p1.getTheme().obtainStyledAttributes(p2, R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.resizeMode = a.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);
                a.recycle();
            } catch (Throwable th) {
                a.recycle();
                throw th;
            }
        }
        this.aspectRatioUpdateDispatcher = new AspectRatioUpdateDispatcher();
    }

    public void safedk_AspectRatioFrameLayout_setAspectRatio_03032b0aea54c8e1e5cbc4654290f9e2(float p0) {
        if (this.videoAspectRatio != p0) {
            this.videoAspectRatio = p0;
            requestLayout();
        }
    }

    public void safedk_AspectRatioFrameLayout_setAspectRatioListener_3e92fba54523f71e8bf26a3af1c7f8ec(AspectRatioListener p0) {
        this.aspectRatioListener = p0;
    }

    public int safedk_AspectRatioFrameLayout_getResizeMode_1444babe6f0e2bbd347d65e52e4e316a() {
        return this.resizeMode;
    }

    public void safedk_AspectRatioFrameLayout_setResizeMode_71e76133424dd508343b7c5db5e3cd78(int p0) {
        if (this.resizeMode != p0) {
            this.resizeMode = p0;
            requestLayout();
        }
    }

    protected void safedk_AspectRatioFrameLayout_onMeasure_adbc8f4af8b96bed777cc68e472ba6e5(int p0, int p1) {
        super.onMeasure(p0, p1);
        if (this.videoAspectRatio > 0.0f) {
            int width = getMeasuredWidth();
            int height = getMeasuredHeight();
            float viewAspectRatio = width / height;
            float aspectDeformation = (this.videoAspectRatio / viewAspectRatio) - 1.0f;
            if (Math.abs(aspectDeformation) <= MAX_ASPECT_RATIO_DEFORMATION_FRACTION) {
                this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, viewAspectRatio, false);
                return;
            }
            switch (this.resizeMode) {
                case 0:
                    if (aspectDeformation > 0.0f) {
                        height = (int) (width / this.videoAspectRatio);
                    } else {
                        width = (int) (height * this.videoAspectRatio);
                    }
                    break;
                case 1:
                    height = (int) (width / this.videoAspectRatio);
                    break;
                case 2:
                    width = (int) (height * this.videoAspectRatio);
                    break;
                case 4:
                    if (aspectDeformation > 0.0f) {
                        width = (int) (height * this.videoAspectRatio);
                    } else {
                        height = (int) (width / this.videoAspectRatio);
                    }
                    break;
            }
            this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, viewAspectRatio, true);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        }
    }

    private final class AspectRatioUpdateDispatcher implements Runnable {
        private boolean aspectRatioMismatch;
        private boolean isScheduled;
        private float naturalAspectRatio;
        private float targetAspectRatio;

        private AspectRatioUpdateDispatcher() {
        }

        public void scheduleUpdate(float targetAspectRatio, float naturalAspectRatio, boolean aspectRatioMismatch) {
            this.targetAspectRatio = targetAspectRatio;
            this.naturalAspectRatio = naturalAspectRatio;
            this.aspectRatioMismatch = aspectRatioMismatch;
            if (!this.isScheduled) {
                this.isScheduled = true;
                AspectRatioFrameLayout.this.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.isScheduled = false;
            if (AspectRatioFrameLayout.access$100(AspectRatioFrameLayout.this) != null) {
                AspectRatioFrameLayout.access$100(AspectRatioFrameLayout.this).onAspectRatioUpdated(this.targetAspectRatio, this.naturalAspectRatio, this.aspectRatioMismatch);
            }
        }
    }
}
