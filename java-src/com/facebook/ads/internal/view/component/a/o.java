package com.facebook.ads.internal.view.component.a;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
class o extends FrameLayout {
    final n a;

    /* JADX WARN: Illegal instructions before constructor call */
    public o(e eVar, com.facebook.ads.internal.adapters.b.h hVar, int i, int i2, com.facebook.ads.internal.view.component.a.InterfaceC0060a interfaceC0060a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/o;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/view/component/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, i, i2, interfaceC0060a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/o;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/view/component/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o(e p1, com.facebook.ads.internal.adapters.b.h p2, int p3, int p4, com.facebook.ads.internal.view.component.a.InterfaceC0060a p5, StartTimeStats p6) {
        super(p1.a());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/o;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/view/component/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/o;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/view/component/a$a;)V")) {
            return;
        }
        super(p1.a());
        boolean z = p1.k() != 1;
        new com.facebook.ads.internal.view.c.d(this, 12).a(z ? x.a.heightPixels : p3, z ? p4 : x.a.widthPixels).a(p1.g().d().get(0).c().g());
        FrameLayout frameLayout = new FrameLayout(p1.a());
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (frameLayout != null) {
            addView(frameLayout, layoutParams);
        }
        frameLayout.setBackgroundColor(-433903825);
        FrameLayout frameLayout2 = new FrameLayout(p1.a());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(z ? p4 : -1, z ? -1 : p3);
        layoutParams2.gravity = 48;
        if (frameLayout2 != null) {
            addView(frameLayout2, layoutParams2);
        }
        this.a = new n(p1, p2, p5);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        n nVar = this.a;
        if (nVar != null) {
            frameLayout2.addView(nVar, layoutParams3);
        }
    }

    public void a(String str, String str2, String str3, boolean z, boolean z2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/o;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/o;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
            safedk_o_a_82a8f0d16c7eadc9b88e89b8d522bc19(str, str2, str3, z, z2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/o;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_o_a_82a8f0d16c7eadc9b88e89b8d522bc19(String p0, String p1, String p2, boolean p3, boolean p4) {
        this.a.a(p0, p1, p2, p3, p4);
    }
}
