package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends FrameLayout {
    boolean a;
    protected final e b;
    private final com.facebook.ads.internal.s.c c;
    private final String d;

    @Nullable
    private final com.facebook.ads.internal.view.a e;

    @Nullable
    private final com.facebook.ads.internal.view.a.InterfaceC0055a f;

    @Nullable
    private b g;
    private int h;
    private com.facebook.ads.internal.f.b i;
    private com.facebook.ads.internal.f.b.a j;
    private com.facebook.ads.internal.f.c k;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, com.facebook.ads.internal.s.c cVar, String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, com.facebook.ads.internal.s.c cVar, String str, @Nullable com.facebook.ads.internal.view.a aVar, @Nullable com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, str, aVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, com.facebook.ads.internal.s.c p2, String p3, com.facebook.ads.internal.view.a p4, com.facebook.ads.internal.view.a.InterfaceC0055a p5, StartTimeStats p6) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1);
        this.h = 0;
        this.j = com.facebook.ads.internal.f.b.a.c;
        this.k = null;
        this.b = new e() { // from class: com.facebook.ads.internal.view.a.c.1
            @Override // com.facebook.ads.internal.view.a.e
            public void a() {
                if (c.a(c.this) == null) {
                    a(false);
                    return;
                }
                c.b(c.this);
                if (c.a(c.this).e() == null) {
                    c.c(c.this);
                } else {
                    c.a(c.this, c.a(c.this).e());
                }
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void a(com.facebook.ads.internal.f.b.a aVar) {
                c.d(c.this);
                c.a(c.this, aVar);
                c.a(c.this, c.e(c.this) == com.facebook.ads.internal.f.b.a.b ? com.facebook.ads.internal.f.a.d(c.this.getContext()) : com.facebook.ads.internal.f.a.g(c.this.getContext()));
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void a(com.facebook.ads.internal.f.c cVar) {
                c.d(c.this);
                c.f(c.this).a(cVar.a());
                if (!cVar.d().isEmpty()) {
                    c.a(c.this, cVar);
                    return;
                }
                c.b(c.this, cVar);
                if (c.g(c.this) != null) {
                    c.g(c.this).a(cVar, c.e(c.this));
                }
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void a(boolean z) {
                c.this.c();
                if (c.h(c.this) != null) {
                    c.h(c.this).b(true);
                }
                if (c.g(c.this) != null) {
                    c.g(c.this).a(z);
                }
                if (z) {
                    return;
                }
                c.i(c.this);
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void b() {
                if (c.j(c.this) != null) {
                    c.j(c.this).a("com.facebook.ads.adreporting.FINISH_AD_REPORTING_FLOW");
                }
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void c() {
                if (!TextUtils.isEmpty(com.facebook.ads.internal.f.a.n(c.this.getContext()))) {
                    com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), c.this.getContext(), Uri.parse(com.facebook.ads.internal.f.a.n(c.this.getContext())), c.k(c.this));
                }
                c.f(c.this).c();
            }

            @Override // com.facebook.ads.internal.view.a.e
            public void d() {
                c.this.c();
                if (c.h(c.this) != null) {
                    c.h(c.this).b(true);
                }
                if (!TextUtils.isEmpty(com.facebook.ads.internal.f.a.m(c.this.getContext()))) {
                    com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), c.this.getContext(), Uri.parse(com.facebook.ads.internal.f.a.m(c.this.getContext())), c.k(c.this));
                }
                c.f(c.this).b();
                c.i(c.this);
            }
        };
        this.c = p2;
        this.e = p4;
        this.f = p5;
        this.d = p3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private c(Context p1, com.facebook.ads.internal.s.c p2, String p3, StartTimeStats p4) {
        this(p1, p2, p3, null, null);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/c;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V")) {
            this(p1, p2, p3, null, null);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.f.b.a a(c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/b$a;)Lcom/facebook/ads/internal/f/b$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.f.b.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/f/b$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/b$a;)Lcom/facebook/ads/internal/f/b$a;");
        com.facebook.ads.internal.f.b.a aVarSafedk_c_a_d583a5360aaa0c2642138bfea490c3da = safedk_c_a_d583a5360aaa0c2642138bfea490c3da(cVar, aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/b$a;)Lcom/facebook/ads/internal/f/b$a;");
        return aVarSafedk_c_a_d583a5360aaa0c2642138bfea490c3da;
    }

    static /* synthetic */ com.facebook.ads.internal.f.c a(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/c;");
        com.facebook.ads.internal.f.c cVarSafedk_c_a_4033729541304efd660051de7b62ae06 = safedk_c_a_4033729541304efd660051de7b62ae06(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/c;");
        return cVarSafedk_c_a_4033729541304efd660051de7b62ae06;
    }

    static /* synthetic */ void a(c cVar, com.facebook.ads.internal.f.c cVar2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
            safedk_c_a_7e13df90972174201d7ea6b38c8270b2(cVar, cVar2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->a(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
        }
    }

    static /* synthetic */ int b(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;)I");
        int iSafedk_c_b_0f781697832f31d158611666a7a05063 = safedk_c_b_0f781697832f31d158611666a7a05063(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;)I");
        return iSafedk_c_b_0f781697832f31d158611666a7a05063;
    }

    static /* synthetic */ void b(c cVar, com.facebook.ads.internal.f.c cVar2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
            safedk_c_b_c1548cf4ad142550bfa6dd2e2c93e45e(cVar, cVar2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->b(Lcom/facebook/ads/internal/view/a/c;Lcom/facebook/ads/internal/f/c;)V");
        }
    }

    static /* synthetic */ void c(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->c(Lcom/facebook/ads/internal/view/a/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->c(Lcom/facebook/ads/internal/view/a/c;)V");
            safedk_c_c_9a8f7404ae2f5397b4bc366ba26f7923(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->c(Lcom/facebook/ads/internal/view/a/c;)V");
        }
    }

    static /* synthetic */ int d(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->d(Lcom/facebook/ads/internal/view/a/c;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->d(Lcom/facebook/ads/internal/view/a/c;)I");
        int iSafedk_c_d_df23b712e8a9254e4961b9c5be942829 = safedk_c_d_df23b712e8a9254e4961b9c5be942829(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->d(Lcom/facebook/ads/internal/view/a/c;)I");
        return iSafedk_c_d_df23b712e8a9254e4961b9c5be942829;
    }

    static /* synthetic */ com.facebook.ads.internal.f.b.a e(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->e(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.f.b.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/f/b$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->e(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b$a;");
        com.facebook.ads.internal.f.b.a aVarSafedk_c_e_ecb9421e28dc9936552f9829349f3b0c = safedk_c_e_ecb9421e28dc9936552f9829349f3b0c(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->e(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b$a;");
        return aVarSafedk_c_e_ecb9421e28dc9936552f9829349f3b0c;
    }

    static /* synthetic */ com.facebook.ads.internal.f.b f(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->f(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->f(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b;");
        com.facebook.ads.internal.f.b bVarSafedk_c_f_f957ee5136d9cdee936cb927fa0fc06d = safedk_c_f_f957ee5136d9cdee936cb927fa0fc06d(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->f(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/f/b;");
        return bVarSafedk_c_f_f957ee5136d9cdee936cb927fa0fc06d;
    }

    private void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->f()V");
            safedk_c_f_39521e97cfa2f22aec8f8cfb3a466be9();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->f()V");
        }
    }

    static /* synthetic */ b g(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->g(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->g(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a/b;");
        b bVarSafedk_c_g_6746211046734c1232d708ba32052763 = safedk_c_g_6746211046734c1232d708ba32052763(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->g(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a/b;");
        return bVarSafedk_c_g_6746211046734c1232d708ba32052763;
    }

    private void g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->g()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->g()V");
            safedk_c_g_ce46d36f69924b665d3b986d9bd77349();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->g()V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.a h(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->h(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->h(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a;");
        com.facebook.ads.internal.view.a aVarSafedk_c_h_a4e46ead79b2c8a438cc655b2654b441 = safedk_c_h_a4e46ead79b2c8a438cc655b2654b441(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->h(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a;");
        return aVarSafedk_c_h_a4e46ead79b2c8a438cc655b2654b441;
    }

    static /* synthetic */ void i(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->i(Lcom/facebook/ads/internal/view/a/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->i(Lcom/facebook/ads/internal/view/a/c;)V");
            safedk_c_i_ea7bd080c721b04fe5881122c15e4778(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->i(Lcom/facebook/ads/internal/view/a/c;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a j(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->j(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->j(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_c_j_eaa7c1f7a9a00fc73789e1ef6260fb42 = safedk_c_j_eaa7c1f7a9a00fc73789e1ef6260fb42(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->j(Lcom/facebook/ads/internal/view/a/c;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_c_j_eaa7c1f7a9a00fc73789e1ef6260fb42;
    }

    static /* synthetic */ String k(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->k(Lcom/facebook/ads/internal/view/a/c;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->k(Lcom/facebook/ads/internal/view/a/c;)Ljava/lang/String;");
        String strSafedk_c_k_cb1312d9b66fb9dcfe3b0d8b0efd6ada = safedk_c_k_cb1312d9b66fb9dcfe3b0d8b0efd6ada(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->k(Lcom/facebook/ads/internal/view/a/c;)Ljava/lang/String;");
        return strSafedk_c_k_cb1312d9b66fb9dcfe3b0d8b0efd6ada;
    }

    static com.facebook.ads.internal.f.c safedk_c_a_4033729541304efd660051de7b62ae06(c p0) {
        return p0.k;
    }

    static void safedk_c_a_7e13df90972174201d7ea6b38c8270b2(c p0, com.facebook.ads.internal.f.c p1) {
        p0.k = p1;
        p0.i.a(p0.j, p0.h);
        p0.a(p1, p0.j);
    }

    static com.facebook.ads.internal.f.b.a safedk_c_a_d583a5360aaa0c2642138bfea490c3da(c p0, com.facebook.ads.internal.f.b.a p1) {
        p0.j = p1;
        return p1;
    }

    static int safedk_c_b_0f781697832f31d158611666a7a05063(c p0) {
        int i = p0.h;
        p0.h = i - 1;
        return i;
    }

    static void safedk_c_b_c1548cf4ad142550bfa6dd2e2c93e45e(c p0, com.facebook.ads.internal.f.c p1) {
        p0.i.a(p0.j);
        p0.b(p1, p0.j);
        if (p0.e()) {
            p0.f();
        }
    }

    static void safedk_c_c_9a8f7404ae2f5397b4bc366ba26f7923(c p0) {
        p0.g();
    }

    static int safedk_c_d_df23b712e8a9254e4961b9c5be942829(c p0) {
        int i = p0.h;
        p0.h = i + 1;
        return i;
    }

    static com.facebook.ads.internal.f.b.a safedk_c_e_ecb9421e28dc9936552f9829349f3b0c(c p0) {
        return p0.j;
    }

    private void safedk_c_f_39521e97cfa2f22aec8f8cfb3a466be9() {
        if (this.i.e()) {
            this.c.n(this.d, this.i.d());
            this.i.f();
        }
    }

    static com.facebook.ads.internal.f.b safedk_c_f_f957ee5136d9cdee936cb927fa0fc06d(c p0) {
        return p0.i;
    }

    static b safedk_c_g_6746211046734c1232d708ba32052763(c p0) {
        return p0.g;
    }

    private void safedk_c_g_ce46d36f69924b665d3b986d9bd77349() {
        this.k = null;
        this.i.a();
        d();
    }

    static com.facebook.ads.internal.view.a safedk_c_h_a4e46ead79b2c8a438cc655b2654b441(c p0) {
        return p0.e;
    }

    static void safedk_c_i_ea7bd080c721b04fe5881122c15e4778(c p0) {
        p0.f();
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_c_j_eaa7c1f7a9a00fc73789e1ef6260fb42(c p0) {
        return p0.f;
    }

    static String safedk_c_k_cb1312d9b66fb9dcfe3b0d8b0efd6ada(c p0) {
        return p0.d;
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->a()V");
            safedk_c_a_3ea3d960c3243a99193a7f162235e79d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->a()V");
        }
    }

    abstract void a(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar);

    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->a(Z)V");
            safedk_c_a_d1f573ff84e535420957f516eaff6424(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->a(Z)V");
        }
    }

    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->b()V");
            safedk_c_b_5ec73c1ab1e3f3e0786b278b60e1d4c6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->b()V");
        }
    }

    abstract void b(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar);

    abstract void c();

    abstract void d();

    abstract boolean e();

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_c_a_3ea3d960c3243a99193a7f162235e79d() {
        this.i = new com.facebook.ads.internal.f.b();
        if (this.e != null) {
            this.e.a_(true);
        }
        g();
        if (this.g != null) {
            this.g.a();
        }
    }

    public void safedk_c_a_d1f573ff84e535420957f516eaff6424(boolean p0) {
        this.a = p0;
    }

    public void safedk_c_b_5ec73c1ab1e3f3e0786b278b60e1d4c6() {
        f();
    }

    public void safedk_c_setAdReportingFlowListener_8f19f1c417586abc2e3a6ca09f688c37(b p0) {
        this.g = p0;
    }

    public void setAdReportingFlowListener(@Nullable b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/c;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/c;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
            safedk_c_setAdReportingFlowListener_8f19f1c417586abc2e3a6ca09f688c37(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/c;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        }
    }
}
