package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class g extends RelativeLayout {
    protected int a;
    private final Path b;
    private final RectF c;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/g;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/g;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/g;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/g;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = (int) (4.0f * x.b);
        this.b = new Path();
        this.c = new RectF();
        x.a((View) this, 0);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/g;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/g;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_g_onDraw_2205e539a6e424d30038b95c740d69f8(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/g;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_g_onDraw_2205e539a6e424d30038b95c740d69f8(Canvas p0) {
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.reset();
        this.b.addRoundRect(this.c, this.a, this.a, Path.Direction.CW);
        p0.clipPath(this.b);
        super.onDraw(p0);
    }

    public void safedk_g_setCornerRadius_1aea6ad1622edc417ca6a335b6d7b932(int p0) {
        this.a = (int) (p0 * x.b);
    }

    public void setCornerRadius(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/g;->setCornerRadius(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/g;->setCornerRadius(I)V");
            safedk_g_setCornerRadius_1aea6ad1622edc417ca6a335b6d7b932(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/g;->setCornerRadius(I)V");
        }
    }
}
