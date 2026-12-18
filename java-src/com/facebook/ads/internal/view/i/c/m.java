package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.widget.Button;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class m extends Button {
    private final Path a;
    private final Path b;
    private final Paint c;
    private final Path d;
    private boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private m(Context p1, StartTimeStats p2) {
        this(p1, false);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;)V")) {
            this(p1, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Context context, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(Context p1, final boolean p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/m;-><init>(Landroid/content/Context;Z)V")) {
            return;
        }
        super(p1);
        this.e = false;
        this.a = new Path();
        this.b = new Path();
        this.d = new Path();
        this.c = new Paint() { // from class: com.facebook.ads.internal.view.i.c.m.1
            {
                setStyle(Paint.Style.FILL_AND_STROKE);
                setStrokeCap(Paint.Cap.ROUND);
                setStrokeWidth(3.0f);
                setAntiAlias(true);
                setColor(p2 ? -1 : -10066330);
            }
        };
        setClickable(true);
        x.a(this, 0);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/m;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_m_onDraw_62c848976fd76bc1050bb6eac6ccbf98(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/m;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_m_onDraw_62c848976fd76bc1050bb6eac6ccbf98(Canvas p0) {
        if (p0.isHardwareAccelerated() && Build.VERSION.SDK_INT < 17) {
            setLayerType(1, null);
        }
        float fMax = Math.max(p0.getWidth(), p0.getHeight()) / 100.0f;
        if (this.e) {
            this.d.rewind();
            this.d.moveTo(26.5f * fMax, 15.5f * fMax);
            this.d.lineTo(26.5f * fMax, 84.5f * fMax);
            this.d.lineTo(90.0f * fMax, 50.0f * fMax);
            this.d.lineTo(26.5f * fMax, fMax * 15.5f);
            this.d.close();
            p0.drawPath(this.d, this.c);
        } else {
            this.a.rewind();
            this.a.moveTo(29.0f * fMax, 21.0f * fMax);
            this.a.lineTo(29.0f * fMax, 79.0f * fMax);
            this.a.lineTo(45.0f * fMax, 79.0f * fMax);
            this.a.lineTo(45.0f * fMax, 21.0f * fMax);
            this.a.lineTo(29.0f * fMax, 21.0f * fMax);
            this.a.close();
            this.b.rewind();
            this.b.moveTo(55.0f * fMax, 21.0f * fMax);
            this.b.lineTo(55.0f * fMax, 79.0f * fMax);
            this.b.lineTo(71.0f * fMax, 79.0f * fMax);
            this.b.lineTo(71.0f * fMax, 21.0f * fMax);
            this.b.lineTo(55.0f * fMax, fMax * 21.0f);
            this.b.close();
            p0.drawPath(this.a, this.c);
            p0.drawPath(this.b, this.c);
        }
        super.onDraw(p0);
    }

    public void safedk_m_setChecked_dcae84a183bbc6679eaa54edb60a287a(boolean p0) {
        this.e = p0;
        refreshDrawableState();
        invalidate();
    }

    public void setChecked(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/m;->setChecked(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/m;->setChecked(Z)V");
            safedk_m_setChecked_dcae84a183bbc6679eaa54edb60a287a(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/m;->setChecked(Z)V");
        }
    }
}
