package com.inmobi.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class NativeContainerLayout extends ViewGroup {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;-><clinit>()V");
            safedk_NativeContainerLayout_clinit_a7b5f0950a3ac2eae88940ff8d120d58();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeContainerLayout(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.checkLayoutParams(layoutParams);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z");
        boolean zSafedk_NativeContainerLayout_checkLayoutParams_63bd0accbcef100de3338b66688b80b0 = safedk_NativeContainerLayout_checkLayoutParams_63bd0accbcef100de3338b66688b80b0(layoutParams);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z");
        return zSafedk_NativeContainerLayout_checkLayoutParams_63bd0accbcef100de3338b66688b80b0;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.generateDefaultLayoutParams();
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_NativeContainerLayout_generateDefaultLayoutParams_c0e12a12846627c6ad605c975d43ac63 = safedk_NativeContainerLayout_generateDefaultLayoutParams_c0e12a12846627c6ad605c975d43ac63();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_NativeContainerLayout_generateDefaultLayoutParams_c0e12a12846627c6ad605c975d43ac63;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.generateLayoutParams(layoutParams);
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_NativeContainerLayout_generateLayoutParams_79322276feb49bda1f010ccfcd08df51 = safedk_NativeContainerLayout_generateLayoutParams_79322276feb49bda1f010ccfcd08df51(layoutParams);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_NativeContainerLayout_generateLayoutParams_79322276feb49bda1f010ccfcd08df51;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;->onLayout(ZIIII)V");
            safedk_NativeContainerLayout_onLayout_e3330f7a07c5be5b45a7301bb925270d(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeContainerLayout;->onMeasure(II)V");
            safedk_NativeContainerLayout_onMeasure_4a77f7e3556f981a835842b8b5959e13(i, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeContainerLayout;->onMeasure(II)V");
        }
    }

    static void safedk_NativeContainerLayout_clinit_a7b5f0950a3ac2eae88940ff8d120d58() {
        a = NativeContainerLayout.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeContainerLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeContainerLayout;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeContainerLayout;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    protected void safedk_NativeContainerLayout_onMeasure_4a77f7e3556f981a835842b8b5959e13(int p0, int p1) {
        int iMax;
        measureChildren(p0, p1);
        int childCount = getChildCount();
        int i = 0;
        int i2 = 0;
        int iMax2 = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                int measuredWidth = aVar.a + childAt.getMeasuredWidth();
                int measuredHeight = aVar.b + childAt.getMeasuredHeight();
                iMax2 = Math.max(iMax2, measuredWidth);
                iMax = Math.max(i2, measuredHeight);
            } else {
                iMax = i2;
            }
            i++;
            i2 = iMax;
        }
        setMeasuredDimension(resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), p0), resolveSize(Math.max(i2, getSuggestedMinimumHeight()), p1));
    }

    protected ViewGroup.LayoutParams safedk_NativeContainerLayout_generateDefaultLayoutParams_c0e12a12846627c6ad605c975d43ac63() {
        return new a(-2, -2);
    }

    protected void safedk_NativeContainerLayout_onLayout_e3330f7a07c5be5b45a7301bb925270d(boolean p0, int p1, int p2, int p3, int p4) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                childAt.layout(aVar.a, aVar.b, aVar.a + childAt.getMeasuredWidth(), aVar.b + childAt.getMeasuredHeight());
            }
        }
    }

    protected boolean safedk_NativeContainerLayout_checkLayoutParams_63bd0accbcef100de3338b66688b80b0(ViewGroup.LayoutParams p0) {
        return p0 instanceof a;
    }

    protected ViewGroup.LayoutParams safedk_NativeContainerLayout_generateLayoutParams_79322276feb49bda1f010ccfcd08df51(ViewGroup.LayoutParams p0) {
        return new a(p0);
    }

    public static class a extends ViewGroup.LayoutParams {
        public int a;
        public int b;

        public a(int i, int i2) {
            super(i, i2);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
