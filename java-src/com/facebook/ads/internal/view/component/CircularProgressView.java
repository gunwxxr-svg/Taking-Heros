package com.facebook.ads.internal.view.component;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.annotation.Keep;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class CircularProgressView extends View {
    private final float a;
    private final RectF b;
    private final Paint c;
    private final Paint d;
    private float e;

    /* JADX WARN: Illegal instructions before constructor call */
    public CircularProgressView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CircularProgressView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/CircularProgressView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = 3.0f * Resources.getSystem().getDisplayMetrics().density;
        this.e = 0.0f;
        this.b = new RectF();
        this.c = new Paint(1);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setStrokeWidth(this.a);
        this.d = new Paint(1);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(this.a);
    }

    public void a(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->a(II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->a(II)V");
            safedk_CircularProgressView_a_97326213b1e56ebf2371b8630d2da638(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->a(II)V");
        }
    }

    @Keep
    public float getProgress() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->getProgress()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->getProgress()F");
        float fSafedk_CircularProgressView_getProgress_382a7cfb5e23852a4b0019b089886afc = safedk_CircularProgressView_getProgress_382a7cfb5e23852a4b0019b089886afc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->getProgress()F");
        return fSafedk_CircularProgressView_getProgress_382a7cfb5e23852a4b0019b089886afc;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_CircularProgressView_onDraw_8fdd2f091c5dee409b5c9e5e3e0b4e08(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->onMeasure(II)V");
            safedk_CircularProgressView_onMeasure_55d561703e30e36393276c1855534999(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->onMeasure(II)V");
        }
    }

    public void safedk_CircularProgressView_a_97326213b1e56ebf2371b8630d2da638(int p0, int p1) {
        this.c.setColor(p0);
        this.d.setColor(p1);
    }

    @Keep
    public float safedk_CircularProgressView_getProgress_382a7cfb5e23852a4b0019b089886afc() {
        return this.e;
    }

    protected void safedk_CircularProgressView_onDraw_8fdd2f091c5dee409b5c9e5e3e0b4e08(Canvas p0) {
        super.onDraw(p0);
        p0.drawArc(this.b, 0.0f, 360.0f, false, this.c);
        p0.drawArc(this.b, -90.0f, (this.e * 360.0f) / 100.0f, false, this.d);
    }

    protected void safedk_CircularProgressView_onMeasure_55d561703e30e36393276c1855534999(int p0, int p1) {
        int iMin = Math.min(getDefaultSize(getSuggestedMinimumHeight(), p1), getDefaultSize(getSuggestedMinimumWidth(), p0));
        setMeasuredDimension(iMin, iMin);
        this.b.set((this.a / 2.0f) + 0.0f + getPaddingLeft(), (this.a / 2.0f) + 0.0f + getPaddingTop(), (iMin - (this.a / 2.0f)) - getPaddingRight(), (iMin - (this.a / 2.0f)) - getPaddingBottom());
    }

    public void safedk_CircularProgressView_setProgressWithAnimation_55660691ed7a749a0697f8546d27be38(float p0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", p0);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    @Keep
    public void safedk_CircularProgressView_setProgress_518487a118efcbdf214896d82a393c89(float p0) {
        this.e = Math.min(p0, 100.0f);
        postInvalidate();
    }

    @Keep
    public void setProgress(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgress(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgress(F)V");
            safedk_CircularProgressView_setProgress_518487a118efcbdf214896d82a393c89(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgress(F)V");
        }
    }

    public void setProgressWithAnimation(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgressWithAnimation(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgressWithAnimation(F)V");
            safedk_CircularProgressView_setProgressWithAnimation_55660691ed7a749a0697f8546d27be38(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/CircularProgressView;->setProgressWithAnimation(F)V");
        }
    }
}
