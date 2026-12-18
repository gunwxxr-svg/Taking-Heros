package com.facebook.ads.internal.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class m extends o {
    private final com.facebook.ads.internal.adapters.b.k d;
    private final AudienceNetworkActivity.BackButtonInterceptor e;
    private com.facebook.ads.internal.view.f.b f;
    private boolean g;

    /* JADX INFO: loaded from: classes2.dex */
    private static class a implements com.facebook.ads.internal.view.f.b.c {
        private final WeakReference<Activity> a;
        private final WeakReference<m> b;
        private final com.facebook.ads.internal.adapters.b.k c;
        private final com.facebook.ads.internal.s.c d;
        private final WeakReference<com.facebook.ads.internal.view.a.InterfaceC0055a> e;

        a(Activity activity, m mVar, com.facebook.ads.internal.adapters.b.k kVar, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
            this.a = new WeakReference<>(activity);
            this.b = new WeakReference<>(mVar);
            this.c = kVar;
            this.d = cVar;
            this.e = new WeakReference<>(interfaceC0055a);
        }

        private void e() {
            if (this.a.get() != null) {
                this.a.get().finish();
            }
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a() {
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a(com.facebook.ads.internal.x.a aVar, com.facebook.ads.internal.w.b.w wVar) {
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(this.c.c())) {
                return;
            }
            aVar.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(wVar.e()));
            this.d.a(this.c.c(), map);
            if (this.e.get() != null) {
                this.e.get().a("com.facebook.ads.interstitial.impression.logged");
            }
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a(boolean z) {
            if (this.b.get() == null || m.b(this.b.get()).getAdWebView() == null || this.e.get() == null) {
                return;
            }
            com.facebook.ads.internal.view.c.a adWebView = m.b(this.b.get()).getAdWebView();
            com.facebook.ads.internal.view.component.a aVar = new com.facebook.ads.internal.view.component.a(this.b.get().getContext(), true, false, "com.facebook.ads.interstitial.clicked", this.c.b().a(), this.d, this.e.get(), adWebView.getViewabilityChecker(), adWebView.getTouchDataRecorder());
            aVar.a(this.c.d().get(0).b(), this.c.c(), new HashMap(), z);
            aVar.performClick();
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void b() {
            if (this.b.get() != null) {
                m.a(this.b.get(), true);
            }
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void c() {
            e();
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void d() {
            if (this.e.get() != null) {
                this.e.get().a("com.facebook.ads.interstitial.error");
            }
            e();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.adapters.b.k kVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, kVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(Context p1, com.facebook.ads.internal.s.c p2, com.facebook.ads.internal.adapters.b.k p3, com.facebook.ads.internal.view.a.InterfaceC0055a p4, StartTimeStats p5) {
        super(p1, p2, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/m;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1, p2, p4);
        this.e = new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.view.m.1
            @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
            public boolean interceptBackButton() {
                return !m.a(m.this);
            }
        };
        this.d = p3;
    }

    static /* synthetic */ boolean a(m mVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;)Z");
        boolean zSafedk_m_a_155a11a043ba0c429288e690fe39cd28 = safedk_m_a_155a11a043ba0c429288e690fe39cd28(mVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;)Z");
        return zSafedk_m_a_155a11a043ba0c429288e690fe39cd28;
    }

    static /* synthetic */ boolean a(m mVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;Z)Z");
        boolean zSafedk_m_a_e3c8c00a2abeebbe9b26f9efa2d29011 = safedk_m_a_e3c8c00a2abeebbe9b26f9efa2d29011(mVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->a(Lcom/facebook/ads/internal/view/m;Z)Z");
        return zSafedk_m_a_e3c8c00a2abeebbe9b26f9efa2d29011;
    }

    static /* synthetic */ com.facebook.ads.internal.view.f.b b(m mVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->b(Lcom/facebook/ads/internal/view/m;)Lcom/facebook/ads/internal/view/f/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.f.b) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/f/b;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->b(Lcom/facebook/ads/internal/view/m;)Lcom/facebook/ads/internal/view/f/b;");
        com.facebook.ads.internal.view.f.b bVarSafedk_m_b_02d4b163133e4b9ac396f6d666d14736 = safedk_m_b_02d4b163133e4b9ac396f6d666d14736(mVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->b(Lcom/facebook/ads/internal/view/m;)Lcom/facebook/ads/internal/view/f/b;");
        return bVarSafedk_m_b_02d4b163133e4b9ac396f6d666d14736;
    }

    static boolean safedk_m_a_155a11a043ba0c429288e690fe39cd28(m p0) {
        return p0.g;
    }

    static boolean safedk_m_a_e3c8c00a2abeebbe9b26f9efa2d29011(m p0, boolean p1) {
        p0.g = p1;
        return p1;
    }

    static com.facebook.ads.internal.view.f.b safedk_m_b_02d4b163133e4b9ac396f6d666d14736(m p0) {
        return p0.f;
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_m_a_30c7b045c5aa0d69d5ca328dc16854c2(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->a(Landroid/os/Bundle;)V");
            safedk_m_a_f694c0b7ac46df94889398acd0da0bf5(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->a_(Z)V");
            safedk_m_a__ab32f043106b7de06d2cf577de997ad9(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->b(Z)V");
            safedk_m_b_dc2770d7c3fa07ce20938e3beb5ab515(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->b(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.o, com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/m;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/m;->onDestroy()V");
        safedk_m_onDestroy_492a8eb15dc44873656bba32e135d8e7();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/m;->onDestroy()V");
    }

    @Override // com.facebook.ads.internal.view.o, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_m_a_30c7b045c5aa0d69d5ca328dc16854c2(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        super.a(p2, this.d);
        p2.addBackButtonInterceptor(this.e);
        com.facebook.ads.internal.adapters.b.o oVarA = com.facebook.ads.internal.adapters.b.o.a(this.d);
        this.f = new com.facebook.ads.internal.view.f.b(p2, oVarA, getAdEventManager(), getAudienceNetworkListener(), new a(p2, this, this.d, getAdEventManager(), getAudienceNetworkListener()), oVarA.f().c() > 0, true);
        a((View) this.f, true, 1);
        this.b.setVisibility(8);
        this.f.c();
    }

    public void safedk_m_a__ab32f043106b7de06d2cf577de997ad9(boolean p0) {
        this.f.e();
    }

    public void safedk_m_a_f694c0b7ac46df94889398acd0da0bf5(Bundle p0) {
    }

    public void safedk_m_b_dc2770d7c3fa07ce20938e3beb5ab515(boolean p0) {
        this.f.d();
    }

    public void safedk_m_onDestroy_492a8eb15dc44873656bba32e135d8e7() {
        super.onDestroy();
        if (!TextUtils.isEmpty(this.d.c())) {
            com.facebook.ads.internal.view.c.a adWebView = this.f.getAdWebView();
            com.facebook.ads.internal.x.a viewabilityChecker = adWebView != null ? adWebView.getViewabilityChecker() : null;
            com.facebook.ads.internal.w.b.w touchDataRecorder = adWebView != null ? adWebView.getTouchDataRecorder() : null;
            HashMap map = new HashMap();
            if (viewabilityChecker != null) {
                viewabilityChecker.a(map);
                map.put("touch", com.facebook.ads.internal.w.b.k.a(touchDataRecorder.e()));
            }
            this.a.l(this.d.c(), map);
        }
        this.f.f();
    }
}
