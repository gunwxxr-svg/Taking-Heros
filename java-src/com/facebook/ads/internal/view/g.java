package com.facebook.ads.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class g extends View {
    private Paint a;
    private Paint b;
    private Paint c;
    private int d;
    private boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Context context, int i, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;IZ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;IZ)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g(Context p1, int p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;IZ)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;IZ)V")) {
            return;
        }
        super(p1);
        this.d = p2;
        this.e = p3;
        if (p3) {
            this.a = new Paint();
            this.a.setColor(-3355444);
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setStrokeWidth(3.0f);
            this.a.setAntiAlias(true);
            this.b = new Paint();
            this.b.setColor(-1287371708);
            this.b.setStyle(Paint.Style.FILL);
            this.b.setAntiAlias(true);
            this.c = new Paint();
            this.c.setColor(-1);
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(6.0f);
            this.c.setAntiAlias(true);
        }
        float f = com.facebook.ads.internal.w.b.x.b;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (this.d * f), (int) (f * this.d));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private g(Context p1, StartTimeStats p2) {
        this(p1, 60, true);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/g;-><init>(Landroid/content/Context;)V")) {
            this(p1, 60, true);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_g_onDraw_d2601d81638491e42f795c8685128aa0(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_g_onDraw_d2601d81638491e42f795c8685128aa0(Canvas p0) {
        if (this.e) {
            if (p0.isHardwareAccelerated() && Build.VERSION.SDK_INT < 17) {
                setLayerType(1, null);
            }
            int iMin = Math.min(p0.getWidth(), p0.getHeight());
            int i = iMin / 2;
            int i2 = iMin / 2;
            int i3 = (i * 2) / 3;
            p0.drawCircle(i, i2, i3, this.a);
            p0.drawCircle(i, i2, i3 - 2, this.b);
            int i4 = iMin / 3;
            int i5 = iMin / 3;
            p0.drawLine(i4, i5, i4 * 2, i5 * 2, this.c);
            p0.drawLine(i4 * 2, i5, i4, i5 * 2, this.c);
        }
        super.onDraw(p0);
    }
}
