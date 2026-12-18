package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class bb extends View {
    private Bitmap a;
    private Canvas b;

    /* JADX WARN: Illegal instructions before constructor call */
    public bb(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bb;-><init>(Landroid/content/Context;)V");
    }

    private void a(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bb;->a(Landroid/content/Context;)V");
            safedk_bb_a_7007ad2e1f0897ee214657ecfc78b9cc(context);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bb;->a(Landroid/content/Context;)V");
        }
    }

    private boolean b(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;->b(Landroid/graphics/Canvas;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bb;->b(Landroid/graphics/Canvas;)Z");
        boolean zSafedk_bb_b_59fd035681e86ed1eaf504458e216171 = safedk_bb_b_59fd035681e86ed1eaf504458e216171(canvas);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bb;->b(Landroid/graphics/Canvas;)Z");
        return zSafedk_bb_b_59fd035681e86ed1eaf504458e216171;
    }

    protected abstract void a(Canvas canvas);

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bb;->onDetachedFromWindow()V");
        safedk_bb_onDetachedFromWindow_58077578b7806a08ba83757da2e233fc();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bb;->onDetachedFromWindow()V");
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bb;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_bb_onDraw_08af7f89464b0c3a56a5c83b450bbe74(canvas);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bb;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bb(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bb;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/bb;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = null;
        this.b = null;
        a(p1);
    }

    private void safedk_bb_a_7007ad2e1f0897ee214657ecfc78b9cc(Context p0) {
        try {
            getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
        } catch (Exception e) {
        }
    }

    private boolean safedk_bb_b_59fd035681e86ed1eaf504458e216171(Canvas p0) {
        try {
            return ((Boolean) Canvas.class.getMethod("isHardwareAccelerated", new Class[0]).invoke(p0, new Object[0])).booleanValue();
        } catch (Exception e) {
            return false;
        }
    }

    protected void safedk_bb_onDraw_08af7f89464b0c3a56a5c83b450bbe74(Canvas p0) {
        Canvas canvas;
        Canvas canvas2;
        boolean zB = b(p0);
        if (zB) {
            if (this.a == null || this.a.getWidth() != p0.getWidth() || this.a.getHeight() != p0.getHeight()) {
                if (this.a != null && !this.a.isRecycled()) {
                    this.a.recycle();
                }
                try {
                    this.a = Bitmap.createBitmap(p0.getWidth(), p0.getHeight(), Bitmap.Config.ARGB_8888);
                    this.b = new Canvas(this.a);
                } catch (Throwable th) {
                    return;
                }
            }
            this.a.eraseColor(0);
            canvas2 = this.b;
            canvas = p0;
        } else {
            canvas = null;
            canvas2 = p0;
        }
        a(canvas2);
        if (zB) {
            canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
        }
    }

    protected void safedk_bb_onDetachedFromWindow_58077578b7806a08ba83757da2e233fc() {
        super.onDetachedFromWindow();
        if (this.a != null && !this.a.isRecycled()) {
            this.a.recycle();
        }
        this.a = null;
    }
}
