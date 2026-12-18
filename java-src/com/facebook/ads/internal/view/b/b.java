package com.facebook.ads.internal.view.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(19)
public class b extends ProgressBar {
    private static final int a = 0;
    private static final int b = 0;
    private Rect c;
    private Paint d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/b;-><clinit>()V");
            safedk_b_clinit_1cdc0619e8ce700415a21ca12ef36244();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/b/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        setIndeterminate(false);
        setMax(100);
        setProgressDrawable(new LayerDrawable(new Drawable[]{new ColorDrawable(0), new ClipDrawable(new ColorDrawable(b), 3, 1)}));
        this.c = new Rect();
        this.d = new Paint();
        this.d.setStyle(Paint.Style.FILL);
        this.d.setColor(a);
    }

    static void safedk_b_clinit_1cdc0619e8ce700415a21ca12ef36244() {
        a = Color.argb(26, 0, 0, 0);
        b = Color.rgb(88, 144, 255);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/b;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_b_onDraw_6fcf645fb6f357061273ec69a3985096(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/b;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/b;->onMeasure(II)V");
            safedk_b_onMeasure_24718919cba7c8dda15bb90b43ddf6a5(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/b;->onMeasure(II)V");
        }
    }

    protected void safedk_b_onDraw_6fcf645fb6f357061273ec69a3985096(Canvas p0) {
        synchronized (this) {
            p0.drawRect(this.c, this.d);
            super.onDraw(p0);
        }
    }

    protected void safedk_b_onMeasure_24718919cba7c8dda15bb90b43ddf6a5(int p0, int p1) {
        synchronized (this) {
            super.onMeasure(p0, p1);
            this.c.set(0, 0, getMeasuredWidth(), 2);
        }
    }

    public void safedk_b_setProgress_5aa66608c5ba797487eb596835b2f74b(int p0) {
        synchronized (this) {
            super.setProgress(p0 == 100 ? 0 : Math.max(p0, 5));
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/b;->setProgress(I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setProgress(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/b;->setProgress(I)V");
        safedk_b_setProgress_5aa66608c5ba797487eb596835b2f74b(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/b;->setProgress(I)V");
    }
}
