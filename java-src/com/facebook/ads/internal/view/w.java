package com.facebook.ads.internal.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class w extends TextView {
    private float a;
    private float b;

    /* JADX WARN: Illegal instructions before constructor call */
    public w(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private w(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/w;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = 8.0f;
        super.setSingleLine();
        super.setMaxLines(1);
        this.a = getTextSize() / com.facebook.ads.internal.w.b.x.b;
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/w;->onLayout(ZIIII)V");
        safedk_w_onLayout_e1e249ce6f4b9e1da0e96c24860a8b05(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;->onLayout(ZIIII)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_w_onLayout_e1e249ce6f4b9e1da0e96c24860a8b05(boolean p0, int p1, int p2, int p3, int p4) {
        int i = p3 - p1;
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        for (float f = this.a; f >= this.b; f -= 0.5f) {
            super.setTextSize(f);
            measure(0, 0);
            if (getMeasuredWidth() <= i) {
                break;
            }
        }
        if (getMeasuredWidth() > i) {
            measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        super.onLayout(p0, p1, p2, p3, p4);
    }

    public void safedk_w_setMaxLines_b020be734caaa53f75033955ea55bfd6(int p0) {
    }

    public void safedk_w_setMinTextSize_6f3d7ed5d3e2b01b5079a4aac1cc719c(float p0) {
        if (p0 <= this.a) {
            this.b = p0;
        }
    }

    public void safedk_w_setSingleLine_d52e09d40649fffe4207b1115ce8d9f2(boolean p0) {
    }

    public void safedk_w_setTextSize_bcee17708fc8699cb8e367a0f653d875(float p0) {
        this.a = p0;
        super.setTextSize(p0);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;->setMaxLines(I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setMaxLines(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/w;->setMaxLines(I)V");
        safedk_w_setMaxLines_b020be734caaa53f75033955ea55bfd6(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;->setMaxLines(I)V");
    }

    public void setMinTextSize(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;->setMinTextSize(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/w;->setMinTextSize(F)V");
            safedk_w_setMinTextSize_6f3d7ed5d3e2b01b5079a4aac1cc719c(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;->setMinTextSize(F)V");
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;->setSingleLine(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setSingleLine(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/w;->setSingleLine(Z)V");
        safedk_w_setSingleLine_d52e09d40649fffe4207b1115ce8d9f2(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;->setSingleLine(Z)V");
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/w;->setTextSize(F)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setTextSize(f);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/w;->setTextSize(F)V");
        safedk_w_setTextSize_bcee17708fc8699cb8e367a0f653d875(f);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/w;->setTextSize(F)V");
    }
}
