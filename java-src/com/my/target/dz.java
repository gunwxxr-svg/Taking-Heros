package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.view.View;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: VideoProgressWheelInterstitial.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dz extends View {

    @NonNull
    private final Paint aF;

    @NonNull
    private final Paint aG;

    @NonNull
    private final Paint aH;

    @NonNull
    private RectF aI;
    private long aJ;
    private float aK;
    private float aL;
    private float aM;
    private boolean aN;
    private int aO;

    @NonNull
    private final cm aw;

    /* JADX WARN: Illegal instructions before constructor call */
    public dz(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dz;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_dz_onDraw_2d66556c31242c916f9ccc5715bad5cb(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/dz;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->onMeasure(II)V");
            safedk_dz_onMeasure_f1b9e7517da0dd668098b1f5be3625ef(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/dz;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int w, int h, int oldw, int oldh) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->onSizeChanged(IIII)V");
        safedk_dz_onSizeChanged_ce03bea65811d2d7d3d9ff62ea9031ac(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Lcom/my/target/dz;->onSizeChanged(IIII)V");
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(@NonNull View changedView, int visibility) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onVisibilityChanged(changedView, visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_dz_onVisibilityChanged_102667d906a6b29fef042d4fbfcb3677(changedView, visibility);
        startTimeStats.stopMeasure("Lcom/my/target/dz;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    public final void setDigit(int digit) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->setDigit(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->setDigit(I)V");
            safedk_dz_setDigit_d720f15c06496926c507930abc006e9f(digit);
            startTimeStats.stopMeasure("Lcom/my/target/dz;->setDigit(I)V");
        }
    }

    public final void setMax(float max) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->setMax(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->setMax(F)V");
            safedk_dz_setMax_a621f587e4f47dd86eac74ff6a16a4c5(max);
            startTimeStats.stopMeasure("Lcom/my/target/dz;->setMax(F)V");
        }
    }

    public final void setProgress(float progress) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;->setProgress(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dz;->setProgress(F)V");
            safedk_dz_setProgress_b591055dd43dbf4a43d3bce2ec8b8715(progress);
            startTimeStats.stopMeasure("Lcom/my/target/dz;->setProgress(F)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dz(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dz;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dz;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aF = new Paint();
        this.aG = new Paint();
        this.aH = new Paint();
        this.aI = new RectF();
        this.aJ = 0L;
        this.aK = 0.0f;
        this.aL = 0.0f;
        this.aM = 230.0f;
        this.aN = false;
        this.aw = cm.x(p1);
    }

    public void safedk_dz_setDigit_d720f15c06496926c507930abc006e9f(int p0) {
        this.aO = p0;
    }

    public void safedk_dz_setProgress_b591055dd43dbf4a43d3bce2ec8b8715(float p0) {
        if (this.aN) {
            this.aK = 0.0f;
            this.aN = false;
        }
        if (p0 > 1.0f) {
            p0 = 1.0f;
        } else if (p0 < 0.0f) {
            p0 = 0.0f;
        }
        if (p0 != this.aL) {
            if (this.aK == this.aL) {
                this.aJ = SystemClock.uptimeMillis();
            }
            this.aL = Math.min(p0 * 360.0f, 360.0f);
            invalidate();
        }
    }

    public void safedk_dz_setMax_a621f587e4f47dd86eac74ff6a16a4c5(float p0) {
        if (p0 > 0.0f) {
            this.aM = 360.0f / p0;
        }
    }

    protected void safedk_dz_onMeasure_f1b9e7517da0dd668098b1f5be3625ef(int p0, int p1) {
        int iN = this.aw.n(28) + getPaddingLeft() + getPaddingRight();
        int iN2 = this.aw.n(28) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        if (mode == 1073741824) {
            iN = size;
        } else if (mode == Integer.MIN_VALUE) {
            iN = Math.min(iN, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            iN2 = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            iN2 = Math.min(iN2, size2);
        }
        setMeasuredDimension(iN, iN2);
    }

    protected void safedk_dz_onSizeChanged_ce03bea65811d2d7d3d9ff62ea9031ac(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.aI = new RectF(getPaddingLeft() + this.aw.n(1), getPaddingTop() + this.aw.n(1), (p0 - getPaddingRight()) - this.aw.n(1), (p1 - getPaddingBottom()) - this.aw.n(1));
        this.aF.setColor(-1);
        this.aF.setAntiAlias(true);
        this.aF.setStyle(Paint.Style.STROKE);
        this.aF.setStrokeWidth(this.aw.n(1));
        this.aG.setColor(DrawableConstants.TRANSPARENT_GRAY);
        this.aG.setAntiAlias(true);
        this.aG.setStyle(Paint.Style.FILL);
        this.aG.setStrokeWidth(this.aw.n(4));
        invalidate();
    }

    protected void safedk_dz_onDraw_2d66556c31242c916f9ccc5715bad5cb(Canvas p0) {
        boolean z;
        super.onDraw(p0);
        p0.drawOval(this.aI, this.aG);
        if (this.aK != this.aL) {
            this.aK = Math.min((((SystemClock.uptimeMillis() - this.aJ) / 1000.0f) * this.aM) + this.aK, this.aL);
            this.aJ = SystemClock.uptimeMillis();
            z = true;
        } else {
            z = false;
        }
        float f = this.aK;
        if (isInEditMode()) {
            f = 360.0f;
        }
        p0.drawArc(this.aI, -90.0f, f, false, this.aF);
        this.aH.setColor(-1);
        this.aH.setTextSize(this.aw.n(12));
        this.aH.setTextAlign(Paint.Align.CENTER);
        this.aH.setAntiAlias(true);
        p0.drawText(String.valueOf(this.aO), (int) this.aI.centerX(), (int) (this.aI.centerY() - ((this.aH.descent() + this.aH.ascent()) / 2.0f)), this.aH);
        if (z) {
            invalidate();
        }
    }

    protected void safedk_dz_onVisibilityChanged_102667d906a6b29fef042d4fbfcb3677(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (p1 == 0) {
            this.aJ = SystemClock.uptimeMillis();
        }
    }
}
