package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class l extends ViewGroup {
    private static final int a = 0;
    private int b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/l;-><clinit>()V");
            safedk_l_clinit_40064b7c6ddf64fe932bc9cc9d5d3235();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/l;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/l;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/l;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/l;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/l;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            setMotionEventSplittingEnabled(false);
        }
    }

    static void safedk_l_clinit_40064b7c6ddf64fe932bc9cc9d5d3235() {
        a = (int) (8.0f * x.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/l;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/l;->onLayout(ZIIII)V");
            safedk_l_onLayout_321264a9a547e32d86acf2ec0e803fa9(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/l;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/l;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/l;->onMeasure(II)V");
            safedk_l_onMeasure_49aac545fccf2af61c5f390916c4554b(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/l;->onMeasure(II)V");
        }
    }

    protected void safedk_l_onLayout_321264a9a547e32d86acf2ec0e803fa9(boolean p0, int p1, int p2, int p3, int p4) {
        int i = p3 - p1;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (paddingLeft + measuredWidth > i) {
                paddingLeft = getPaddingLeft();
                paddingTop += this.b;
            }
            childAt.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, measuredHeight + paddingTop);
            paddingLeft += a + measuredWidth;
        }
    }

    protected void safedk_l_onMeasure_49aac545fccf2af61c5f390916c4554b(int p0, int p1) {
        int size = (View.MeasureSpec.getSize(p0) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(p1) - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        int i = getChildCount() > 0 ? 1 : 0;
        int iMax = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
            int measuredWidth = childAt.getMeasuredWidth();
            iMax = Math.max(iMax, childAt.getMeasuredHeight() + a);
            if (paddingLeft + measuredWidth > size) {
                i++;
                paddingLeft = getPaddingLeft();
            }
            paddingLeft += a + measuredWidth;
        }
        this.b = iMax;
        setMeasuredDimension(size, (i * this.b) + a);
    }
}
