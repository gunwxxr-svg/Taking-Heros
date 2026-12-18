package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.LinearLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class aa extends LinearLayout {
    private final Paint a;
    private final float b;
    private int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public aa(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aa;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/aa;-><init>(Landroid/content/Context;)V");
    }

    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aa;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/aa;->a(I)V");
            safedk_aa_a_4dcfab79c7c93f76ddc7f57d8d4c5f9e(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/aa;->a(I)V");
        }
    }

    public void b(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aa;->b(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/aa;->b(I)V");
            safedk_aa_b_6557013328de8238bf731b5547852ec5(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/aa;->b(I)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aa;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/aa;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_aa_onDraw_d340156d2550a00351a9c41cd2fcbd99(canvas);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/aa;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private aa(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aa;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/aa;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = 1.0f;
        this.c = 0;
        int iRound = Math.round(p1.getResources().getDisplayMetrics().density * 5.0f);
        setPadding(iRound, iRound, iRound, iRound);
        setBaselineAligned(false);
        this.a = new Paint();
        this.a.setStyle(Paint.Style.FILL);
    }

    public void safedk_aa_a_4dcfab79c7c93f76ddc7f57d8d4c5f9e(int p0) {
        this.a.setColor(p0);
        invalidate();
    }

    public void safedk_aa_onDraw_d340156d2550a00351a9c41cd2fcbd99(Canvas p0) {
        super.onDraw(p0);
        float f = getContext().getResources().getDisplayMetrics().density;
        if ((this.c & 1) > 0) {
            p0.drawRect(0.0f, 0.0f, p0.getWidth(), 1.0f * f, this.a);
        }
        if ((this.c & 2) > 0) {
            p0.drawRect(p0.getWidth() - (1.0f * f), 0.0f, p0.getWidth(), p0.getHeight(), this.a);
        }
        if ((this.c & 4) > 0) {
            p0.drawRect(0.0f, p0.getHeight() - (1.0f * f), p0.getWidth(), p0.getHeight(), this.a);
        }
        if ((this.c & 8) > 0) {
            p0.drawRect(0.0f, 0.0f, 1.0f * f, p0.getHeight(), this.a);
        }
    }

    public void safedk_aa_b_6557013328de8238bf731b5547852ec5(int p0) {
        this.c = p0;
    }
}
