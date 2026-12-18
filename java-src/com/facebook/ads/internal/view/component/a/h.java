package com.facebook.ads.internal.view.component.a;

import android.R;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.ads.internal.view.u;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class h extends l {
    private static final int a = 0;
    private final o b;

    @Nullable
    private final m c;
    private final FrameLayout d;
    private final com.facebook.ads.internal.s.c e;
    private final String f;
    private final com.facebook.ads.internal.x.a g;
    private final w h;
    private final String i;
    private final com.facebook.ads.internal.view.b.f j;
    private final com.facebook.ads.internal.view.i.c.f k;
    private final int l;
    private boolean m;
    private boolean n;
    private WeakReference<u> o;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;-><clinit>()V");
            safedk_h_clinit_4f009592e2e53e63d0f043dd29367165();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(e eVar, com.facebook.ads.internal.adapters.b.h hVar, int i, int i2, com.facebook.ads.internal.a.i iVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/a/i;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, i, i2, iVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/a/i;Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private h(e p1, com.facebook.ads.internal.adapters.b.h p2, int p3, int p4, final com.facebook.ads.internal.a.i p5, boolean p6, StartTimeStats p7) {
        super(p1.a());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/a/i;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/h;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;IILcom/facebook/ads/internal/a/i;Z)V")) {
            return;
        }
        super(p1.a());
        this.m = true;
        this.e = p1.b();
        this.k = (com.facebook.ads.internal.view.i.c.f) p1.i();
        this.g = p1.e();
        this.f = p1.g().c();
        this.h = p1.f();
        this.i = p1.g().a().d();
        this.l = p1.k();
        x.a((View) this, 0);
        LinearLayout linearLayout = new LinearLayout(p1.a());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        if (linearLayout != null) {
            addView(linearLayout, layoutParams);
        }
        com.facebook.ads.internal.view.i iVar = new com.facebook.ads.internal.view.i(p1.a(), p1.c(), com.facebook.ads.internal.view.i.a.a);
        iVar.setCloseButtonStyle(com.facebook.ads.internal.view.i.a.c);
        iVar.a(p1.g().a(), p1.g().c(), 0);
        iVar.a(p2, true);
        iVar.b(false);
        iVar.setToolbarListener(new com.facebook.ads.internal.view.i.b() { // from class: com.facebook.ads.internal.view.component.a.h.1
            @Override // com.facebook.ads.internal.view.i.b
            public void a() {
                if (h.a(h.this).get() != null) {
                    ((u) h.a(h.this).get()).a();
                    if (h.b(h.this).getVisibility() != 0) {
                        HashMap map = new HashMap();
                        h.c(h.this).a(map);
                        map.put("touch", com.facebook.ads.internal.w.b.k.a(h.d(h.this).e()));
                        h.f(h.this).r(h.e(h.this), map);
                    }
                }
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        this.d = new FrameLayout(p1.a());
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            linearLayout.addView(frameLayout, layoutParams2);
        }
        x.a((View) this.d, -433903825);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        if (p1.k() == 1) {
            FrameLayout frameLayout2 = this.d;
            if (iVar != null) {
                frameLayout2.addView(iVar, layoutParams3);
            }
            this.d.setVisibility(4);
        }
        final FrameLayout frameLayout3 = new FrameLayout(p1.a());
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, a);
        final com.facebook.ads.internal.view.b.b bVar = new com.facebook.ads.internal.view.b.b(p1.a(), null, R.attr.progressBarStyleHorizontal);
        if (bVar != null) {
            frameLayout3.addView(bVar, layoutParams2);
        }
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1);
        this.j = new com.facebook.ads.internal.view.b.f(p1.a(), new com.facebook.ads.internal.view.b.f.a() { // from class: com.facebook.ads.internal.view.component.a.h.2
            @Override // com.facebook.ads.internal.view.b.f.a
            public void a(int i) {
                if (h.g(h.this)) {
                    bVar.setProgress(i);
                }
            }

            @Override // com.facebook.ads.internal.view.b.f.a
            public void a(String str) {
                h.a(h.this, true);
                frameLayout3.setVisibility(0);
            }

            @Override // com.facebook.ads.internal.view.b.f.a
            public void b(String str) {
            }

            @Override // com.facebook.ads.internal.view.b.f.a
            public void c(String str) {
                bVar.setProgress(100);
                h.a(h.this, false);
                frameLayout3.setVisibility(8);
            }
        });
        com.facebook.ads.internal.view.b.f fVar = this.j;
        if (frameLayout3 != null) {
            fVar.addView(frameLayout3, layoutParams4);
        }
        com.facebook.ads.internal.view.b.f fVar2 = this.j;
        if (fVar2 != null) {
            linearLayout.addView(fVar2, layoutParams5);
        }
        layoutParams.gravity = 17;
        this.b = new o(p1, p2, p3, p4, new com.facebook.ads.internal.view.component.a.InterfaceC0060a() { // from class: com.facebook.ads.internal.view.component.a.h.3
            @Override // com.facebook.ads.internal.view.component.a.InterfaceC0060a
            public void a() {
                h.a(h.this, p5);
            }
        });
        this.c = this.b.a.getSwipeUpCtaButton();
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.setMargins(0, p1.k() != 1 ? 0 : com.facebook.ads.internal.view.i.a, 0, 0);
        View view = this.b;
        if (view != null) {
            addView(view, layoutParams6);
        }
        if (p6) {
            a(p5);
        }
    }

    static /* synthetic */ WeakReference a(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_h_a_a29951a9959152a38240da0944d3ac92 = safedk_h_a_a29951a9959152a38240da0944d3ac92(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_h_a_a29951a9959152a38240da0944d3ac92;
    }

    private void a(com.facebook.ads.internal.a.i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/a/i;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/a/i;)V");
            safedk_h_a_e845c3c3009c1f7c245ef667e0527f82(iVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/a/i;)V");
        }
    }

    static /* synthetic */ void a(h hVar, com.facebook.ads.internal.a.i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Lcom/facebook/ads/internal/a/i;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Lcom/facebook/ads/internal/a/i;)V");
            safedk_h_a_8c08652b9c0754396786d8f80d96cd82(hVar, iVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Lcom/facebook/ads/internal/a/i;)V");
        }
    }

    private boolean a(MotionEvent motionEvent, @Nullable View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;Landroid/view/View;)Z");
        boolean zSafedk_h_a_32c46bb3a16d80e010cf4fd293ef6867 = safedk_h_a_32c46bb3a16d80e010cf4fd293ef6867(motionEvent, view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;Landroid/view/View;)Z");
        return zSafedk_h_a_32c46bb3a16d80e010cf4fd293ef6867;
    }

    static /* synthetic */ boolean a(h hVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Z)Z");
        boolean zSafedk_h_a_9ca0edbd43ab6a7fb90b630e96f01613 = safedk_h_a_9ca0edbd43ab6a7fb90b630e96f01613(hVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/view/component/a/h;Z)Z");
        return zSafedk_h_a_9ca0edbd43ab6a7fb90b630e96f01613;
    }

    static /* synthetic */ o b(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->b(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/view/component/a/o;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (o) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a/o;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->b(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/view/component/a/o;");
        o oVarSafedk_h_b_6912883b63af3d759e7423bcc39f508a = safedk_h_b_6912883b63af3d759e7423bcc39f508a(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->b(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/view/component/a/o;");
        return oVarSafedk_h_b_6912883b63af3d759e7423bcc39f508a;
    }

    static /* synthetic */ com.facebook.ads.internal.x.a c(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->c(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->c(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_h_c_f6031c7c5d5069958d20c9273ef0ac4b = safedk_h_c_f6031c7c5d5069958d20c9273ef0ac4b(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->c(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_h_c_f6031c7c5d5069958d20c9273ef0ac4b;
    }

    static /* synthetic */ w d(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->d(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->d(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_h_d_3903aa2c1e9b3a386c23c7361862e0eb = safedk_h_d_3903aa2c1e9b3a386c23c7361862e0eb(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->d(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_h_d_3903aa2c1e9b3a386c23c7361862e0eb;
    }

    static /* synthetic */ String e(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->e(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->e(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/String;");
        String strSafedk_h_e_3a46ae22059f190e43f2106670aad0cc = safedk_h_e_3a46ae22059f190e43f2106670aad0cc(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->e(Lcom/facebook/ads/internal/view/component/a/h;)Ljava/lang/String;");
        return strSafedk_h_e_3a46ae22059f190e43f2106670aad0cc;
    }

    static /* synthetic */ com.facebook.ads.internal.s.c f(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->f(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->f(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_h_f_307379ea904e9f25a76539871579ab09 = safedk_h_f_307379ea904e9f25a76539871579ab09(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->f(Lcom/facebook/ads/internal/view/component/a/h;)Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_h_f_307379ea904e9f25a76539871579ab09;
    }

    static /* synthetic */ boolean g(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->g(Lcom/facebook/ads/internal/view/component/a/h;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->g(Lcom/facebook/ads/internal/view/component/a/h;)Z");
        boolean zSafedk_h_g_f6b8b7f4b7dfb7d153addb92b6eb1d12 = safedk_h_g_f6b8b7f4b7dfb7d153addb92b6eb1d12(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->g(Lcom/facebook/ads/internal/view/component/a/h;)Z");
        return zSafedk_h_g_f6b8b7f4b7dfb7d153addb92b6eb1d12;
    }

    private boolean safedk_h_a_32c46bb3a16d80e010cf4fd293ef6867(MotionEvent p0, View p1) {
        if (p1 == null) {
            return false;
        }
        int[] iArr = new int[2];
        p1.getLocationOnScreen(iArr);
        return ((p0.getX() > ((float) iArr[0]) ? 1 : (p0.getX() == ((float) iArr[0]) ? 0 : -1)) >= 0 && (p0.getX() > ((float) (iArr[0] + p1.getWidth())) ? 1 : (p0.getX() == ((float) (iArr[0] + p1.getWidth())) ? 0 : -1)) <= 0) && ((p0.getY() > ((float) iArr[1]) ? 1 : (p0.getY() == ((float) iArr[1]) ? 0 : -1)) >= 0 && (p0.getY() > ((float) (iArr[1] + p1.getHeight())) ? 1 : (p0.getY() == ((float) (iArr[1] + p1.getHeight())) ? 0 : -1)) <= 0) && (this.b.getVisibility() == 0);
    }

    static void safedk_h_a_8c08652b9c0754396786d8f80d96cd82(h p0, com.facebook.ads.internal.a.i p1) {
        p0.a(p1);
    }

    static boolean safedk_h_a_9ca0edbd43ab6a7fb90b630e96f01613(h p0, boolean p1) {
        p0.m = p1;
        return p1;
    }

    static WeakReference safedk_h_a_a29951a9959152a38240da0944d3ac92(h p0) {
        return p0.o;
    }

    private void safedk_h_a_e845c3c3009c1f7c245ef667e0527f82(com.facebook.ads.internal.a.i p0) {
        if (this.b.getVisibility() == 0) {
            HashMap map = new HashMap();
            this.g.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.h.e()));
            p0.a(map);
            this.b.setVisibility(4);
            FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(this.j, p0.c().toString());
            p0.a();
        }
    }

    static o safedk_h_b_6912883b63af3d759e7423bcc39f508a(h p0) {
        return p0.b;
    }

    static com.facebook.ads.internal.x.a safedk_h_c_f6031c7c5d5069958d20c9273ef0ac4b(h p0) {
        return p0.g;
    }

    static void safedk_h_clinit_4f009592e2e53e63d0f043dd29367165() {
        a = (int) (x.b * 4.0f);
    }

    static w safedk_h_d_3903aa2c1e9b3a386c23c7361862e0eb(h p0) {
        return p0.h;
    }

    static String safedk_h_e_3a46ae22059f190e43f2106670aad0cc(h p0) {
        return p0.f;
    }

    static com.facebook.ads.internal.s.c safedk_h_f_307379ea904e9f25a76539871579ab09(h p0) {
        return p0.e;
    }

    static boolean safedk_h_g_f6b8b7f4b7dfb7d153addb92b6eb1d12(h p0) {
        return p0.m;
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a()V");
            safedk_h_a_4376db6e3bc2f548487448ffe6ec792d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void a(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;)V");
            safedk_h_a_d8b25228302351c6719c3a150d83852d(motionEvent);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Landroid/view/MotionEvent;)V");
        }
    }

    public void a(com.facebook.ads.internal.adapters.b.l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/adapters/b/l;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/adapters/b/l;)V");
            safedk_h_a_5cef9458c26a59297f90fca87b52f55b(lVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->a(Lcom/facebook/ads/internal/adapters/b/l;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->b()V");
            safedk_h_b_1017fd841cdffdd312d598d5b44b158f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public boolean c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->c()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->c()Z");
        boolean zSafedk_h_c_830aa7c316d807e9590c15397d3b4131 = safedk_h_c_830aa7c316d807e9590c15397d3b4131();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->c()Z");
        return zSafedk_h_c_830aa7c316d807e9590c15397d3b4131;
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public boolean d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->d()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->d()Z");
        boolean zSafedk_h_d_fcaa53d32859dd8fd3f76617d3c9688a = safedk_h_d_fcaa53d32859dd8fd3f76617d3c9688a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->d()Z");
        return zSafedk_h_d_fcaa53d32859dd8fd3f76617d3c9688a;
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->e()V");
            safedk_h_e_cfa207a6ae5e501d50b7ffe95a41d810();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->e()V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->f()V");
            safedk_h_f_b11761b321320d359f937757821a025a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->f()V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.l
    public void g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->g()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->g()V");
            safedk_h_g_be2e35c712a90beaebfbe7c4eb318f0d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->g()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->onAttachedToWindow()V");
        safedk_h_onAttachedToWindow_00b718b4b9c5a420babadc2c80dc3983();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->onAttachedToWindow()V");
    }

    @Override // com.facebook.ads.internal.view.component.a.l, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_h_onTouchEvent_1d9d6bc3d41762883140f7c2dcdeb913 = safedk_h_onTouchEvent_1d9d6bc3d41762883140f7c2dcdeb913(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_h_onTouchEvent_1d9d6bc3d41762883140f7c2dcdeb913;
    }

    public void safedk_h_a_4376db6e3bc2f548487448ffe6ec792d() {
        if (this.b.getVisibility() == 0) {
            if (this.c != null) {
                this.c.performClick();
            }
            HashMap map = new HashMap();
            this.g.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.h.e()));
            this.e.q(this.f, map);
        }
        this.d.setVisibility(0);
        ((u) getParent()).b();
    }

    public void safedk_h_a_5cef9458c26a59297f90fca87b52f55b(com.facebook.ads.internal.adapters.b.l p0) {
        this.b.a(p0.a().b(), p0.a().c(), this.i, false, false);
    }

    public void safedk_h_a_d8b25228302351c6719c3a150d83852d(MotionEvent p0) {
        boolean zA = a(p0, this.k);
        if (!zA) {
            this.h.a(p0, this, this);
        }
        if (p0.getAction() == 0) {
            this.n = a(p0, this.c);
            return;
        }
        if (p0.getAction() == 1) {
            if (zA) {
                this.k.performClick();
                return;
            }
            if (this.c != null && a(p0, this.c) && this.n) {
                this.c.performClick();
                return;
            }
            HashMap map = new HashMap();
            this.g.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.h.e()));
            this.e.d(this.f, map);
        }
    }

    public void safedk_h_b_1017fd841cdffdd312d598d5b44b158f() {
        this.d.setVisibility(4);
    }

    public boolean safedk_h_c_830aa7c316d807e9590c15397d3b4131() {
        if (this.l != 1 || this.o.get() == null) {
            if (this.l != 2 || !this.j.canGoBack()) {
                return false;
            }
            this.j.goBack();
            return true;
        }
        if (this.o.get().c()) {
            return false;
        }
        if (this.j.canGoBack()) {
            this.j.goBack();
        } else if (this.o.get() != null) {
            this.o.get().a();
        }
        return true;
    }

    public boolean safedk_h_d_fcaa53d32859dd8fd3f76617d3c9688a() {
        return this.b.getVisibility() != 0;
    }

    public void safedk_h_e_cfa207a6ae5e501d50b7ffe95a41d810() {
        this.j.onPause();
    }

    public void safedk_h_f_b11761b321320d359f937757821a025a() {
        this.j.onResume();
    }

    public void safedk_h_g_be2e35c712a90beaebfbe7c4eb318f0d() {
        this.j.destroy();
    }

    protected void safedk_h_onAttachedToWindow_00b718b4b9c5a420babadc2c80dc3983() {
        super.onAttachedToWindow();
        if (getParent() instanceof u) {
            this.o = new WeakReference<>((u) getParent());
        }
    }

    public boolean safedk_h_onTouchEvent_1d9d6bc3d41762883140f7c2dcdeb913(MotionEvent p0) {
        a(p0);
        return super.onTouchEvent(p0);
    }
}
