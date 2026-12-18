package com.facebook.ads.internal.view.e;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class b extends RelativeLayout {
    private final Paint a;
    private final RectF b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, String p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/e/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        float f = p1.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(p1);
        textView.setTextColor(-16777216);
        textView.setTextSize(16.0f);
        textView.setText(p2);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        int i = (int) (f * 6.0f);
        textView.setPadding(i, i, i, i);
        if (textView != null) {
            addView(textView);
        }
        this.a = new Paint();
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(-1);
        this.b = new RectF();
        x.a((View) this, 0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/b;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/b;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_b_onDraw_5a0e9e86e87a70869239b93d5178cb97(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/b;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_b_onDraw_5a0e9e86e87a70869239b93d5178cb97(Canvas p0) {
        float f = getContext().getResources().getDisplayMetrics().density;
        this.b.set(0.0f, 0.0f, getWidth(), getHeight());
        p0.drawRoundRect(this.b, 10.0f * f, f * 10.0f, this.a);
        super.onDraw(p0);
    }
}
