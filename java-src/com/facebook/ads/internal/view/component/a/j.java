package com.facebook.ads.internal.view.component.a;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
class j extends c {
    private static final int c = 0;
    private final k d;
    private int e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/j;-><clinit>()V");
            safedk_j_clinit_39e3485e83fad8b94c55e30428e819db();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/j;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(e eVar, com.facebook.ads.internal.adapters.b.h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/j;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(e p1, com.facebook.ads.internal.adapters.b.h p2, StartTimeStats p3) {
        super(p1, p2, true);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/j;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;)V")) {
            return;
        }
        super(p1, p2, true);
        this.d = new k(p1.a(), p1.d());
        this.d.a(p1.h(), p1.i());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        View view = this.d;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    static void safedk_j_clinit_39e3485e83fad8b94c55e30428e819db() {
        c = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public void a(com.facebook.ads.internal.adapters.b.l lVar, String str, double d) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a(lVar, str, d);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/j;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        safedk_j_a_139a1bfdd3553855a95fa0402185a78d(lVar, str, d);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/j;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/j;->a()Z");
        boolean zSafedk_j_a_a202bef974a3ef5a23020a5a030ec3e3 = safedk_j_a_a202bef974a3ef5a23020a5a030ec3e3();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/j;->a()Z");
        return zSafedk_j_a_a202bef974a3ef5a23020a5a030ec3e3;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public int getExactMediaHeightIfAvailable() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/j;->getExactMediaHeightIfAvailable()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.getExactMediaHeightIfAvailable();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/j;->getExactMediaHeightIfAvailable()I");
        int iSafedk_j_getExactMediaHeightIfAvailable_750e524e9b0401113f49fe9696ff7747 = safedk_j_getExactMediaHeightIfAvailable_750e524e9b0401113f49fe9696ff7747();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/j;->getExactMediaHeightIfAvailable()I");
        return iSafedk_j_getExactMediaHeightIfAvailable_750e524e9b0401113f49fe9696ff7747;
    }

    @Override // com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_j_a_139a1bfdd3553855a95fa0402185a78d(com.facebook.ads.internal.adapters.b.l p0, String p1, double p2) {
        super.a(p0, p1, p2);
        if (p2 > 0.0d) {
            int i = (int) (((double) (c - (a * 2))) / p2);
            if (x.a.heightPixels - i < n.a) {
                i = x.a.heightPixels - n.a;
            }
            this.d.a(i);
            this.e = i;
        }
    }

    public boolean safedk_j_a_a202bef974a3ef5a23020a5a030ec3e3() {
        return true;
    }

    public int safedk_j_getExactMediaHeightIfAvailable_750e524e9b0401113f49fe9696ff7747() {
        return this.e;
    }
}
