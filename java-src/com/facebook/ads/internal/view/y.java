package com.facebook.ads.internal.view;

import android.content.Context;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class y extends com.facebook.ads.internal.view.i.a {
    /* JADX WARN: Illegal instructions before constructor call */
    public y(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/y;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/y;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private y(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/y;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/y;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    @Override // com.facebook.ads.internal.view.i.a, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/y;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/y;->onMeasure(II)V");
            safedk_y_onMeasure_18bc9bfea5d4f3b7ea4a60cdb436ede4(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/y;->onMeasure(II)V");
        }
    }

    protected void safedk_y_onMeasure_18bc9bfea5d4f3b7ea4a60cdb436ede4(int p0, int p1) {
        int i;
        int i2;
        if (View.MeasureSpec.getMode(p0) == 1073741824) {
            i = p0;
            i2 = p0;
        } else if (View.MeasureSpec.getMode(p1) == 1073741824) {
            i = p1;
            i2 = p1;
        } else {
            i = p1;
            i2 = p0;
        }
        super.onMeasure(i2, i);
    }
}
