package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.ads.internal.view.a.c;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class NativeAdLayout extends FrameLayout {
    private View a;
    private int b;
    private int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdLayout(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdLayout(Context context, @Nullable AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdLayout(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.b = 0;
        this.c = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdLayout(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.b = 0;
        this.c = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdLayout;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = 0;
        this.c = 0;
    }

    public void clearAdReportingLayout() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;->clearAdReportingLayout()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdLayout;->clearAdReportingLayout()V");
            safedk_NativeAdLayout_clearAdReportingLayout_178a324ebf6e14d736724831f43dc484();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;->clearAdReportingLayout()V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdLayout;->onMeasure(II)V");
            safedk_NativeAdLayout_onMeasure_4ecd7d6f8f8c0d9dac4255a4b24b39e3(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;->onMeasure(II)V");
        }
    }

    public void safedk_NativeAdLayout_clearAdReportingLayout_178a324ebf6e14d736724831f43dc484() {
        x.a((ViewGroup) this);
        removeView(this.a);
        this.a = null;
    }

    protected void safedk_NativeAdLayout_onMeasure_4ecd7d6f8f8c0d9dac4255a4b24b39e3(int p0, int p1) {
        super.onMeasure(p0, p1);
        if (this.c > 0 && getMeasuredWidth() > this.c) {
            setMeasuredDimension(this.c, getMeasuredHeight());
        } else if (getMeasuredWidth() < this.b) {
            setMeasuredDimension(this.b, getMeasuredHeight());
        }
    }

    public void safedk_NativeAdLayout_setAdReportingLayout_67c55a5ef3a2ceb35e81f44f0cd78fc7(c p0) {
        this.a = p0;
        this.a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        x.a((ViewGroup) this);
        View view = this.a;
        if (view != null) {
            addView(view);
        }
    }

    public void safedk_NativeAdLayout_setMaxWidth_6afd6e476c58cf23ba04f8f8327e29c0(int p0) {
        this.c = p0;
    }

    public void safedk_NativeAdLayout_setMinWidth_ea87326790bc45228a039b67c426fc65(int p0) {
        this.b = p0;
    }

    public void setAdReportingLayout(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;->setAdReportingLayout(Lcom/facebook/ads/internal/view/a/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdLayout;->setAdReportingLayout(Lcom/facebook/ads/internal/view/a/c;)V");
            safedk_NativeAdLayout_setAdReportingLayout_67c55a5ef3a2ceb35e81f44f0cd78fc7(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;->setAdReportingLayout(Lcom/facebook/ads/internal/view/a/c;)V");
        }
    }

    public void setMaxWidth(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;->setMaxWidth(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdLayout;->setMaxWidth(I)V");
            safedk_NativeAdLayout_setMaxWidth_6afd6e476c58cf23ba04f8f8327e29c0(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;->setMaxWidth(I)V");
        }
    }

    public void setMinWidth(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdLayout;->setMinWidth(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdLayout;->setMinWidth(I)V");
            safedk_NativeAdLayout_setMinWidth_ea87326790bc45228a039b67c426fc65(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdLayout;->setMinWidth(I)V");
        }
    }
}
