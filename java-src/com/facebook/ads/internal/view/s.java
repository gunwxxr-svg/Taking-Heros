package com.facebook.ads.internal.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class s extends RelativeLayout implements a {
    static final /* synthetic */ boolean a = false;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final RelativeLayout.LayoutParams j = null;

    @Nullable
    private Context A;

    @Nullable
    private com.facebook.ads.internal.view.i.a B;

    @Nullable
    private a.InterfaceC0055a C;

    @Nullable
    private com.facebook.ads.internal.view.g.a D;

    @Nullable
    private com.facebook.ads.internal.view.i.c.d E;

    @Nullable
    private com.facebook.ads.internal.view.i.c.l F;

    @Nullable
    private View G;

    @Nullable
    private com.facebook.ads.internal.view.i.c.j H;

    @Nullable
    private i I;

    @Nullable
    private com.facebook.ads.internal.view.i.a.a J;

    @Nullable
    private Integer K;
    private com.facebook.ads.internal.view.g.c L;
    private boolean M;
    private boolean N;
    private WeakReference<AudienceNetworkActivity> O;
    private final AudienceNetworkActivity.BackButtonInterceptor k;
    private final com.facebook.ads.internal.view.i.b.d l;
    private final com.facebook.ads.internal.view.i.b.f m;
    private final com.facebook.ads.internal.view.i.b.n n;
    private final com.facebook.ads.internal.view.i.b.p o;
    private final com.facebook.ads.internal.adapters.b.q p;
    private final com.facebook.ads.internal.s.c q;
    private final com.facebook.ads.internal.x.a r;
    private final com.facebook.ads.internal.x.a.AbstractC0070a s;
    private final com.facebook.ads.internal.w.b.w t;
    private final com.facebook.ads.internal.view.i.c.o u;
    private final com.facebook.ads.internal.view.i.b v;
    private final RelativeLayout w;
    private final com.facebook.ads.internal.view.i.c.f x;
    private final com.facebook.ads.internal.adapters.b.h y;
    private final AtomicBoolean z;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.s$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s$2;-><clinit>()V");
                safedk_s$2_clinit_39a79f19ab13d0d32e2f184efd41b878();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s$2;-><clinit>()V");
            }
        }

        static void safedk_s$2_clinit_39a79f19ab13d0d32e2f184efd41b878() {
            a = new int[com.facebook.ads.internal.view.g.c.a.values().length];
            try {
                a[com.facebook.ads.internal.view.g.c.a.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.facebook.ads.internal.view.g.c.a.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.facebook.ads.internal.view.g.c.a.d.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[com.facebook.ads.internal.view.g.c.a.c.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;-><clinit>()V");
            safedk_s_clinit_9cbe1c674314a1f4ff87b9961afaab98();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.i.a aVar, a.InterfaceC0055a interfaceC0055a, com.facebook.ads.internal.adapters.b.q qVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, aVar, interfaceC0055a, qVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private s(Context p1, com.facebook.ads.internal.s.c p2, com.facebook.ads.internal.view.i.a p3, a.InterfaceC0055a p4, com.facebook.ads.internal.adapters.b.q p5, StartTimeStats p6) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/s;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/adapters/b/q;)V")) {
            return;
        }
        super(p1);
        this.k = new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.view.s.1
            @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
            public boolean interceptBackButton() {
                return !s.a(s.this);
            }
        };
        this.l = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.s.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (s.b(s.this) != null) {
                    s.c(s.this).d();
                    s.d(s.this);
                    s.b(s.this).a(com.facebook.ads.internal.view.i.b.aa.a.a(), cVar);
                }
            }
        };
        this.m = new com.facebook.ads.internal.view.i.b.f() { // from class: com.facebook.ads.internal.view.s.4
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.e eVar) {
                if (s.b(s.this) != null) {
                    s.b(s.this).a(com.facebook.ads.internal.view.i.b.aa.d.a());
                }
                s.this.a();
            }
        };
        this.n = new com.facebook.ads.internal.view.i.b.n() { // from class: com.facebook.ads.internal.view.s.5
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.m mVar) {
                if (s.e(s.this) != null) {
                    s.e(s.this).a(com.facebook.ads.internal.view.i.a.a.b);
                    s.f(s.this).a();
                    s.g(s.this).set(s.e(s.this).k());
                    s.h(s.this);
                }
            }
        };
        this.o = new com.facebook.ads.internal.view.i.b.p() { // from class: com.facebook.ads.internal.view.s.6
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (s.e(s.this) == null || s.i(s.this) == null || s.e(s.this).getDuration() - s.e(s.this).getCurrentPositionInMillis() > 3000 || !s.i(s.this).a()) {
                    return;
                }
                s.i(s.this).b();
            }
        };
        this.t = new com.facebook.ads.internal.w.b.w();
        this.z = new AtomicBoolean(false);
        this.M = false;
        this.N = false;
        this.A = p1;
        this.C = p4;
        this.B = p3;
        this.q = p2;
        this.p = p5;
        this.y = this.p.i().a();
        this.w = new RelativeLayout(p1);
        this.u = new com.facebook.ads.internal.view.i.c.o(this.A);
        this.x = new com.facebook.ads.internal.view.i.c.f(this.A);
        new com.facebook.ads.internal.view.c.d(this.w, i).a().a(com.facebook.ads.internal.r.a.m(this.A)).a(this.p.j().g());
        this.s = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.s.7
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                if (s.j(s.this).b()) {
                    return;
                }
                s.j(s.this).a();
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(s.k(s.this).a())) {
                    s.f(s.this).a(map);
                    map.put("touch", com.facebook.ads.internal.w.b.k.a(s.j(s.this).e()));
                    if (s.k(s.this).d() != null) {
                        map.put("extra_hints", s.k(s.this).d());
                    }
                    map.put("is_cyoa", String.valueOf(s.k(s.this).l()));
                    s.l(s.this).a(s.k(s.this).a(), map);
                }
                if (s.b(s.this) != null) {
                    s.b(s.this).a(com.facebook.ads.internal.view.i.b.aa.f.a());
                }
            }
        };
        this.r = new com.facebook.ads.internal.x.a(this, 1, this.s);
        this.r.a(250);
        this.v = new com.facebook.ads.internal.view.i.b(this.A, this.q, this.B, this.p.a());
        this.L = new com.facebook.ads.internal.view.g.c(this.A, this.q, this.p, this.C, this.r, this.t);
        if (!a && this.B == null) {
            throw new AssertionError();
        }
        this.B.setVideoProgressReportIntervalMs(p5.b());
        com.facebook.ads.internal.w.b.x.a((View) this.B, -16777216);
        this.B.getEventBus().a(this.l, this.m, this.n, this.o);
    }

    static /* synthetic */ boolean a(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;)Z");
        boolean zSafedk_s_a_2b58559fbc52f86c2ec9aeaec29114e5 = safedk_s_a_2b58559fbc52f86c2ec9aeaec29114e5(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;)Z");
        return zSafedk_s_a_2b58559fbc52f86c2ec9aeaec29114e5;
    }

    static /* synthetic */ boolean a(s sVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;Z)Z");
        boolean zSafedk_s_a_b0c8364d3ba157c86c3a893b567fcf3a = safedk_s_a_b0c8364d3ba157c86c3a893b567fcf3a(sVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a(Lcom/facebook/ads/internal/view/s;Z)Z");
        return zSafedk_s_a_b0c8364d3ba157c86c3a893b567fcf3a;
    }

    static /* synthetic */ a.InterfaceC0055a b(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->b(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->b(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/a$a;");
        a.InterfaceC0055a interfaceC0055aSafedk_s_b_e31e192e3e01f11ef804ceac1aa52959 = safedk_s_b_e31e192e3e01f11ef804ceac1aa52959(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->b(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_s_b_e31e192e3e01f11ef804ceac1aa52959;
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->b()V");
            safedk_s_b_947fad61391956885caf2c04144bb0d8();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->b()V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.g.c c(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->c(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/g/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->c(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/g/c;");
        com.facebook.ads.internal.view.g.c cVarSafedk_s_c_f0380660a7035c9e12d2b08f6577bea7 = safedk_s_c_f0380660a7035c9e12d2b08f6577bea7(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->c(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/g/c;");
        return cVarSafedk_s_c_f0380660a7035c9e12d2b08f6577bea7;
    }

    static /* synthetic */ void d(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->d(Lcom/facebook/ads/internal/view/s;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->d(Lcom/facebook/ads/internal/view/s;)V");
            safedk_s_d_ea34651fca38433cd62e00c57233ce33(sVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->d(Lcom/facebook/ads/internal/view/s;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a e(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->e(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->e(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_s_e_d8ec1e71790a9a7040fdecd9773a3f66 = safedk_s_e_d8ec1e71790a9a7040fdecd9773a3f66(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->e(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_s_e_d8ec1e71790a9a7040fdecd9773a3f66;
    }

    static /* synthetic */ com.facebook.ads.internal.x.a f(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->f(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->f(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_s_f_154dfe03d5850dd7da0056b46aff2ca3 = safedk_s_f_154dfe03d5850dd7da0056b46aff2ca3(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->f(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_s_f_154dfe03d5850dd7da0056b46aff2ca3;
    }

    static /* synthetic */ AtomicBoolean g(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->g(Lcom/facebook/ads/internal/view/s;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->g(Lcom/facebook/ads/internal/view/s;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_s_g_6926d84a15c0c8d847b79dbcc4174240 = safedk_s_g_6926d84a15c0c8d847b79dbcc4174240(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->g(Lcom/facebook/ads/internal/view/s;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_s_g_6926d84a15c0c8d847b79dbcc4174240;
    }

    static /* synthetic */ void h(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->h(Lcom/facebook/ads/internal/view/s;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->h(Lcom/facebook/ads/internal/view/s;)V");
            safedk_s_h_085efa02a8b701ff4ebb116cbc93c20c(sVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->h(Lcom/facebook/ads/internal/view/s;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.c.d i(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->i(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->i(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/d;");
        com.facebook.ads.internal.view.i.c.d dVarSafedk_s_i_fb357100053fc39c4f144ec83e430559 = safedk_s_i_fb357100053fc39c4f144ec83e430559(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->i(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/d;");
        return dVarSafedk_s_i_fb357100053fc39c4f144ec83e430559;
    }

    static /* synthetic */ com.facebook.ads.internal.w.b.w j(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->j(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->j(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/w/b/w;");
        com.facebook.ads.internal.w.b.w wVarSafedk_s_j_48f3d26fc6277cb80d815c5068a8cc7d = safedk_s_j_48f3d26fc6277cb80d815c5068a8cc7d(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->j(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_s_j_48f3d26fc6277cb80d815c5068a8cc7d;
    }

    static /* synthetic */ com.facebook.ads.internal.adapters.b.q k(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->k(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/adapters/b/q;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.adapters.b.q) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/adapters/b/q;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->k(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/adapters/b/q;");
        com.facebook.ads.internal.adapters.b.q qVarSafedk_s_k_f3b49ccbe8bd6e2aba84c3c28c5fe3b4 = safedk_s_k_f3b49ccbe8bd6e2aba84c3c28c5fe3b4(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->k(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/adapters/b/q;");
        return qVarSafedk_s_k_f3b49ccbe8bd6e2aba84c3c28c5fe3b4;
    }

    static /* synthetic */ com.facebook.ads.internal.s.c l(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->l(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->l(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_s_l_f4b38cf489d31e6daf344c9bbeb4aaec = safedk_s_l_f4b38cf489d31e6daf344c9bbeb4aaec(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->l(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_s_l_f4b38cf489d31e6daf344c9bbeb4aaec;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.c.j m(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->m(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/j;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.c.j) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/c/j;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->m(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/j;");
        com.facebook.ads.internal.view.i.c.j jVarSafedk_s_m_e86edb02bbe2d1328afa56b3bce53e8b = safedk_s_m_e86edb02bbe2d1328afa56b3bce53e8b(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->m(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i/c/j;");
        return jVarSafedk_s_m_e86edb02bbe2d1328afa56b3bce53e8b;
    }

    static /* synthetic */ i n(s sVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->n(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (i) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->n(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i;");
        i iVarSafedk_s_n_51c42e8b6b5cd49a9f8dd6e2be8efb6f = safedk_s_n_51c42e8b6b5cd49a9f8dd6e2be8efb6f(sVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->n(Lcom/facebook/ads/internal/view/s;)Lcom/facebook/ads/internal/view/i;");
        return iVarSafedk_s_n_51c42e8b6b5cd49a9f8dd6e2be8efb6f;
    }

    static boolean safedk_s_a_2b58559fbc52f86c2ec9aeaec29114e5(s p0) {
        return p0.M;
    }

    static boolean safedk_s_a_b0c8364d3ba157c86c3a893b567fcf3a(s p0, boolean p1) {
        p0.M = p1;
        return p1;
    }

    private void safedk_s_b_947fad61391956885caf2c04144bb0d8() {
        this.x.setVisibility(this.z.get() ? 0 : 8);
    }

    static a.InterfaceC0055a safedk_s_b_e31e192e3e01f11ef804ceac1aa52959(s p0) {
        return p0.C;
    }

    static com.facebook.ads.internal.view.g.c safedk_s_c_f0380660a7035c9e12d2b08f6577bea7(s p0) {
        return p0.L;
    }

    static void safedk_s_clinit_9cbe1c674314a1f4ff87b9961afaab98() {
        a = !s.class.desiredAssertionStatus();
        b = (int) (12.0f * com.facebook.ads.internal.w.b.x.b);
        c = (int) (18.0f * com.facebook.ads.internal.w.b.x.b);
        d = (int) (16.0f * com.facebook.ads.internal.w.b.x.b);
        e = (int) (72.0f * com.facebook.ads.internal.w.b.x.b);
        f = (int) (com.facebook.ads.internal.w.b.x.b * 56.0f);
        g = (int) (com.facebook.ads.internal.w.b.x.b * 56.0f);
        h = (int) (28.0f * com.facebook.ads.internal.w.b.x.b);
        i = (int) (20.0f * com.facebook.ads.internal.w.b.x.b);
        j = new RelativeLayout.LayoutParams(-1, -1);
    }

    static void safedk_s_d_ea34651fca38433cd62e00c57233ce33(s p0) {
        p0.M = true;
        if (p0.A != null) {
            FrameLayout frameLayout = new FrameLayout(p0.A);
            frameLayout.setLayoutParams(j);
            com.facebook.ads.internal.w.b.x.a((View) frameLayout, -1509949440);
            RelativeLayout relativeLayout = p0.w;
            if (frameLayout != null) {
                relativeLayout.addView(frameLayout, 0);
            }
        }
        com.facebook.ads.internal.w.b.x.a((ViewGroup) p0.w);
        if (p0.B != null) {
            p0.B.d();
            p0.B.setVisibility(4);
        }
        if (p0.I != null) {
            if (p0.I.a()) {
                p0.I.b();
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.s.10
                    @Override // java.lang.Runnable
                    public void run() {
                        if (s.n(s.this) != null) {
                            s.n(s.this).setCloseButtonStyle(i.a.a);
                            s.n(s.this).a(true);
                        }
                    }
                }, 1000L);
            } else {
                p0.I.a(true);
                p0.I.setCloseButtonStyle(i.a.a);
            }
            p0.I.c();
        }
        com.facebook.ads.internal.w.b.x.a(p0.B, p0.H, p0.x, p0.u);
        Pair<com.facebook.ads.internal.view.g.c.a, View> pairC = p0.L.c();
        switch (AnonymousClass2.a[((com.facebook.ads.internal.view.g.c.a) pairC.first).ordinal()]) {
            case 1:
                com.facebook.ads.internal.w.b.x.a(p0.D);
                RelativeLayout relativeLayout2 = p0.w;
                View view = (View) pairC.second;
                RelativeLayout.LayoutParams layoutParams = j;
                if (view != null) {
                    relativeLayout2.addView(view, layoutParams);
                }
                break;
            case 2:
                if (p0.D != null) {
                    p0.D.setVisibility(0);
                    p0.D.a();
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(0, g, 0, 0);
                layoutParams2.addRule(2, p0.D.getId());
                RelativeLayout relativeLayout3 = p0.w;
                View view2 = (View) pairC.second;
                if (view2 != null) {
                    relativeLayout3.addView(view2, layoutParams2);
                }
                p0.t.a();
                break;
            case 3:
                com.facebook.ads.internal.w.b.x.a(p0.D);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.addRule(15);
                layoutParams3.setMargins(d, d, d, d);
                RelativeLayout relativeLayout4 = p0.w;
                View view3 = (View) pairC.second;
                if (view3 != null) {
                    relativeLayout4.addView(view3, layoutParams3);
                }
                p0.t.a();
                break;
            case 4:
                AudienceNetworkActivity audienceNetworkActivity = p0.O.get();
                if (audienceNetworkActivity != null) {
                    p0.K = Integer.valueOf(audienceNetworkActivity.getRequestedOrientation());
                    audienceNetworkActivity.setRequestedOrientation(1);
                }
                p0.w.removeAllViews();
                com.facebook.ads.internal.w.b.x.b(p0.I);
                RelativeLayout relativeLayout5 = p0.w;
                View view4 = (View) pairC.second;
                RelativeLayout.LayoutParams layoutParams4 = j;
                if (view4 != null) {
                    relativeLayout5.addView(view4, layoutParams4);
                }
                ((com.facebook.ads.internal.view.f.b) pairC.second).c();
                break;
        }
    }

    static com.facebook.ads.internal.view.i.a safedk_s_e_d8ec1e71790a9a7040fdecd9773a3f66(s p0) {
        return p0.B;
    }

    static com.facebook.ads.internal.x.a safedk_s_f_154dfe03d5850dd7da0056b46aff2ca3(s p0) {
        return p0.r;
    }

    static AtomicBoolean safedk_s_g_6926d84a15c0c8d847b79dbcc4174240(s p0) {
        return p0.z;
    }

    static void safedk_s_h_085efa02a8b701ff4ebb116cbc93c20c(s p0) {
        p0.b();
    }

    static com.facebook.ads.internal.view.i.c.d safedk_s_i_fb357100053fc39c4f144ec83e430559(s p0) {
        return p0.E;
    }

    static com.facebook.ads.internal.w.b.w safedk_s_j_48f3d26fc6277cb80d815c5068a8cc7d(s p0) {
        return p0.t;
    }

    static com.facebook.ads.internal.adapters.b.q safedk_s_k_f3b49ccbe8bd6e2aba84c3c28c5fe3b4(s p0) {
        return p0.p;
    }

    static com.facebook.ads.internal.s.c safedk_s_l_f4b38cf489d31e6daf344c9bbeb4aaec(s p0) {
        return p0.q;
    }

    static com.facebook.ads.internal.view.i.c.j safedk_s_m_e86edb02bbe2d1328afa56b3bce53e8b(s p0) {
        return p0.H;
    }

    static i safedk_s_n_51c42e8b6b5cd49a9f8dd6e2be8efb6f(s p0) {
        return p0.I;
    }

    private void safedk_s_setUpContentLayoutForVideo_657a4590e18fd78f978605b36cf11120(int p0) {
        this.w.removeAllViews();
        RelativeLayout relativeLayout = this.w;
        com.facebook.ads.internal.view.i.a aVar = this.B;
        RelativeLayout.LayoutParams layoutParams = j;
        if (aVar != null) {
            relativeLayout.addView(aVar, layoutParams);
        }
        if (this.D != null) {
            com.facebook.ads.internal.w.b.x.a((View) this.D);
            this.D.a(p0);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(12);
            this.D.setPadding(d, d, d, d);
            RelativeLayout relativeLayout2 = this.w;
            com.facebook.ads.internal.view.g.a aVar2 = this.D;
            if (aVar2 != null) {
                relativeLayout2.addView(aVar2, layoutParams2);
            }
        }
        if (this.H != null) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(f, f);
            layoutParams3.addRule(10);
            layoutParams3.addRule(11);
            this.H.setPadding(d, d, d, d);
            RelativeLayout relativeLayout3 = this.w;
            com.facebook.ads.internal.view.i.c.j jVar = this.H;
            if (jVar != null) {
                relativeLayout3.addView(jVar, layoutParams3);
            }
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(h, h);
        layoutParams4.addRule(10);
        layoutParams4.addRule(11);
        layoutParams4.setMargins(b, b + g, b, c);
        RelativeLayout relativeLayout4 = this.w;
        com.facebook.ads.internal.view.i.c.f fVar = this.x;
        if (fVar != null) {
            relativeLayout4.addView(fVar, layoutParams4);
        }
        b();
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        RelativeLayout relativeLayout5 = this.w;
        com.facebook.ads.internal.view.i.c.o oVar = this.u;
        if (oVar != null) {
            relativeLayout5.addView(oVar, layoutParams5);
        }
    }

    private void setUpContentLayoutForVideo(int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->setUpContentLayoutForVideo(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->setUpContentLayoutForVideo(I)V");
            safedk_s_setUpContentLayoutForVideo_657a4590e18fd78f978605b36cf11120(i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->setUpContentLayoutForVideo(I)V");
        }
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a()V");
            safedk_s_a_7804d283da325d56d7254fe27aa59d00();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_s_a_01c16a0268f454e2384ba20553c34374(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a(Landroid/os/Bundle;)V");
            safedk_s_a_1e2c6d88bbbc1ebf02ca489f03d7c822(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->a_(Z)V");
            safedk_s_a__3531b6b2ae129299d8832926906d1872(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->b(Z)V");
            safedk_s_b_b818019efd2d559ec1efa7f95e594ad4(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->b(Z)V");
        }
    }

    public int getCurrentPosition() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->getCurrentPosition()I");
        int iSafedk_s_getCurrentPosition_a0b31c9e697429fdb042528dc9e65554 = safedk_s_getCurrentPosition_a0b31c9e697429fdb042528dc9e65554();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->getCurrentPosition()I");
        return iSafedk_s_getCurrentPosition_a0b31c9e697429fdb042528dc9e65554;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_s_onConfigurationChanged_cb064a6cdbe62b764f85dd43691b2d46(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->onDestroy()V");
            safedk_s_onDestroy_f8c199f28f14d1b034ea201320e3f6c0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->onDestroy()V");
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_s_onInterceptTouchEvent_7edc587ed0818c86a40a41f2ff6cb823 = safedk_s_onInterceptTouchEvent_7edc587ed0818c86a40a41f2ff6cb823(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_s_onInterceptTouchEvent_7edc587ed0818c86a40a41f2ff6cb823;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_s_a_01c16a0268f454e2384ba20553c34374(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        if (this.B == null || this.C == null) {
            return;
        }
        this.O = new WeakReference<>(p2);
        if (this.B != null) {
            this.B.d();
            this.B.a(new com.facebook.ads.internal.view.i.c.k(this.A));
            this.B.a(this.x);
            this.B.a(this.u);
            this.F = new com.facebook.ads.internal.view.i.c.l(this.A, true);
            this.G = new View(this.A);
            this.G.setLayoutParams(j);
            com.facebook.ads.internal.w.b.x.a(this.G, -1509949440);
            com.facebook.ads.internal.view.i.c.d dVar = new com.facebook.ads.internal.view.i.c.d(this.G, com.facebook.ads.internal.view.i.c.d.a.c, true);
            com.facebook.ads.internal.view.i.a aVar = this.B;
            View view = this.G;
            if (view != null) {
                aVar.addView(view);
            }
            this.B.a(dVar);
            com.facebook.ads.internal.view.i.c.d dVar2 = new com.facebook.ads.internal.view.i.c.d(this.F, com.facebook.ads.internal.view.i.c.d.a.c, true);
            this.B.a(this.F);
            this.B.a(dVar2);
            this.D = new com.facebook.ads.internal.view.g.a(this.A, e, this.y, this.q, this.C, this.L.b() == com.facebook.ads.internal.view.g.c.a.d, this.L.b() == com.facebook.ads.internal.view.g.c.a.d, this.r, this.t);
            this.D.setInfo(this.p);
            this.E = new com.facebook.ads.internal.view.i.c.d(this.D, com.facebook.ads.internal.view.i.c.d.a.c, true);
            this.B.a(this.E);
            if (this.L.a() && this.p.j().c() > 0) {
                this.H = new com.facebook.ads.internal.view.i.c.j(this.A, this.p.j().c(), -12286980);
                this.H.setButtonMode(com.facebook.ads.internal.view.i.c.j.a.b);
                this.H.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.s.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (s.m(s.this) == null || !s.m(s.this).a() || s.m(s.this).getSkipSeconds() == 0 || s.e(s.this) == null) {
                            return;
                        }
                        s.e(s.this).f();
                    }
                });
                this.B.a(this.H);
            } else if (!this.L.a()) {
                this.I = new i(this.A, this.C, com.facebook.ads.internal.r.a.K(this.A) ? i.a.b : i.a.a);
                this.I.a(this.p.f(), this.p.a(), this.p.j().c());
                if (this.p.j().c() <= 0) {
                    this.I.b();
                }
                if (this.L.b() != com.facebook.ads.internal.view.g.c.a.d) {
                    this.I.c();
                }
                this.I.setToolbarListener(new i.b() { // from class: com.facebook.ads.internal.view.s.9
                    @Override // com.facebook.ads.internal.view.i.b
                    public void a() {
                        if (s.j(s.this).a(s.this.getContext())) {
                            HashMap map = new HashMap();
                            s.f(s.this).a(map);
                            map.put("touch", com.facebook.ads.internal.w.b.k.a(s.j(s.this).e()));
                            s.l(s.this).i(s.k(s.this).a(), map);
                            return;
                        }
                        if (!s.a(s.this) && s.e(s.this) != null) {
                            s.a(s.this, true);
                            s.e(s.this).f();
                        } else {
                            if (!s.a(s.this) || s.b(s.this) == null) {
                                return;
                            }
                            s.b(s.this).a(com.facebook.ads.internal.view.i.b.aa.c.a());
                        }
                    }
                });
                this.B.a(this.I);
            }
        }
        p2.addBackButtonInterceptor(this.k);
        this.B.setVideoURI(!TextUtils.isEmpty(this.p.j().b()) ? this.p.j().b() : this.p.j().a());
        setUpContentLayoutForVideo(p2.getResources().getConfiguration().orientation);
        RelativeLayout relativeLayout = this.w;
        RelativeLayout.LayoutParams layoutParams = j;
        if (relativeLayout != null) {
            addView(relativeLayout, layoutParams);
        }
        if (this.I != null) {
            com.facebook.ads.internal.w.b.x.a((View) this.I);
            this.I.a(this.y, true);
            if (com.facebook.ads.internal.f.a.a(getContext(), true)) {
                this.I.a(this.p.f(), this.p.a());
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, g);
            i iVar = this.I;
            if (iVar != null) {
                addView(iVar, layoutParams2);
            }
        }
        setLayoutParams(j);
        this.C.a(this);
    }

    public void safedk_s_a_1e2c6d88bbbc1ebf02ca489f03d7c822(Bundle p0) {
    }

    public void safedk_s_a_7804d283da325d56d7254fe27aa59d00() {
        if (this.B != null) {
            this.B.g();
            this.B.l();
        }
        if (this.r != null) {
            this.r.c();
        }
    }

    public void safedk_s_a__3531b6b2ae129299d8832926906d1872(boolean p0) {
        if (this.B == null || this.B.m()) {
            return;
        }
        this.J = this.B.getVideoStartReason();
        this.N = p0;
        this.B.a(false);
    }

    public void safedk_s_b_b818019efd2d559ec1efa7f95e594ad4(boolean p0) {
        if (this.B == null || this.B.n() || this.B.getState() == com.facebook.ads.internal.view.i.d.d.g || this.J == null) {
            return;
        }
        if (!this.N || p0) {
            this.B.a(this.J);
        }
    }

    public int safedk_s_getCurrentPosition_a0b31c9e697429fdb042528dc9e65554() {
        if (this.B != null) {
            return this.B.getCurrentPositionInMillis();
        }
        return 0;
    }

    public void safedk_s_onConfigurationChanged_cb064a6cdbe62b764f85dd43691b2d46(Configuration p0) {
        if (this.D != null) {
            this.D.a(p0.orientation);
        }
    }

    public void safedk_s_onDestroy_f8c199f28f14d1b034ea201320e3f6c0() {
        a();
        if (this.B != null) {
            this.B.getEventBus().b(this.l, this.m, this.n, this.o);
        }
        if (!TextUtils.isEmpty(this.p.a())) {
            HashMap map = new HashMap();
            this.r.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.t.e()));
            this.q.l(this.p.a(), map);
        }
        if (this.I != null) {
            this.I.setToolbarListener(null);
        }
        if (this.K != null && this.O.get() != null) {
            this.O.get().setRequestedOrientation(this.K.intValue());
        }
        this.v.a();
        this.B = null;
        this.L.e();
        this.H = null;
        this.D = null;
        this.E = null;
        this.C = null;
        this.A = null;
        this.u.a();
    }

    public boolean safedk_s_onInterceptTouchEvent_7edc587ed0818c86a40a41f2ff6cb823(MotionEvent p0) {
        this.t.a(p0, this, this);
        return super.onInterceptTouchEvent(p0);
    }

    @VisibleForTesting
    void safedk_s_setEndCardController_9301b4591c3257352f8a27f7826c4501(com.facebook.ads.internal.view.g.c p0) {
        this.L = p0;
    }

    public void safedk_s_setListener_14e55936655ce99c352c9ffc60b8dfb1(a.InterfaceC0055a p0) {
    }

    @VisibleForTesting
    void setEndCardController(com.facebook.ads.internal.view.g.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->setEndCardController(Lcom/facebook/ads/internal/view/g/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->setEndCardController(Lcom/facebook/ads/internal/view/g/c;)V");
            safedk_s_setEndCardController_9301b4591c3257352f8a27f7826c4501(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->setEndCardController(Lcom/facebook/ads/internal/view/g/c;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/s;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/s;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
            safedk_s_setListener_14e55936655ce99c352c9ffc60b8dfb1(interfaceC0055a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/s;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        }
    }
}
