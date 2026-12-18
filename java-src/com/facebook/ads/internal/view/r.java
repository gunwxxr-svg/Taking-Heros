package com.facebook.ads.internal.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class r extends RelativeLayout implements com.facebook.ads.internal.view.a, com.facebook.ads.internal.view.f.b.c {
    private final com.facebook.ads.internal.s.c a;
    private final com.facebook.ads.internal.adapters.b.q b;
    private final com.facebook.ads.internal.adapters.b.n c;
    private final com.facebook.ads.internal.adapters.b.b d;
    private int e;

    @Nullable
    private Context f;

    @Nullable
    private AudienceNetworkActivity g;

    @Nullable
    private com.facebook.ads.internal.view.a.InterfaceC0055a h;
    private Executor i;
    private final AudienceNetworkActivity.BackButtonInterceptor j;
    private boolean k;
    private com.facebook.ads.internal.view.f.b l;
    private boolean m;
    private com.facebook.ads.internal.adapters.r n;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.r$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r$3;-><clinit>()V");
                safedk_r$3_clinit_ef979c89c382180736fbe787d09a02f2();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r$3;-><clinit>()V");
            }
        }

        static void safedk_r$3_clinit_ef979c89c382180736fbe787d09a02f2() {
            a = new int[com.facebook.ads.internal.view.c.f.values().length];
            try {
                a[com.facebook.ads.internal.view.c.f.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.facebook.ads.internal.view.c.f.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.facebook.ads.internal.view.c.f.a.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class a implements com.facebook.ads.internal.w.e.e.a {
        final WeakReference<com.facebook.ads.internal.view.a.InterfaceC0055a> a;

        private a(WeakReference<com.facebook.ads.internal.view.a.InterfaceC0055a> weakReference) {
            this.a = weakReference;
        }

        @Override // com.facebook.ads.internal.w.e.e.a
        public void a() {
            if (this.a.get() != null) {
                this.a.get().a(com.facebook.ads.internal.view.i.b.aa.i.a());
            }
        }

        @Override // com.facebook.ads.internal.w.e.e.a
        public void a(com.facebook.ads.internal.w.e.f fVar) {
            if (this.a.get() == null) {
                return;
            }
            if (fVar == null || !fVar.a()) {
                this.a.get().a(com.facebook.ads.internal.view.i.b.aa.i.a());
            } else {
                this.a.get().a(com.facebook.ads.internal.view.i.b.aa.h.a());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, com.facebook.ads.internal.adapters.b.q qVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, interfaceC0055a, qVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private r(Context p1, com.facebook.ads.internal.s.c p2, com.facebook.ads.internal.view.a.InterfaceC0055a p3, com.facebook.ads.internal.adapters.b.q p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/r;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V")) {
            return;
        }
        super(p1);
        this.i = com.facebook.ads.internal.w.b.p.a;
        this.j = new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.view.r.1
            @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
            public boolean interceptBackButton() {
                return !r.a(r.this);
            }
        };
        this.f = p1;
        this.h = p3;
        this.a = p2;
        this.b = p4;
        this.c = p4.j().j();
        this.d = p4.i();
    }

    @NonNull
    private com.facebook.ads.internal.view.component.a a(com.facebook.ads.internal.view.c.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/view/component/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/view/component/a;");
        com.facebook.ads.internal.view.component.a aVarSafedk_r_a_870536b7c66df529779786f08d2d93b1 = safedk_r_a_870536b7c66df529779786f08d2d93b1(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/view/component/a;");
        return aVarSafedk_r_a_870536b7c66df529779786f08d2d93b1;
    }

    static /* synthetic */ boolean a(r rVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/r;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/r;)Z");
        boolean zSafedk_r_a_a5e1a16c7e695053beb15e4b0669524f = safedk_r_a_a5e1a16c7e695053beb15e4b0669524f(rVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/view/r;)Z");
        return zSafedk_r_a_a5e1a16c7e695053beb15e4b0669524f;
    }

    static /* synthetic */ void b(r rVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->b(Lcom/facebook/ads/internal/view/r;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->b(Lcom/facebook/ads/internal/view/r;)V");
            safedk_r_b_a5820b4d944b5131e95649ce8af2afe9(rVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->b(Lcom/facebook/ads/internal/view/r;)V");
        }
    }

    @NonNull
    private com.facebook.ads.internal.view.component.a safedk_r_a_870536b7c66df529779786f08d2d93b1(com.facebook.ads.internal.view.c.a p0) {
        return new com.facebook.ads.internal.view.component.a(this.f, true, false, com.facebook.ads.internal.view.i.b.aa.e.a(), this.d.a(), this.a, this.h, p0.getViewabilityChecker(), p0.getTouchDataRecorder());
    }

    static boolean safedk_r_a_a5e1a16c7e695053beb15e4b0669524f(r p0) {
        return p0.m;
    }

    static void safedk_r_b_a5820b4d944b5131e95649ce8af2afe9(r p0) {
        if (p0.h != null) {
            p0.h.a(com.facebook.ads.internal.view.i.b.aa.f.a());
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a()V");
            safedk_r_a_ac1becc66132fd59c8ac300b72e7bb55();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_r_a_ff05c79d07b3fcdb536556cdf89f3be7(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Landroid/os/Bundle;)V");
            safedk_r_a_ec6f05641cd6aa5a934ccb552220916f(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void a(com.facebook.ads.internal.x.a aVar, com.facebook.ads.internal.w.b.w wVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
            safedk_r_a_c0c22390b5b7a5553deafbd26f678e66(aVar, wVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a(Z)V");
            safedk_r_a_05111c5b5f724d072b9d235124070498(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->a_(Z)V");
            safedk_r_a__2c90ade776be3c5cfb0a530da6d07ba4(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->b()V");
            safedk_r_b_39471c11f521a01eccb5ff5fb1e93020();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->b(Z)V");
            safedk_r_b_9075197b35a4bd1dff81135e40f67cd0(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->b(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->c()V");
            safedk_r_c_89c1b4713271a7993c1fe543c8a31f5c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.f.b.c
    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->d()V");
            safedk_r_d_36b2436ce4a8e7b14733e315c2635842();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->d()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->onDestroy()V");
            safedk_r_onDestroy_0989b43936aa62601a59f065a8f1f76c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->onDestroy()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->onWindowFocusChanged(Z)V");
        safedk_r_onWindowFocusChanged_2d7978b2e1c3b4caec6c6e2a225169e1(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->onWindowFocusChanged(Z)V");
    }

    public void safedk_r_a_05111c5b5f724d072b9d235124070498(boolean p0) {
        this.k = true;
        com.facebook.ads.internal.view.c.a adWebView = this.l.getAdWebView();
        if (adWebView == null) {
            return;
        }
        com.facebook.ads.internal.view.component.a aVarA = a(adWebView);
        aVarA.a(this.b.h(), this.b.a(), new HashMap(), p0);
        aVarA.performClick();
    }

    public void safedk_r_a__2c90ade776be3c5cfb0a530da6d07ba4(boolean p0) {
        this.l.e();
    }

    public void safedk_r_a_ac1becc66132fd59c8ac300b72e7bb55() {
    }

    public void safedk_r_a_c0c22390b5b7a5553deafbd26f678e66(com.facebook.ads.internal.x.a p0, com.facebook.ads.internal.w.b.w p1) {
        com.facebook.ads.internal.adapters.r rVar;
        if (this.n != null) {
            rVar = this.n;
        } else {
            this.n = new com.facebook.ads.internal.adapters.r(getContext(), this.a, p0, p1, new com.facebook.ads.internal.adapters.c() { // from class: com.facebook.ads.internal.view.r.2
                @Override // com.facebook.ads.internal.adapters.c
                public void a() {
                    r.b(r.this);
                }
            });
            this.n.a(this.b);
            rVar = this.n;
        }
        rVar.a();
    }

    public void safedk_r_a_ec6f05641cd6aa5a934ccb552220916f(Bundle p0) {
    }

    public void safedk_r_a_ff05c79d07b3fcdb536556cdf89f3be7(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        if (this.h == null || this.f == null) {
            return;
        }
        this.g = p2;
        this.g.addBackButtonInterceptor(this.j);
        this.e = p2.getRequestedOrientation();
        switch (AnonymousClass3.a[this.c.f().ordinal()]) {
            case 1:
                p2.setRequestedOrientation(1);
                break;
            case 2:
                p2.setRequestedOrientation(0);
                break;
            case 3:
                p2.setRequestedOrientation(-1);
                break;
        }
        com.facebook.ads.internal.view.f.b bVar = new com.facebook.ads.internal.view.f.b(this.f, com.facebook.ads.internal.adapters.b.o.a(this.b), this.a, this.h, this, true, false);
        this.l = bVar;
        if (bVar != null) {
            addView(bVar);
        }
        this.h.a(this);
        bVar.c();
    }

    public void safedk_r_b_39471c11f521a01eccb5ff5fb1e93020() {
        this.m = true;
        String strA = this.b.k().a();
        if (this.f != null || !TextUtils.isEmpty(strA)) {
            com.facebook.ads.internal.w.e.e eVar = new com.facebook.ads.internal.w.e.e(this.f, new HashMap());
            eVar.a(new a(new WeakReference(this.h)));
            FacebookAudienceNetworkThreadBridge.asyncTaskExecuteOnExecutor(eVar, this.i, strA);
        }
        if (this.h != null) {
            this.h.a(com.facebook.ads.internal.view.i.b.aa.a.a(), new com.facebook.ads.internal.view.i.b.c(0, 0));
        }
        com.facebook.ads.internal.view.c.a adWebView = this.l.getAdWebView();
        if (!this.k || adWebView == null) {
            return;
        }
        a(adWebView).b(this.b.h(), this.b.a(), new HashMap());
    }

    public void safedk_r_b_9075197b35a4bd1dff81135e40f67cd0(boolean p0) {
        this.l.d();
    }

    public void safedk_r_c_89c1b4713271a7993c1fe543c8a31f5c() {
        if (this.h != null) {
            this.h.a(com.facebook.ads.internal.view.i.b.aa.c.a());
        }
    }

    public void safedk_r_d_36b2436ce4a8e7b14733e315c2635842() {
        if (this.h != null) {
            this.h.a(com.facebook.ads.internal.view.i.b.aa.d.a());
        }
    }

    public void safedk_r_onDestroy_0989b43936aa62601a59f065a8f1f76c() {
        if (this.g != null) {
            this.g.removeBackButtonInterceptor(this.j);
            this.g.setRequestedOrientation(this.e);
        }
        com.facebook.ads.internal.view.c.a adWebView = this.l.getAdWebView();
        if (adWebView != null && !TextUtils.isEmpty(this.b.a())) {
            HashMap map = new HashMap();
            adWebView.getViewabilityChecker().a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(adWebView.getTouchDataRecorder().e()));
            this.a.l(this.b.a(), map);
        }
        this.l.f();
        this.h = null;
        this.g = null;
        this.f = null;
    }

    public void safedk_r_onWindowFocusChanged_2d7978b2e1c3b4caec6c6e2a225169e1(boolean p0) {
        super.onWindowFocusChanged(p0);
        if (this.l.getAdWebView() == null) {
            return;
        }
        if (p0) {
            b(false);
        } else {
            a_(false);
        }
    }

    public void safedk_r_setListener_9ccfb033cf0aa90177c774691b02c589(com.facebook.ads.internal.view.a.InterfaceC0055a p0) {
        this.h = p0;
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/r;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/r;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
            safedk_r_setListener_9ccfb033cf0aa90177c774691b02c589(interfaceC0055a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/r;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        }
    }
}
