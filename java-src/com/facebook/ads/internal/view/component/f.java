package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.widget.ImageView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class f extends ImageView {
    private static final int a = 0;
    private static final float[] b = null;
    private final Path c;
    private final RectF d;
    private float[] e;
    private boolean f;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;-><clinit>()V");
            safedk_f_clinit_7ec9c441053dcdd2adcc9836872ab3ad();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private f(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/f;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = b;
        this.f = false;
        this.c = new Path();
        this.d = new RectF();
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    private float[] getRadiiForCircularImage() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;->getRadiiForCircularImage()[F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (float[]) DexBridge.generateEmptyObject("[F");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;->getRadiiForCircularImage()[F");
        float[] fArrSafedk_f_getRadiiForCircularImage_1f25082500d1138472233b026d507bc6 = safedk_f_getRadiiForCircularImage_1f25082500d1138472233b026d507bc6();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;->getRadiiForCircularImage()[F");
        return fArrSafedk_f_getRadiiForCircularImage_1f25082500d1138472233b026d507bc6;
    }

    static void safedk_f_clinit_7ec9c441053dcdd2adcc9836872ab3ad() {
        a = (int) (8.0f * x.b);
        b = new float[]{a, a, a, a, a, a, a, a};
    }

    private float[] safedk_f_getRadiiForCircularImage_1f25082500d1138472233b026d507bc6() {
        int iMin = Math.min(getWidth(), getHeight()) / 2;
        return new float[]{iMin, iMin, iMin, iMin, iMin, iMin, iMin, iMin};
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_f_onDraw_609d7b155a4f7aa2837e3991939032a9(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_f_onDraw_609d7b155a4f7aa2837e3991939032a9(Canvas p0) {
        this.d.set(0.0f, 0.0f, getWidth(), getHeight());
        this.c.reset();
        this.c.addRoundRect(this.d, this.f ? getRadiiForCircularImage() : this.e, Path.Direction.CW);
        p0.clipPath(this.c);
        super.onDraw(p0);
    }

    public void safedk_f_setFullCircleCorners_40482bf8d2b1c89ef4b3b4beb22c25d7(boolean p0) {
        this.f = p0;
    }

    public void safedk_f_setRadius_a519f4236396240f1f2fa8c73230393f(int p0) {
        int i = (int) (p0 * x.b);
        this.e = new float[]{i, i, i, i, i, i, i, i};
    }

    public void safedk_f_setRadius_b4f244cfb788701b8c7dc4b50ad4f443(float[] p0) {
        this.e = p0;
    }

    public void setFullCircleCorners(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;->setFullCircleCorners(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;->setFullCircleCorners(Z)V");
            safedk_f_setFullCircleCorners_40482bf8d2b1c89ef4b3b4beb22c25d7(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;->setFullCircleCorners(Z)V");
        }
    }

    public void setRadius(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;->setRadius(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;->setRadius(I)V");
            safedk_f_setRadius_a519f4236396240f1f2fa8c73230393f(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;->setRadius(I)V");
        }
    }

    public void setRadius(float[] fArr) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/f;->setRadius([F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/f;->setRadius([F)V");
            safedk_f_setRadius_b4f244cfb788701b8c7dc4b50ad4f443(fArr);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/f;->setRadius([F)V");
        }
    }
}
