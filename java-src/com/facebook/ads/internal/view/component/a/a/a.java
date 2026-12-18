package com.facebook.ads.internal.view.component.a.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.view.component.a.e;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class a extends b {
    private static final int c = 0;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/a;-><clinit>()V");
            safedk_a_clinit_16f6ebda27a9a3fc0291418144e5d78f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    a(e eVar, h hVar, String str, com.facebook.ads.internal.view.e.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, str, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/a;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(e p1, h p2, String p3, com.facebook.ads.internal.view.e.a.a p4, StartTimeStats p5) {
        super(p1, p2, true, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/a/a;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V")) {
            super(p1, p2, true, p3, p4);
        }
    }

    static void safedk_a_clinit_16f6ebda27a9a3fc0291418144e5d78f() {
        c = (int) (12.0f * x.b);
    }

    @Override // com.facebook.ads.internal.view.component.a.a.b
    protected void a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/a;->a(Landroid/content/Context;)V");
            safedk_a_a_ef5a137c4f7e5a1e9bf8fd3ec16dde56(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/a;->a(Landroid/content/Context;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    protected boolean d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;->d()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.d();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/a;->d()Z");
        boolean zSafedk_a_d_79e3f1383323b0e34ac2c4b5a273d5a7 = safedk_a_d_79e3f1383323b0e34ac2c4b5a273d5a7();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/a;->d()Z");
        return zSafedk_a_d_79e3f1383323b0e34ac2c4b5a273d5a7;
    }

    @Override // com.facebook.ads.internal.view.component.a.a.b, com.facebook.ads.internal.view.component.a.c
    protected boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/a;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.e();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/a;->e()Z");
        boolean zSafedk_a_e_17fdebd226414746db266d5ec4cee1a6 = safedk_a_e_17fdebd226414746db266d5ec4cee1a6();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/a;->e()Z");
        return zSafedk_a_e_17fdebd226414746db266d5ec4cee1a6;
    }

    @Override // com.facebook.ads.internal.view.component.a.a.b, com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0064  */
    protected void safedk_a_a_ef5a137c4f7e5a1e9bf8fd3ec16dde56(Context p0) {
        j titleDescContainer = getTitleDescContainer();
        titleDescContainer.setAlignment(3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, getMediaContainer().getId());
        titleDescContainer.setLayoutParams(layoutParams);
        titleDescContainer.setPadding(c, c, c, c);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
        gradientDrawable.setCornerRadius(0.0f);
        x.a(titleDescContainer, gradientDrawable);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, getMediaContainer().getId());
        getCtaButton().setLayoutParams(layoutParams2);
        RelativeLayout mediaContainer = getMediaContainer();
        if (mediaContainer != null) {
            addView(mediaContainer);
            if (titleDescContainer != null) {
                addView(titleDescContainer);
            }
        } else {
            addView(titleDescContainer);
        }
        com.facebook.ads.internal.view.component.a ctaButton = getCtaButton();
        if (ctaButton != null) {
            addView(ctaButton);
        }
    }

    protected boolean safedk_a_d_79e3f1383323b0e34ac2c4b5a273d5a7() {
        return false;
    }

    protected boolean safedk_a_e_17fdebd226414746db266d5ec4cee1a6() {
        return false;
    }
}
