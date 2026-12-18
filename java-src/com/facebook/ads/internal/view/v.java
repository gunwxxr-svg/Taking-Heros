package com.facebook.ads.internal.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class v extends TextView {
    private int a;
    private float b;
    private float c;

    /* JADX WARN: Illegal instructions before constructor call */
    public v(Context context, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/v;-><init>(Landroid/content/Context;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private v(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/v;-><init>(Landroid/content/Context;I)V")) {
            return;
        }
        super(p1);
        this.c = 8.0f;
        setMaxLines(p2);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/v;->onLayout(ZIIII)V");
        safedk_v_onLayout_0379cc767acb34a9b4bf10d1d8e513a3(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/v;->onLayout(ZIIII)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_v_onLayout_0379cc767acb34a9b4bf10d1d8e513a3(boolean p0, int p1, int p2, int p3, int p4) {
        super.setMaxLines(this.a + 1);
        super.setTextSize(this.b);
        int i = p3 - p1;
        int i2 = p4 - p2;
        measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 0));
        if (getMeasuredHeight() > i2) {
            float f = this.b;
            while (f > this.c) {
                f -= 0.5f;
                super.setTextSize(f);
                measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), 0);
                if (getMeasuredHeight() <= i2 && getLineCount() <= this.a) {
                    break;
                }
            }
        }
        super.setMaxLines(this.a);
        setMeasuredDimension(i, i2);
        super.onLayout(p0, p1, p2, p3, p4);
    }

    public void safedk_v_setMaxLines_906ec7c6cc7c2f6fae4fdebc8745fd55(int p0) {
        this.a = p0;
        super.setMaxLines(p0);
    }

    public void safedk_v_setMinTextSize_a9041a82abfe3e7549ca85348871a731(float p0) {
        this.c = p0;
    }

    public void safedk_v_setTextSize_5c32f1568d6c7c71754026a2152c7b22(float p0) {
        this.b = p0;
        super.setTextSize(p0);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;->setMaxLines(I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setMaxLines(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/v;->setMaxLines(I)V");
        safedk_v_setMaxLines_906ec7c6cc7c2f6fae4fdebc8745fd55(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/v;->setMaxLines(I)V");
    }

    public void setMinTextSize(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;->setMinTextSize(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/v;->setMinTextSize(F)V");
            safedk_v_setMinTextSize_a9041a82abfe3e7549ca85348871a731(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/v;->setMinTextSize(F)V");
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/v;->setTextSize(F)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setTextSize(f);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/v;->setTextSize(F)V");
        safedk_v_setTextSize_5c32f1568d6c7c71754026a2152c7b22(f);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/v;->setTextSize(F)V");
    }
}
