package com.facebook.ads.internal.view.component.a;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class i extends c {
    private static final int c = 0;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/i;-><clinit>()V");
            safedk_i_clinit_c3699043438c18f6dc34ec53d9b7ba7a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/i;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(e eVar, com.facebook.ads.internal.adapters.b.h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/i;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/i;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:15:0x009e  */
    private i(e p1, com.facebook.ads.internal.adapters.b.h p2, StartTimeStats p3) {
        super(p1, p2, true);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/i;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/i;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V")) {
            return;
        }
        super(p1, p2, true);
        RelativeLayout relativeLayout = new RelativeLayout(p1.a());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(c / 2, -2);
        layoutParams.addRule(12);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1778384896, 0});
        gradientDrawable.setCornerRadius(0.0f);
        gradientDrawable.setGradientType(0);
        x.a(relativeLayout, gradientDrawable);
        new LinearLayout.LayoutParams(-2, -2).setMargins(a, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.setMargins(0, 0, 0, 0);
        layoutParams2.weight = 1.0f;
        if (p1.h() != null) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins(0, 0, 0, 0);
            com.facebook.ads.internal.view.i.c.o oVarH = p1.h();
            if (oVarH != null) {
                relativeLayout.addView(oVarH, layoutParams3);
            }
        }
        View viewD = p1.d();
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(c / 2, -1);
        layoutParams4.addRule(13);
        layoutParams4.addRule(9);
        if (viewD != null) {
            addView(viewD, layoutParams4);
            if (relativeLayout != null) {
                addView(relativeLayout, layoutParams);
            }
        } else {
            addView(relativeLayout, layoutParams);
        }
        if (p1.i() != null) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(b, b);
            layoutParams5.addRule(12);
            layoutParams5.setMargins(a, a + p1.j(), a, a);
            View viewI = p1.i();
            if (viewI != null) {
                addView(viewI, layoutParams5);
            }
        }
    }

    static void safedk_i_clinit_c3699043438c18f6dc34ec53d9b7ba7a() {
        c = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/i;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/i;->a()Z");
        boolean zSafedk_i_a_eaf3b6cb4b92bddf614857403aa8547a = safedk_i_a_eaf3b6cb4b92bddf614857403aa8547a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/i;->a()Z");
        return zSafedk_i_a_eaf3b6cb4b92bddf614857403aa8547a;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public int getExactMediaWidthIfAvailable() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/i;->getExactMediaWidthIfAvailable()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.getExactMediaWidthIfAvailable();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/i;->getExactMediaWidthIfAvailable()I");
        int iSafedk_i_getExactMediaWidthIfAvailable_20dacb854d1926731cf7c59bf2c6f838 = safedk_i_getExactMediaWidthIfAvailable_20dacb854d1926731cf7c59bf2c6f838();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/i;->getExactMediaWidthIfAvailable()I");
        return iSafedk_i_getExactMediaWidthIfAvailable_20dacb854d1926731cf7c59bf2c6f838;
    }

    @Override // com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean safedk_i_a_eaf3b6cb4b92bddf614857403aa8547a() {
        return true;
    }

    public int safedk_i_getExactMediaWidthIfAvailable_20dacb854d1926731cf7c59bf2c6f838() {
        return c / 2;
    }
}
