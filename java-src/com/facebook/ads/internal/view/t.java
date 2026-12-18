package com.facebook.ads.internal.view;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class t extends com.facebook.ads.internal.view.component.f {

    @Nullable
    private ImageView.ScaleType a;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/t;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/t;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private t(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/t;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/t;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    @Override // com.facebook.ads.internal.view.component.f, android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/t;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/t;->onMeasure(II)V");
            safedk_t_onMeasure_1f40f565a00b62206da03634981eedf9(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/t;->onMeasure(II)V");
        }
    }

    protected void safedk_t_onMeasure_1f40f565a00b62206da03634981eedf9(int p0, int p1) {
        int size = View.MeasureSpec.getSize(p1);
        int size2 = View.MeasureSpec.getSize(p0);
        if (View.MeasureSpec.getMode(p0) == 1073741824 && View.MeasureSpec.getMode(p1) == 1073741824) {
            int iMin = Math.min(size2, size);
            setMeasuredDimension(iMin, iMin);
        } else if (View.MeasureSpec.getMode(p0) == 1073741824) {
            if (size > 0) {
                size2 = Math.min(size2, size);
            }
            setMeasuredDimension(size2, size2);
        } else if (View.MeasureSpec.getMode(p1) == 1073741824) {
            int iMin2 = size2 > 0 ? Math.min(size2, size) : size;
            setMeasuredDimension(iMin2, iMin2);
        } else {
            super.onMeasure(p0, p1);
        }
        if (this.a != null) {
            super.setScaleType(this.a);
        }
    }

    public void safedk_t_setScaleType_928859d9ede001f5c1d5717a0cc16a1b(ImageView.ScaleType p0) {
        this.a = p0;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/t;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setScaleType(scaleType);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/t;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
        safedk_t_setScaleType_928859d9ede001f5c1d5717a0cc16a1b(scaleType);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/t;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
    }
}
