package com.tapjoy.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ao extends ViewGroup {
    /* JADX WARN: Illegal instructions before constructor call */
    public ao(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/ao;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.generateLayoutParams(attrs);
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_ao_generateLayoutParams_48df62dc6f4773d43e98fcdb6cefe63b = safedk_ao_generateLayoutParams_48df62dc6f4773d43e98fcdb6cefe63b(attrs);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_ao_generateLayoutParams_48df62dc6f4773d43e98fcdb6cefe63b;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.generateLayoutParams(p);
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_ao_generateLayoutParams_5a4abae53c837bf42c0f5e139586229d = safedk_ao_generateLayoutParams_5a4abae53c837bf42c0f5e139586229d(p);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/ao;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_ao_generateLayoutParams_5a4abae53c837bf42c0f5e139586229d;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ao;->onLayout(ZIIII)V");
            safedk_ao_onLayout_5e56eb1e4d4312ce10aad10da76f37f7(changed, l, t, r, b);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ao;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ao;->onMeasure(II)V");
            safedk_ao_onMeasure_2a470863dab296f9c9d04ccf9edca69c(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ao;->onMeasure(II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ao(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ao;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/ao;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    public void safedk_ao_onMeasure_2a470863dab296f9c9d04ccf9edca69c(int p0, int p1) {
        int childCount = getChildCount();
        measureChildren(p0, p1);
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
            }
        }
        setMeasuredDimension(resolveSize(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), p0), resolveSize(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), p1));
    }

    protected void safedk_ao_onLayout_5e56eb1e4d4312ce10aad10da76f37f7(boolean p0, int p1, int p2, int p3, int p4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
            }
        }
    }

    public ViewGroup.LayoutParams safedk_ao_generateLayoutParams_48df62dc6f4773d43e98fcdb6cefe63b(AttributeSet p0) {
        return new ViewGroup.LayoutParams(getContext(), p0);
    }

    protected ViewGroup.LayoutParams safedk_ao_generateLayoutParams_5a4abae53c837bf42c0f5e139586229d(ViewGroup.LayoutParams p0) {
        return new ViewGroup.LayoutParams(p0);
    }
}
