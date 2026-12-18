package com.facebook.ads.internal.view.component.a;

import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends RelativeLayout {
    static final int a = 0;
    static final int b = 0;
    private final com.facebook.ads.internal.view.component.j c;
    private final com.facebook.ads.internal.view.component.a d;
    private final com.facebook.ads.internal.s.c e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;-><clinit>()V");
            safedk_c_clinit_76de17b82cf10021e109cc1f94d70717();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected c(e eVar, com.facebook.ads.internal.adapters.b.h hVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(e p1, com.facebook.ads.internal.adapters.b.h p2, boolean p3, StartTimeStats p4) {
        super(p1.a());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/c;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;Z)V")) {
            return;
        }
        super(p1.a());
        this.e = p1.b();
        this.d = new com.facebook.ads.internal.view.component.a(p1.a(), d(), e(), "com.facebook.ads.interstitial.clicked", p2, p1.b(), p1.c(), p1.e(), p1.f());
        x.a(this.d);
        this.c = new com.facebook.ads.internal.view.component.j(getContext(), p2, p3, b(), c());
        x.a((View) this.c);
    }

    static void safedk_c_clinit_76de17b82cf10021e109cc1f94d70717() {
        a = (int) (16.0f * x.b);
        b = (int) (28.0f * x.b);
    }

    public void a(com.facebook.ads.internal.adapters.b.l lVar, String str, double d) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
            safedk_c_a_da39342ae736f28610e2e722f51af612(lVar, str, d);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->a(Lcom/facebook/ads/internal/adapters/b/l;Ljava/lang/String;D)V");
        }
    }

    public abstract boolean a();

    protected boolean b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->b()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->b()Z");
        boolean zSafedk_c_b_f09c7e6afbbb0846e32f0eaabb942c92 = safedk_c_b_f09c7e6afbbb0846e32f0eaabb942c92();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->b()Z");
        return zSafedk_c_b_f09c7e6afbbb0846e32f0eaabb942c92;
    }

    protected boolean c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->c()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->c()Z");
        boolean zSafedk_c_c_568dda8bfc918c45aee09ce5fc047cd2 = safedk_c_c_568dda8bfc918c45aee09ce5fc047cd2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->c()Z");
        return zSafedk_c_c_568dda8bfc918c45aee09ce5fc047cd2;
    }

    protected boolean d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->d()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->d()Z");
        boolean zSafedk_c_d_89c4a264802e2fe9cd5b247503d83e84 = safedk_c_d_89c4a264802e2fe9cd5b247503d83e84();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->d()Z");
        return zSafedk_c_d_89c4a264802e2fe9cd5b247503d83e84;
    }

    protected boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->e()Z");
        boolean zSafedk_c_e_a3e4cc8b05765033b107ea761baef084 = safedk_c_e_a3e4cc8b05765033b107ea761baef084();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->e()Z");
        return zSafedk_c_e_a3e4cc8b05765033b107ea761baef084;
    }

    public com.facebook.ads.internal.s.c getAdEventManager() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_c_getAdEventManager_990a0353112e312c6d4158466fdc49a2 = safedk_c_getAdEventManager_990a0353112e312c6d4158466fdc49a2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_c_getAdEventManager_990a0353112e312c6d4158466fdc49a2;
    }

    protected com.facebook.ads.internal.view.component.a getCtaButton() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->getCtaButton()Lcom/facebook/ads/internal/view/component/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->getCtaButton()Lcom/facebook/ads/internal/view/component/a;");
        com.facebook.ads.internal.view.component.a aVarSafedk_c_getCtaButton_355e21b0b83ccbbd0021759ea9eea4a6 = safedk_c_getCtaButton_355e21b0b83ccbbd0021759ea9eea4a6();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->getCtaButton()Lcom/facebook/ads/internal/view/component/a;");
        return aVarSafedk_c_getCtaButton_355e21b0b83ccbbd0021759ea9eea4a6;
    }

    public int getExactMediaHeightIfAvailable() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaHeightIfAvailable()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaHeightIfAvailable()I");
        int iSafedk_c_getExactMediaHeightIfAvailable_9cf44509133c4c47ea885b82337e91c8 = safedk_c_getExactMediaHeightIfAvailable_9cf44509133c4c47ea885b82337e91c8();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaHeightIfAvailable()I");
        return iSafedk_c_getExactMediaHeightIfAvailable_9cf44509133c4c47ea885b82337e91c8;
    }

    public int getExactMediaWidthIfAvailable() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaWidthIfAvailable()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaWidthIfAvailable()I");
        int iSafedk_c_getExactMediaWidthIfAvailable_f4ad17f1a6f9dc6d92e926a4b81f815f = safedk_c_getExactMediaWidthIfAvailable_f4ad17f1a6f9dc6d92e926a4b81f815f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->getExactMediaWidthIfAvailable()I");
        return iSafedk_c_getExactMediaWidthIfAvailable_f4ad17f1a6f9dc6d92e926a4b81f815f;
    }

    protected com.facebook.ads.internal.view.component.j getTitleDescContainer() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/c;->getTitleDescContainer()Lcom/facebook/ads/internal/view/component/j;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.j) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/j;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/c;->getTitleDescContainer()Lcom/facebook/ads/internal/view/component/j;");
        com.facebook.ads.internal.view.component.j jVarSafedk_c_getTitleDescContainer_4465ab5bb9f526ef29ff2b81e5081a9f = safedk_c_getTitleDescContainer_4465ab5bb9f526ef29ff2b81e5081a9f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/c;->getTitleDescContainer()Lcom/facebook/ads/internal/view/component/j;");
        return jVarSafedk_c_getTitleDescContainer_4465ab5bb9f526ef29ff2b81e5081a9f;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_c_a_da39342ae736f28610e2e722f51af612(com.facebook.ads.internal.adapters.b.l p0, String p1, double p2) {
        this.c.a(p0.a().b(), p0.a().c(), null, false, !a() && p2 > 0.0d && p2 < 1.0d);
        this.d.a(p0.b(), p1, new HashMap());
    }

    protected boolean safedk_c_b_f09c7e6afbbb0846e32f0eaabb942c92() {
        return true;
    }

    protected boolean safedk_c_c_568dda8bfc918c45aee09ce5fc047cd2() {
        return true;
    }

    protected boolean safedk_c_d_89c4a264802e2fe9cd5b247503d83e84() {
        return true;
    }

    protected boolean safedk_c_e_a3e4cc8b05765033b107ea761baef084() {
        return true;
    }

    public com.facebook.ads.internal.s.c safedk_c_getAdEventManager_990a0353112e312c6d4158466fdc49a2() {
        return this.e;
    }

    protected com.facebook.ads.internal.view.component.a safedk_c_getCtaButton_355e21b0b83ccbbd0021759ea9eea4a6() {
        return this.d;
    }

    public int safedk_c_getExactMediaHeightIfAvailable_9cf44509133c4c47ea885b82337e91c8() {
        return 0;
    }

    public int safedk_c_getExactMediaWidthIfAvailable_f4ad17f1a6f9dc6d92e926a4b81f815f() {
        return 0;
    }

    protected com.facebook.ads.internal.view.component.j safedk_c_getTitleDescContainer_4465ab5bb9f526ef29ff2b81e5081a9f() {
        return this.c;
    }
}
