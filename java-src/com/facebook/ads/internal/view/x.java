package com.facebook.ads.internal.view;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class x extends ImageView {

    @Nullable
    private ImageView.ScaleType a;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/x;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/x;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private x(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/x;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/x;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/x;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/x;->onMeasure(II)V");
            safedk_x_onMeasure_c3176c11e01883a3e492370e920e3c03(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/x;->onMeasure(II)V");
        }
    }

    protected void safedk_x_onMeasure_c3176c11e01883a3e492370e920e3c03(int p0, int p1) {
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

    public void safedk_x_setScaleType_15b502c81175a93ba87b9ed533f8b19d(ImageView.ScaleType p0) {
        this.a = p0;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/x;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setScaleType(scaleType);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/x;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
        safedk_x_setScaleType_15b502c81175a93ba87b9ed533f8b19d(scaleType);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/x;->setScaleType(Landroid/widget/ImageView$ScaleType;)V");
    }
}
