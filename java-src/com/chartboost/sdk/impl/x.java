package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class x extends bb {
    private Paint a;
    private Paint b;
    private Path c;
    private RectF d;
    private RectF e;
    private int f;
    private float g;
    private float h;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;-><init>(Landroid/content/Context;)V");
    }

    private void a(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->a(Landroid/content/Context;)V");
            safedk_x_a_67859f39d329a236b1f3ea60681fea4e(context);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->a(Landroid/content/Context;)V");
        }
    }

    public void a(float f) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->a(F)V");
            safedk_x_a_985de54a1856a5909f769896cce8bd39(f);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->a(F)V");
        }
    }

    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->a(I)V");
            safedk_x_a_b5ba73ceb8ebfc7fed3a0b3fae9d5bc1(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->a(I)V");
        }
    }

    @Override // com.chartboost.sdk.impl.bb
    protected void a(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->a(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->a(Landroid/graphics/Canvas;)V");
            safedk_x_a_ec20eea94ebdd7337a9f6cf1abbbe426(canvas);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->a(Landroid/graphics/Canvas;)V");
        }
    }

    public void b(float f) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->b(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->b(F)V");
            safedk_x_b_f4419c16a4d47c3e5a7892fc46dc6756(f);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->b(F)V");
        }
    }

    public void b(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->b(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->b(I)V");
            safedk_x_b_210c280006a4fb2e25e7c20dcedd38eb(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->b(I)V");
        }
    }

    public void c(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;->c(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/x;->c(I)V");
            safedk_x_c_babbeb3c8735d43597620472794da709(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/x;->c(I)V");
        }
    }

    @Override // com.chartboost.sdk.impl.bb, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private x(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/x;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/x;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.f = 0;
        a(p1);
    }

    private void safedk_x_a_67859f39d329a236b1f3ea60681fea4e(Context p0) {
        float f = p0.getResources().getDisplayMetrics().density;
        this.g = 4.5f * f;
        this.a = new Paint();
        this.a.setColor(-1);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(f * 1.0f);
        this.a.setAntiAlias(true);
        this.b = new Paint();
        this.b.setColor(-855638017);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setAntiAlias(true);
        this.c = new Path();
        this.e = new RectF();
        this.d = new RectF();
    }

    protected void safedk_x_a_ec20eea94ebdd7337a9f6cf1abbbe426(Canvas p0) {
        float f = getContext().getResources().getDisplayMetrics().density;
        this.d.set(0.0f, 0.0f, getWidth(), getHeight());
        int iMin = Math.min(1, Math.round(f * 0.5f));
        this.d.inset(iMin, iMin);
        this.c.reset();
        this.c.addRoundRect(this.d, this.g, this.g, Path.Direction.CW);
        p0.save();
        p0.clipPath(this.c);
        p0.drawColor(this.f);
        this.e.set(this.d);
        this.e.right = ((this.e.right - this.e.left) * this.h) + this.e.left;
        p0.drawRect(this.e, this.b);
        p0.restore();
        p0.drawRoundRect(this.d, this.g, this.g, this.a);
    }

    public void safedk_x_a_b5ba73ceb8ebfc7fed3a0b3fae9d5bc1(int p0) {
        this.f = p0;
        invalidate();
    }

    public void safedk_x_b_210c280006a4fb2e25e7c20dcedd38eb(int p0) {
        this.a.setColor(p0);
        invalidate();
    }

    public void safedk_x_c_babbeb3c8735d43597620472794da709(int p0) {
        this.b.setColor(p0);
        invalidate();
    }

    public void safedk_x_a_985de54a1856a5909f769896cce8bd39(float p0) {
        this.h = p0;
        if (getVisibility() != 8) {
            invalidate();
        }
    }

    public void safedk_x_b_f4419c16a4d47c3e5a7892fc46dc6756(float p0) {
        this.g = p0;
    }
}
