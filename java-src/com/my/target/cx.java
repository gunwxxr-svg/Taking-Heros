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

/* JADX INFO: compiled from: VideoProgressWheelNative.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cx extends View {

    @NonNull
    private final Paint aH;

    @NonNull
    private final Paint aI;

    @NonNull
    private final Paint aJ;

    @NonNull
    private RectF aK;
    private long aL;
    private float aM;
    private float aN;
    private float aO;
    private boolean aP;
    private int aQ;

    @NonNull
    private final cm uiUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public cx(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cx;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_cx_onDraw_145528431ac6da9c6c5d53fa33c83bd3(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/cx;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->onMeasure(II)V");
            safedk_cx_onMeasure_d202e2686efeaf30cd7d2294abe55fb0(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/cx;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int w, int h, int oldw, int oldh) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->onSizeChanged(IIII)V");
        safedk_cx_onSizeChanged_3d6aed0aa1ea9b5b6a62a10fcbc0afa7(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Lcom/my/target/cx;->onSizeChanged(IIII)V");
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(@NonNull View changedView, int visibility) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onVisibilityChanged(changedView, visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_cx_onVisibilityChanged_89f5473c25ea6e0059503c9fae762e87(changedView, visibility);
        startTimeStats.stopMeasure("Lcom/my/target/cx;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    public final void setDigit(int digit) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->setDigit(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->setDigit(I)V");
            safedk_cx_setDigit_f8c0d2a0e89e5f7270b65278fcd7f92d(digit);
            startTimeStats.stopMeasure("Lcom/my/target/cx;->setDigit(I)V");
        }
    }

    public final void setMax(float max) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->setMax(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->setMax(F)V");
            safedk_cx_setMax_64aa62015337b6cd2ece68e1b53fd589(max);
            startTimeStats.stopMeasure("Lcom/my/target/cx;->setMax(F)V");
        }
    }

    public final void setProgress(float progress) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;->setProgress(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cx;->setProgress(F)V");
            safedk_cx_setProgress_0294e9f813365fbf1cc966672668643b(progress);
            startTimeStats.stopMeasure("Lcom/my/target/cx;->setProgress(F)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cx(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cx;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cx;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aH = new Paint();
        this.aI = new Paint();
        this.aJ = new Paint();
        this.aK = new RectF();
        this.aL = 0L;
        this.aM = 0.0f;
        this.aN = 0.0f;
        this.aO = 230.0f;
        this.aP = false;
        this.uiUtils = cm.x(p1);
    }

    public void safedk_cx_setDigit_f8c0d2a0e89e5f7270b65278fcd7f92d(int p0) {
        this.aQ = p0;
    }

    public void safedk_cx_setProgress_0294e9f813365fbf1cc966672668643b(float p0) {
        if (this.aP) {
            this.aM = 0.0f;
            this.aP = false;
        }
        if (p0 > 1.0f) {
            p0 = 1.0f;
        } else if (p0 < 0.0f) {
            p0 = 0.0f;
        }
        if (p0 != this.aN) {
            if (this.aM == this.aN) {
                this.aL = SystemClock.uptimeMillis();
            }
            this.aN = Math.min(p0 * 360.0f, 360.0f);
            invalidate();
        }
    }

    public void safedk_cx_setMax_64aa62015337b6cd2ece68e1b53fd589(float p0) {
        if (p0 > 0.0f) {
            this.aO = 360.0f / p0;
        }
    }

    protected void safedk_cx_onMeasure_d202e2686efeaf30cd7d2294abe55fb0(int p0, int p1) {
        int iN = this.uiUtils.n(28) + getPaddingLeft() + getPaddingRight();
        int iN2 = this.uiUtils.n(28) + getPaddingTop() + getPaddingBottom();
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

    protected void safedk_cx_onSizeChanged_3d6aed0aa1ea9b5b6a62a10fcbc0afa7(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.aK = new RectF(getPaddingLeft() + this.uiUtils.n(1), getPaddingTop() + this.uiUtils.n(1), (p0 - getPaddingRight()) - this.uiUtils.n(1), (p1 - getPaddingBottom()) - this.uiUtils.n(1));
        this.aH.setColor(-1);
        this.aH.setAntiAlias(true);
        this.aH.setStyle(Paint.Style.STROKE);
        this.aH.setStrokeWidth(this.uiUtils.n(1));
        this.aI.setColor(DrawableConstants.TRANSPARENT_GRAY);
        this.aI.setAntiAlias(true);
        this.aI.setStyle(Paint.Style.FILL);
        this.aI.setStrokeWidth(this.uiUtils.n(4));
        invalidate();
    }

    protected void safedk_cx_onDraw_145528431ac6da9c6c5d53fa33c83bd3(Canvas p0) {
        boolean z;
        super.onDraw(p0);
        p0.drawOval(this.aK, this.aI);
        if (this.aM != this.aN) {
            this.aM = Math.min((((SystemClock.uptimeMillis() - this.aL) / 1000.0f) * this.aO) + this.aM, this.aN);
            this.aL = SystemClock.uptimeMillis();
            z = true;
        } else {
            z = false;
        }
        float f = this.aM;
        if (isInEditMode()) {
            f = 360.0f;
        }
        p0.drawArc(this.aK, -90.0f, f, false, this.aH);
        this.aJ.setColor(-1);
        this.aJ.setTextSize(this.uiUtils.n(12));
        this.aJ.setTextAlign(Paint.Align.CENTER);
        this.aJ.setAntiAlias(true);
        p0.drawText(String.valueOf(this.aQ), (int) this.aK.centerX(), (int) (this.aK.centerY() - ((this.aJ.descent() + this.aJ.ascent()) / 2.0f)), this.aJ);
        if (z) {
            invalidate();
        }
    }

    protected void safedk_cx_onVisibilityChanged_89f5473c25ea6e0059503c9fae762e87(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (p1 == 0) {
            this.aL = SystemClock.uptimeMillis();
        }
    }
}
