package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.my.target.nativeads.views.MediaAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SliderImageView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ez extends FrameLayout {

    @Nullable
    private bu av;

    @NonNull
    private final cm aw;
    private int bV;
    private int bW;
    private final int dU;
    private final int dV;

    @NonNull
    private final ImageView dW;

    @NonNull
    private final RelativeLayout dX;

    @NonNull
    private final FrameLayout.LayoutParams dY;

    /* JADX WARN: Illegal instructions before constructor call */
    public ez(Context context, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ez;-><init>(Landroid/content/Context;I)V");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ez;->onLayout(ZIIII)V");
        safedk_ez_onLayout_0a51e65b11cfd01d7c1373b38b969285(changed, left, top, right, bottom);
        startTimeStats.stopMeasure("Lcom/my/target/ez;->onLayout(ZIIII)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ez;->onMeasure(II)V");
            safedk_ez_onMeasure_a116a970a0db4afb32ee27879dcffe9b(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ez;->onMeasure(II)V");
        }
    }

    public final void setAgeRestrictions(@NonNull String ageRestrictions) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;->setAgeRestrictions(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ez;->setAgeRestrictions(Ljava/lang/String;)V");
            safedk_ez_setAgeRestrictions_e95feb08ae318d8028560db7a0dff0c8(ageRestrictions);
            startTimeStats.stopMeasure("Lcom/my/target/ez;->setAgeRestrictions(Ljava/lang/String;)V");
        }
    }

    public final void setImage(@Nullable Bitmap bitmapToApply) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;->setImage(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ez;->setImage(Landroid/graphics/Bitmap;)V");
            safedk_ez_setImage_1077650a89cb7de947444a9ccb2c22c0(bitmapToApply);
            startTimeStats.stopMeasure("Lcom/my/target/ez;->setImage(Landroid/graphics/Bitmap;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ez(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ez;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ez;-><init>(Landroid/content/Context;I)V")) {
            return;
        }
        super(p1);
        this.aw = cm.x(p1);
        this.dX = new RelativeLayout(p1);
        this.dW = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        this.dW.setLayoutParams(layoutParams);
        this.dW.setScaleType(ImageView.ScaleType.FIT_XY);
        this.dU = this.aw.n(8);
        this.dV = this.aw.n(8);
        this.dY = new FrameLayout.LayoutParams(-2, -2);
        this.dY.gravity = 17;
        RelativeLayout relativeLayout = this.dX;
        FrameLayout.LayoutParams layoutParams2 = this.dY;
        if (relativeLayout != null) {
            addView(relativeLayout, layoutParams2);
        }
        RelativeLayout relativeLayout2 = this.dX;
        ImageView imageView = this.dW;
        if (imageView != null) {
            relativeLayout2.addView(imageView);
        }
        this.dX.setBackgroundColor(p2);
        setClipToPadding(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.dX.setElevation(this.aw.n(4));
        }
    }

    public void safedk_ez_setImage_1077650a89cb7de947444a9ccb2c22c0(Bitmap p0) {
        this.dW.setImageBitmap(p0);
        if (getResources().getConfiguration().orientation == 2) {
            setPadding(this.dU, this.dU, this.dU, this.dU);
        } else {
            setPadding(this.dV, this.dV, this.dV, this.dV);
        }
        if (p0 != null) {
            this.bW = p0.getWidth();
            this.bV = p0.getHeight();
        }
    }

    public void safedk_ez_setAgeRestrictions_e95feb08ae318d8028560db7a0dff0c8(String p0) {
        if (this.av == null) {
            this.av = new bu(getContext());
            this.av.c(1, -7829368);
            this.av.setPadding(this.aw.n(2), 0, 0, 0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(this.aw.n(8), this.aw.n(20), this.aw.n(8), this.aw.n(20));
            this.av.setLayoutParams(layoutParams);
            this.av.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
            this.av.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.aw.n(3));
            this.av.setBackgroundColor(1711276032);
            RelativeLayout relativeLayout = this.dX;
            bu buVar = this.av;
            if (buVar != null) {
                relativeLayout.addView(buVar);
            }
        }
        this.av.setText(p0);
    }

    protected void safedk_ez_onLayout_0a51e65b11cfd01d7c1373b38b969285(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
    }

    protected void safedk_ez_onMeasure_a116a970a0db4afb32ee27879dcffe9b(int p0, int p1) {
        int size = (View.MeasureSpec.getSize(p0) - getPaddingLeft()) - getPaddingRight();
        if (this.bW > 0) {
            this.bV = (int) ((size * this.bV) / this.bW);
            this.bW = size;
        }
        this.dY.width = this.bW;
        this.dY.height = this.bV;
        this.dX.setLayoutParams(this.dY);
        super.onMeasure(p0, p1);
    }
}
