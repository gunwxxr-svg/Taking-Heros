package com.facebook.ads.internal.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class n extends o {
    private boolean A;
    private boolean B;
    private final AudienceNetworkActivity.BackButtonInterceptor d;
    private final com.facebook.ads.internal.view.i.b.f e;
    private final com.facebook.ads.internal.view.i.b.l f;
    private final com.facebook.ads.internal.view.i.b.j g;
    private final com.facebook.ads.internal.view.i.b.d h;
    private final com.facebook.ads.internal.view.i.b.n i;
    private final com.facebook.ads.internal.view.i.a j;
    private final com.facebook.ads.internal.view.i.c.o k;
    private final com.facebook.ads.internal.view.i.c.f l;
    private final com.facebook.ads.internal.adapters.b.k m;
    private final com.facebook.ads.internal.adapters.b.l n;
    private final com.facebook.ads.internal.x.a o;
    private final com.facebook.ads.internal.x.a.AbstractC0070a p;
    private final com.facebook.ads.internal.w.b.w q;

    @Nullable
    private final com.facebook.ads.internal.h.b r;
    private final AtomicBoolean s;
    private final AtomicBoolean t;
    private final com.facebook.ads.internal.view.i.c u;

    @Nullable
    private AudienceNetworkActivity v;

    @Nullable
    private com.facebook.ads.internal.view.i.a.a w;

    @Nullable
    private com.facebook.ads.internal.view.component.a.l x;
    private boolean y;
    private boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.adapters.b.k kVar, @Nullable com.facebook.ads.internal.h.b bVar, a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, kVar, bVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(Context p1, com.facebook.ads.internal.s.c p2, com.facebook.ads.internal.adapters.b.k p3, com.facebook.ads.internal.h.b p4, a.InterfaceC0055a p5, StartTimeStats p6) {
        super(p1, p2, p5);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/n;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1, p2, p5);
        this.d = new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.view.n.1
            @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
            public boolean interceptBackButton() {
                return (n.a(n.this) != null ? n.a(n.this).c() : false) || !n.this.b.a();
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.f() { // from class: com.facebook.ads.internal.view.n.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.e eVar) {
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("videoInterstitalEvent", eVar);
                }
                if (!n.b(n.this)) {
                    n.c(n.this).g();
                    n.c(n.this).l();
                    n.a(n.this, true);
                }
                if (n.d(n.this) != null) {
                    n.d(n.this).finish();
                }
            }
        };
        this.f = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.n.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("videoInterstitalEvent", kVar);
                }
            }
        };
        this.g = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.n.4
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("videoInterstitalEvent", iVar);
                }
            }
        };
        this.h = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.n.5
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                n.e(n.this).set(true);
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("videoInterstitalEvent", cVar);
                }
            }
        };
        this.i = new com.facebook.ads.internal.view.i.b.n() { // from class: com.facebook.ads.internal.view.n.6
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.m mVar) {
                n.b(n.this, true);
                if (!n.b(n.this)) {
                    n.f(n.this).set(n.c(n.this).k());
                    n.g(n.this);
                }
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("videoInterstitalEvent", mVar);
                }
                n.h(n.this).a();
            }
        };
        this.q = new com.facebook.ads.internal.w.b.w();
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.j = new com.facebook.ads.internal.view.i.a(getContext());
        this.j.setVideoProgressReportIntervalMs(p3.h());
        com.facebook.ads.internal.w.b.x.a((View) this.j);
        com.facebook.ads.internal.w.b.x.a((View) this.j, 0);
        this.m = p3;
        this.n = this.m.d().get(0);
        this.r = p4;
        this.k = new com.facebook.ads.internal.view.i.c.o(getContext());
        this.l = new com.facebook.ads.internal.view.i.c.f(p1);
        this.j.getEventBus().a(this.f, this.g, this.h, this.e, this.i);
        setupPlugins(this.n);
        this.p = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.n.7
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                if (n.i(n.this).b()) {
                    return;
                }
                n.i(n.this).a();
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(n.j(n.this).c())) {
                    return;
                }
                n.h(n.this).a(map);
                map.put("touch", com.facebook.ads.internal.w.b.k.a(n.i(n.this).e()));
                n.this.a(map);
                n.this.a.a(n.j(n.this).c(), map);
                if (n.this.getAudienceNetworkListener() != null) {
                    n.this.getAudienceNetworkListener().a("com.facebook.ads.interstitial.impression.logged");
                }
            }
        };
        this.o = new com.facebook.ads.internal.x.a(this, 1, this.p);
        this.o.a(p3.f());
        this.o.b(p3.g());
        this.u = new com.facebook.ads.internal.view.i.b(getContext(), this.a, this.j, this.m.c());
        com.facebook.ads.internal.view.i.a aVar = this.j;
        String strA = this.n.c().a();
        String strC = "";
        if (this.r != null && strA != null) {
            strC = this.r.c(strA);
        }
        aVar.setVideoURI(TextUtils.isEmpty(strC) ? strA : strC);
    }

    static /* synthetic */ com.facebook.ads.internal.view.component.a.l a(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/component/a/l;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.a.l) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a/l;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/component/a/l;");
        com.facebook.ads.internal.view.component.a.l lVarSafedk_n_a_97a6b486a008946db964fe7712d3bf18 = safedk_n_a_97a6b486a008946db964fe7712d3bf18(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/component/a/l;");
        return lVarSafedk_n_a_97a6b486a008946db964fe7712d3bf18;
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a()V");
            safedk_n_a_251e44d05c0b4ef199c994d3159152dd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a()V");
        }
    }

    static /* synthetic */ boolean a(n nVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;Z)Z");
        boolean zSafedk_n_a_d9e5922ad08a53f51e3b0ef61ac59dea = safedk_n_a_d9e5922ad08a53f51e3b0ef61ac59dea(nVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a(Lcom/facebook/ads/internal/view/n;Z)Z");
        return zSafedk_n_a_d9e5922ad08a53f51e3b0ef61ac59dea;
    }

    static /* synthetic */ boolean b(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;)Z");
        boolean zSafedk_n_b_5d556ea03133c2f483fd20c0d9bf25d0 = safedk_n_b_5d556ea03133c2f483fd20c0d9bf25d0(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;)Z");
        return zSafedk_n_b_5d556ea03133c2f483fd20c0d9bf25d0;
    }

    static /* synthetic */ boolean b(n nVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;Z)Z");
        boolean zSafedk_n_b_ac28e187590913b9ecfa0da9e9de01e8 = safedk_n_b_ac28e187590913b9ecfa0da9e9de01e8(nVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->b(Lcom/facebook/ads/internal/view/n;Z)Z");
        return zSafedk_n_b_ac28e187590913b9ecfa0da9e9de01e8;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a c(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->c(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->c(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_n_c_07fb1b6b9e30e60a4ede362a3c3f38c6 = safedk_n_c_07fb1b6b9e30e60a4ede362a3c3f38c6(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->c(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_n_c_07fb1b6b9e30e60a4ede362a3c3f38c6;
    }

    static /* synthetic */ AudienceNetworkActivity d(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->d(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/AudienceNetworkActivity;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AudienceNetworkActivity) DexBridge.generateEmptyObject("Lcom/facebook/ads/AudienceNetworkActivity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->d(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/AudienceNetworkActivity;");
        AudienceNetworkActivity audienceNetworkActivitySafedk_n_d_2dbbd790e94d6c66ee85b351924322db = safedk_n_d_2dbbd790e94d6c66ee85b351924322db(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->d(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/AudienceNetworkActivity;");
        return audienceNetworkActivitySafedk_n_d_2dbbd790e94d6c66ee85b351924322db;
    }

    static /* synthetic */ AtomicBoolean e(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->e(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->e(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_n_e_570c9c121d3e49a0c0fc69a1bd62ad59 = safedk_n_e_570c9c121d3e49a0c0fc69a1bd62ad59(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->e(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_n_e_570c9c121d3e49a0c0fc69a1bd62ad59;
    }

    static /* synthetic */ AtomicBoolean f(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->f(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->f(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_n_f_d12f2964546bd7084f272202515f3fd4 = safedk_n_f_d12f2964546bd7084f272202515f3fd4(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->f(Lcom/facebook/ads/internal/view/n;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_n_f_d12f2964546bd7084f272202515f3fd4;
    }

    static /* synthetic */ void g(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->g(Lcom/facebook/ads/internal/view/n;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->g(Lcom/facebook/ads/internal/view/n;)V");
            safedk_n_g_b2ac8e6d6cb6feca6524ea70fdb86ee1(nVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->g(Lcom/facebook/ads/internal/view/n;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.x.a h(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->h(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->h(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_n_h_fe560d2ae474143e600bb8a503ade512 = safedk_n_h_fe560d2ae474143e600bb8a503ade512(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->h(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_n_h_fe560d2ae474143e600bb8a503ade512;
    }

    static /* synthetic */ com.facebook.ads.internal.w.b.w i(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->i(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->i(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/w/b/w;");
        com.facebook.ads.internal.w.b.w wVarSafedk_n_i_e2dbf325ab1ff6189a1e93de926e244b = safedk_n_i_e2dbf325ab1ff6189a1e93de926e244b(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->i(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_n_i_e2dbf325ab1ff6189a1e93de926e244b;
    }

    static /* synthetic */ com.facebook.ads.internal.adapters.b.k j(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->j(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/adapters/b/k;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->j(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/adapters/b/k;");
        com.facebook.ads.internal.adapters.b.k kVarSafedk_n_j_4e7914c87a86cc35f0cb9eb14031b4fe = safedk_n_j_4e7914c87a86cc35f0cb9eb14031b4fe(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->j(Lcom/facebook/ads/internal/view/n;)Lcom/facebook/ads/internal/adapters/b/k;");
        return kVarSafedk_n_j_4e7914c87a86cc35f0cb9eb14031b4fe;
    }

    static /* synthetic */ boolean k(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->k(Lcom/facebook/ads/internal/view/n;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->k(Lcom/facebook/ads/internal/view/n;)Z");
        boolean zSafedk_n_k_1c4225db4be8617cedfc598220e2de65 = safedk_n_k_1c4225db4be8617cedfc598220e2de65(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->k(Lcom/facebook/ads/internal/view/n;)Z");
        return zSafedk_n_k_1c4225db4be8617cedfc598220e2de65;
    }

    private void safedk_n_a_251e44d05c0b4ef199c994d3159152dd() {
        this.l.setVisibility(this.t.get() ? 0 : 8);
    }

    static com.facebook.ads.internal.view.component.a.l safedk_n_a_97a6b486a008946db964fe7712d3bf18(n p0) {
        return p0.x;
    }

    static boolean safedk_n_a_d9e5922ad08a53f51e3b0ef61ac59dea(n p0, boolean p1) {
        p0.y = p1;
        return p1;
    }

    static boolean safedk_n_b_5d556ea03133c2f483fd20c0d9bf25d0(n p0) {
        return p0.y;
    }

    static boolean safedk_n_b_ac28e187590913b9ecfa0da9e9de01e8(n p0, boolean p1) {
        p0.B = p1;
        return p1;
    }

    static com.facebook.ads.internal.view.i.a safedk_n_c_07fb1b6b9e30e60a4ede362a3c3f38c6(n p0) {
        return p0.j;
    }

    static AudienceNetworkActivity safedk_n_d_2dbbd790e94d6c66ee85b351924322db(n p0) {
        return p0.v;
    }

    static AtomicBoolean safedk_n_e_570c9c121d3e49a0c0fc69a1bd62ad59(n p0) {
        return p0.s;
    }

    static AtomicBoolean safedk_n_f_d12f2964546bd7084f272202515f3fd4(n p0) {
        return p0.t;
    }

    static void safedk_n_g_b2ac8e6d6cb6feca6524ea70fdb86ee1(n p0) {
        p0.a();
    }

    static com.facebook.ads.internal.x.a safedk_n_h_fe560d2ae474143e600bb8a503ade512(n p0) {
        return p0.o;
    }

    static com.facebook.ads.internal.w.b.w safedk_n_i_e2dbf325ab1ff6189a1e93de926e244b(n p0) {
        return p0.q;
    }

    static com.facebook.ads.internal.adapters.b.k safedk_n_j_4e7914c87a86cc35f0cb9eb14031b4fe(n p0) {
        return p0.m;
    }

    static boolean safedk_n_k_1c4225db4be8617cedfc598220e2de65(n p0) {
        return p0.B;
    }

    private void safedk_n_setUpContent_0c2c9700914de662ee05b2fd17d4e2b6(int p0) {
        com.facebook.ads.internal.view.component.a.e eVarA = new com.facebook.ads.internal.view.component.a.e.a(getContext(), this.a, getAudienceNetworkListener(), this.m, this.j, this.o, this.q).a(i.a).b(p0).a(this.k).a(this.l).a();
        com.facebook.ads.internal.view.component.a.c cVarA = com.facebook.ads.internal.view.component.a.d.a(eVarA);
        a();
        this.x = com.facebook.ads.internal.view.component.a.g.a(eVarA, com.facebook.ads.internal.w.b.x.a.heightPixels - cVarA.getExactMediaHeightIfAvailable(), com.facebook.ads.internal.w.b.x.a.widthPixels - cVarA.getExactMediaWidthIfAvailable(), this.A);
        a(cVarA, this.x, this.x != null ? new u.a() { // from class: com.facebook.ads.internal.view.n.9
            @Override // com.facebook.ads.internal.view.u.a
            public void a() {
                if (n.c(n.this).m() && !n.c(n.this).n()) {
                    n.c(n.this).a(com.facebook.ads.internal.view.i.a.a.c);
                }
                n.a(n.this).b();
            }

            @Override // com.facebook.ads.internal.view.u.a
            public void b() {
                n.a(n.this).a();
                n.c(n.this).a(false);
            }
        } : null, cVarA.getExactMediaHeightIfAvailable(), com.facebook.ads.internal.w.b.x.a.widthPixels - cVarA.getExactMediaWidthIfAvailable(), cVarA.a(), p0);
    }

    private void safedk_n_setupPlugins_555ec3bcabef7745ef9463140219a811(com.facebook.ads.internal.adapters.b.l p0) {
        this.j.d();
        this.j.a(this.k);
        this.j.a(this.l);
        if (!TextUtils.isEmpty(p0.c().g())) {
            com.facebook.ads.internal.view.i.c.g gVar = new com.facebook.ads.internal.view.i.c.g(getContext());
            this.j.a(gVar);
            gVar.setImage(p0.c().g());
        }
        com.facebook.ads.internal.view.i.c.l lVar = new com.facebook.ads.internal.view.i.c.l(getContext(), true);
        this.j.a(lVar);
        this.j.a(new com.facebook.ads.internal.view.i.c.d(lVar, p0.c().e() ? com.facebook.ads.internal.view.i.c.d.a.c : com.facebook.ads.internal.view.i.c.d.a.a, true));
        this.j.a(new com.facebook.ads.internal.view.i.c.k(getContext()));
        this.j.a(this.b);
    }

    private void setUpContent(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->setUpContent(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->setUpContent(I)V");
            safedk_n_setUpContent_0c2c9700914de662ee05b2fd17d4e2b6(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->setUpContent(I)V");
        }
    }

    private void setupPlugins(com.facebook.ads.internal.adapters.b.l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->setupPlugins(Lcom/facebook/ads/internal/adapters/b/l;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->setupPlugins(Lcom/facebook/ads/internal/adapters/b/l;)V");
            safedk_n_setupPlugins_555ec3bcabef7745ef9463140219a811(lVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->setupPlugins(Lcom/facebook/ads/internal/adapters/b/l;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_n_a_acecff9dff12f5015c56d944cd66bc25(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a(Landroid/os/Bundle;)V");
            safedk_n_a_9c040c0879943d51acee633b0d4cbfef(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->a_(Z)V");
            safedk_n_a__4ade86cad293ef4b9621f3332a57a227(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->b(Z)V");
            safedk_n_b_3222dd7d692b4f929ff7f60171e24f34(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->b(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.o, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_n_onConfigurationChanged_d7486757f93f2e79c8d7d6078495118f(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.facebook.ads.internal.view.o, com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->onDestroy()V");
        safedk_n_onDestroy_d6eddce05161c8ef9d1e709c7661cbc2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->onDestroy()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/n;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/n;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_n_onInterceptTouchEvent_7280eef77ce0b4dfe81d5ca14210dca8 = safedk_n_onInterceptTouchEvent_7280eef77ce0b4dfe81d5ca14210dca8(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/n;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_n_onInterceptTouchEvent_7280eef77ce0b4dfe81d5ca14210dca8;
    }

    @Override // com.facebook.ads.internal.view.o, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_n_a_9c040c0879943d51acee633b0d4cbfef(Bundle p0) {
    }

    public void safedk_n_a__4ade86cad293ef4b9621f3332a57a227(boolean p0) {
        if (this.x != null) {
            this.x.e();
        }
        if (this.y || this.j.m()) {
            return;
        }
        this.w = this.j.getVideoStartReason();
        this.z = p0;
        this.j.a(false);
    }

    public void safedk_n_a_acecff9dff12f5015c56d944cd66bc25(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        super.a(p2, this.m);
        this.v = p2;
        setUpContent(p2.getResources().getConfiguration().orientation);
        this.v.addBackButtonInterceptor(this.d);
        com.facebook.ads.internal.adapters.b.l lVar = this.m.d().get(0);
        this.j.setVolume(lVar.c().f() ? 0.0f : 1.0f);
        if (lVar.c().e()) {
            this.j.a(com.facebook.ads.internal.view.i.a.a.c);
        }
        if (lVar.c().c() > 0) {
            postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.n.8
                @Override // java.lang.Runnable
                public void run() {
                    if (n.k(n.this)) {
                        return;
                    }
                    n.this.b.a(true);
                }
            }, com.facebook.ads.internal.r.a.ad(getContext()));
        }
    }

    public void safedk_n_b_3222dd7d692b4f929ff7f60171e24f34(boolean p0) {
        if (this.x != null) {
            this.x.f();
        }
        if (this.y || this.j.n()) {
            return;
        }
        if ((this.j.getState() == com.facebook.ads.internal.view.i.d.d.c && this.j.getVideoStartReason() == com.facebook.ads.internal.view.i.a.a.a) || this.j.getState() == com.facebook.ads.internal.view.i.d.d.g || this.w == null) {
            return;
        }
        if (!this.z || p0) {
            this.j.a(this.w);
        }
    }

    public void safedk_n_onConfigurationChanged_d7486757f93f2e79c8d7d6078495118f(Configuration p0) {
        removeAllViews();
        com.facebook.ads.internal.w.b.x.b(this.j);
        com.facebook.ads.internal.w.b.x.b(this.k);
        com.facebook.ads.internal.w.b.x.b(this.l);
        if (this.x != null) {
            com.facebook.ads.internal.w.b.x.b(this.x);
            this.A = this.x.d();
        }
        setUpContent(p0.orientation);
        super.onConfigurationChanged(p0);
    }

    public void safedk_n_onDestroy_d6eddce05161c8ef9d1e709c7661cbc2() {
        if (!this.y) {
            if (!this.s.get()) {
                this.j.f();
            }
            if (this.m != null && !TextUtils.isEmpty(this.m.c())) {
                HashMap map = new HashMap();
                this.o.a(map);
                map.put("touch", com.facebook.ads.internal.w.b.k.a(this.q.e()));
                this.a.l(this.m.c(), map);
            }
            this.j.g();
            this.j.l();
            this.y = true;
        }
        if (this.x != null) {
            this.x.g();
        }
        this.o.c();
        this.v = null;
        super.onDestroy();
    }

    public boolean safedk_n_onInterceptTouchEvent_7280eef77ce0b4dfe81d5ca14210dca8(MotionEvent p0) {
        this.q.a(p0, this, this);
        return super.onInterceptTouchEvent(p0);
    }
}
