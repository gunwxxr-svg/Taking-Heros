package com.facebook.ads.internal.view.component.a;

import android.content.res.Resources;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class f extends c {
    private static final int c = 0;
    private final k d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/f;-><clinit>()V");
            safedk_f_clinit_ba0a1f6f021afb609f6ab6f38ec31924();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(e eVar, boolean z, com.facebook.ads.internal.adapters.b.h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;-><init>(Lcom/facebook/ads/internal/view/component/a/e;ZLcom/facebook/ads/internal/adapters/b/h;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, z, hVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;-><init>(Lcom/facebook/ads/internal/view/component/a/e;ZLcom/facebook/ads/internal/adapters/b/h;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:10:0x0093  */
    private f(e p1, boolean p2, com.facebook.ads.internal.adapters.b.h p3, StartTimeStats p4) {
        super(p1, p3, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;-><init>(Lcom/facebook/ads/internal/view/component/a/e;ZLcom/facebook/ads/internal/adapters/b/h;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/f;-><init>(Lcom/facebook/ads/internal/view/component/a/e;ZLcom/facebook/ads/internal/adapters/b/h;)V")) {
            return;
        }
        super(p1, p3, p2);
        this.d = new k(p1.a(), p1.d());
        this.d.a(p1.h(), p1.i(), 10, getTitleDescContainer(), p2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(a, a, a, a);
        getCtaButton().setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(p1.a());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(2, getCtaButton().getId());
        frameLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(a, 0, a, 0);
        k kVar = this.d;
        if (kVar != null) {
            frameLayout.addView(kVar, layoutParams3);
            if (frameLayout != null) {
                addView(frameLayout);
            }
        } else {
            addView(frameLayout);
        }
        com.facebook.ads.internal.view.component.a ctaButton = getCtaButton();
        if (ctaButton != null) {
            addView(ctaButton);
        }
    }

    static void safedk_f_clinit_ba0a1f6f021afb609f6ab6f38ec31924() {
        c = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public void a(com.facebook.ads.internal.adapters.b.l lVar, String str, double d) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a(lVar, str, d);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/f;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        safedk_f_a_4b79716eab327a2d007427b356c9cf6e(lVar, str, d);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/f;->a()Z");
        boolean zSafedk_f_a_2284d600f029063aa3221bf1c58e6965 = safedk_f_a_2284d600f029063aa3221bf1c58e6965();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;->a()Z");
        return zSafedk_f_a_2284d600f029063aa3221bf1c58e6965;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    protected boolean c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;->c()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.c();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/f;->c()Z");
        boolean zSafedk_f_c_2320d408b92f2035b481bfcd88271750 = safedk_f_c_2320d408b92f2035b481bfcd88271750();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;->c()Z");
        return zSafedk_f_c_2320d408b92f2035b481bfcd88271750;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    protected boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/f;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.e();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/f;->e()Z");
        boolean zSafedk_f_e_fd85adfa09c809edb7361def5df8f3bc = safedk_f_e_fd85adfa09c809edb7361def5df8f3bc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/f;->e()Z");
        return zSafedk_f_e_fd85adfa09c809edb7361def5df8f3bc;
    }

    @Override // com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean safedk_f_a_2284d600f029063aa3221bf1c58e6965() {
        return false;
    }

    public void safedk_f_a_4b79716eab327a2d007427b356c9cf6e(com.facebook.ads.internal.adapters.b.l p0, String p1, double p2) {
        super.a(p0, p1, p2);
        if (p2 > 0.0d) {
            this.d.a((int) (((double) (c - (a * 2))) / p2));
        }
    }

    protected boolean safedk_f_c_2320d408b92f2035b481bfcd88271750() {
        return false;
    }

    protected boolean safedk_f_e_fd85adfa09c809edb7361def5df8f3bc() {
        return false;
    }
}
