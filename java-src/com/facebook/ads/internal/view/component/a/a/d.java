package com.facebook.ads.internal.view.component.a.a;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.view.component.a.e;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class d extends b {
    private static final int c = 0;
    private static final int d = 0;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/d;-><clinit>()V");
            safedk_d_clinit_c3a476fdfa36566921bb5f787add260a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/d;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    d(e eVar, h hVar, String str, com.facebook.ads.internal.view.e.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/d;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, str, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/d;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(e p1, h p2, String p3, com.facebook.ads.internal.view.e.a.a p4, StartTimeStats p5) {
        super(p1, p2, false, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/d;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/a/d;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Ljava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V")) {
            super(p1, p2, false, p3, p4);
        }
    }

    static void safedk_d_clinit_c3a476fdfa36566921bb5f787add260a() {
        c = (int) (20.0f * x.b);
        d = (int) (16.0f * x.b);
    }

    @Override // com.facebook.ads.internal.view.component.a.a.b
    protected void a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/d;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/d;->a(Landroid/content/Context;)V");
            safedk_d_a_cfe9079579c93516b150c9169537e901(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/d;->a(Landroid/content/Context;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    protected boolean b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/d;->b()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/d;->b()Z");
        boolean zSafedk_d_b_7584824f2d472b9a29a9b3fb3db27ed1 = safedk_d_b_7584824f2d472b9a29a9b3fb3db27ed1();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/d;->b()Z");
        return zSafedk_d_b_7584824f2d472b9a29a9b3fb3db27ed1;
    }

    @Override // com.facebook.ads.internal.view.component.a.a.b, com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_d_a_cfe9079579c93516b150c9169537e901(Context p0) {
        j titleDescContainer = getTitleDescContainer();
        titleDescContainer.setAlignment(3);
        titleDescContainer.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        titleDescContainer.setPadding(0, 0, 0, c);
        getCtaButton().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(p0);
        x.a(linearLayout, new ColorDrawable(-1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, getMediaContainer().getId());
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(d, d, d, d);
        if (titleDescContainer != null) {
            linearLayout.addView(titleDescContainer);
        }
        com.facebook.ads.internal.view.component.a ctaButton = getCtaButton();
        if (ctaButton != null) {
            linearLayout.addView(ctaButton);
        }
        RelativeLayout mediaContainer = getMediaContainer();
        if (mediaContainer != null) {
            addView(mediaContainer);
            if (linearLayout == null) {
                return;
            }
        }
        addView(linearLayout);
    }

    protected boolean safedk_d_b_7584824f2d472b9a29a9b3fb3db27ed1() {
        return false;
    }
}
