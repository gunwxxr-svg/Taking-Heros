package com.facebook.ads.internal.view.component.a;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class b extends c {
    /* JADX WARN: Illegal instructions before constructor call */
    public b(e eVar, com.facebook.ads.internal.adapters.b.h hVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    private b(e p1, com.facebook.ads.internal.adapters.b.h p2, boolean p3, StartTimeStats p4) {
        super(p1, p2, true);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V")) {
            return;
        }
        super(p1, p2, true);
        RelativeLayout relativeLayout = new RelativeLayout(p1.a());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1778384896, 0});
        gradientDrawable.setCornerRadius(0.0f);
        gradientDrawable.setGradientType(0);
        x.a(relativeLayout, gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(p1.a());
        linearLayout.setOrientation(p3 ? 0 : 1);
        linearLayout.setGravity(80);
        x.a((View) linearLayout);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(a, 0, a, p1.h() == null ? a : a / 2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(p3 ? -2 : -1, -2);
        layoutParams3.setMargins(p3 ? a : 0, p3 ? 0 : a, 0, 0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(p3 ? 0 : -1, -2);
        layoutParams4.setMargins(0, 0, 0, 0);
        layoutParams4.weight = 1.0f;
        com.facebook.ads.internal.view.component.j titleDescContainer = getTitleDescContainer();
        if (titleDescContainer != null) {
            linearLayout.addView(titleDescContainer, layoutParams4);
        }
        com.facebook.ads.internal.view.component.a ctaButton = getCtaButton();
        if (ctaButton != null) {
            linearLayout.addView(ctaButton, layoutParams3);
            if (linearLayout != null) {
                relativeLayout.addView(linearLayout, layoutParams2);
            }
        } else {
            relativeLayout.addView(linearLayout, layoutParams2);
        }
        if (p1.h() != null) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams5.setMargins(0, 0, 0, 0);
            layoutParams5.addRule(3, linearLayout.getId());
            View viewH = p1.h();
            if (viewH != null) {
                relativeLayout.addView(viewH, layoutParams5);
            }
        }
        View viewD = p1.d();
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        if (viewD != null) {
            addView(viewD, layoutParams6);
            if (relativeLayout != null) {
                addView(relativeLayout, layoutParams);
            }
        } else {
            addView(relativeLayout, layoutParams);
        }
        if (p1.i() != null) {
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(b, b);
            layoutParams7.addRule(10);
            layoutParams7.addRule(11);
            layoutParams7.setMargins(a, a + p1.j(), a, a);
            View viewI = p1.i();
            if (viewI != null) {
                addView(viewI, layoutParams7);
            }
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/b;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/b;->a()Z");
        boolean zSafedk_b_a_e0f949377c3c99275a523d179f65b121 = safedk_b_a_e0f949377c3c99275a523d179f65b121();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/b;->a()Z");
        return zSafedk_b_a_e0f949377c3c99275a523d179f65b121;
    }

    @Override // com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean safedk_b_a_e0f949377c3c99275a523d179f65b121() {
        return true;
    }
}
