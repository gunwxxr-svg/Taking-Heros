package com.facebook.ads.internal.view.component.a;

import android.graphics.Typeface;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class n extends LinearLayout {
    public static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private final com.facebook.ads.internal.view.component.j g;
    private final com.facebook.ads.internal.view.component.f h;

    @Nullable
    private m i;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/n;-><clinit>()V");
            safedk_n_clinit_676c423e10175654053236cbc51a27cc();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/n;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(e eVar, com.facebook.ads.internal.adapters.b.h hVar, com.facebook.ads.internal.view.component.a.InterfaceC0060a interfaceC0060a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, interfaceC0060a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/n;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(e p1, com.facebook.ads.internal.adapters.b.h p2, com.facebook.ads.internal.view.component.a.InterfaceC0060a p3, StartTimeStats p4) {
        super(p1.a());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/n;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V")) {
            return;
        }
        super(p1.a());
        setOrientation(1);
        setGravity(17);
        this.h = new com.facebook.ads.internal.view.component.f(p1.a());
        this.h.setFullCircleCorners(true);
        setupIconView(p1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(b, b);
        View view = this.h;
        if (view != null) {
            addView(view, layoutParams);
        }
        layoutParams.bottomMargin = c;
        this.g = new com.facebook.ads.internal.view.component.j(getContext(), p2, true, true, false);
        x.a((View) this.g);
        this.g.setTitleGravity(17);
        this.g.setDescriptionGravity(17);
        this.g.a(true, 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(e, 0, e, c);
        View view2 = this.g;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        x.a((View) this.g);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = f;
        layoutParams3.bottomMargin = c;
        if (p1.k() == 1) {
            this.i = new m(p1, p1.g().d().get(0).b().b(), p2, p3);
            View view3 = this.i;
            if (view3 != null) {
                addView(view3, layoutParams3);
                return;
            }
            return;
        }
        com.facebook.ads.internal.adapters.b.h hVar = new com.facebook.ads.internal.adapters.b.h();
        hVar.a(654311423);
        com.facebook.ads.internal.view.component.a aVar = new com.facebook.ads.internal.view.component.a(p1.a(), true, false, "com.facebook.ads.interstitial.clicked", hVar, p1.b(), p1.c(), p1.e(), p1.f());
        aVar.a(p1.g().d().get(0).b(), p1.g().c(), new HashMap(), p3);
        aVar.setPadding(d, c, d, c);
        aVar.setBackgroundColor(0);
        aVar.setTextColor(-1);
        aVar.setTypeface(Typeface.defaultFromStyle(1));
        if (aVar != null) {
            addView(aVar, layoutParams3);
        }
    }

    static void safedk_n_clinit_676c423e10175654053236cbc51a27cc() {
        a = (int) (x.b * 275.0f);
        b = (int) (x.b * 56.0f);
        c = (int) (x.b * 4.0f);
        d = (int) (x.b * 8.0f);
        e = (int) (x.b * 16.0f);
        f = (int) (x.b * 20.0f);
    }

    private void safedk_n_setupIconView_cc20a06738143090e6e99467977e7905(e p0) {
        com.facebook.ads.internal.view.c.d dVar = new com.facebook.ads.internal.view.c.d(this.h);
        dVar.a(b, b);
        dVar.a(p0.g().a().b());
    }

    private void setupIconView(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;->setupIconView(Lcom/facebook/ads/internal/view/component/a/e;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/n;->setupIconView(Lcom/facebook/ads/internal/view/component/a/e;)V");
            safedk_n_setupIconView_cc20a06738143090e6e99467977e7905(eVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/n;->setupIconView(Lcom/facebook/ads/internal/view/component/a/e;)V");
        }
    }

    public void a(String str, String str2, String str3, boolean z, boolean z2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
            safedk_n_a_5d157bf7f2b35e2ba090d805af421adf(str, str2, str3, z, z2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        }
    }

    @Nullable
    public m getSwipeUpCtaButton() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/n;->getSwipeUpCtaButton()Lcom/facebook/ads/internal/view/component/a/m;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (m) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a/m;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/n;->getSwipeUpCtaButton()Lcom/facebook/ads/internal/view/component/a/m;");
        m mVarSafedk_n_getSwipeUpCtaButton_e7c7656ae50eea591ffd71a0697668d4 = safedk_n_getSwipeUpCtaButton_e7c7656ae50eea591ffd71a0697668d4();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/n;->getSwipeUpCtaButton()Lcom/facebook/ads/internal/view/component/a/m;");
        return mVarSafedk_n_getSwipeUpCtaButton_e7c7656ae50eea591ffd71a0697668d4;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_n_a_5d157bf7f2b35e2ba090d805af421adf(String p0, String p1, String p2, boolean p3, boolean p4) {
        this.g.a(p0, p1, p2, p3, p4);
    }

    @Nullable
    public m safedk_n_getSwipeUpCtaButton_e7c7656ae50eea591ffd71a0697668d4() {
        return this.i;
    }
}
