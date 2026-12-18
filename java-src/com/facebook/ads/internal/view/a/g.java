package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class g extends c {
    private static final int c = 0;
    private final RelativeLayout d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;-><clinit>()V");
            safedk_g_clinit_a707106861ed5c38ee8857e3f87b4c82();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    g(Context context, com.facebook.ads.internal.s.c cVar, String str, com.facebook.ads.internal.view.a aVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, str, aVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g(Context p1, com.facebook.ads.internal.s.c p2, String p3, com.facebook.ads.internal.view.a p4, com.facebook.ads.internal.view.a.InterfaceC0055a p5, StartTimeStats p6) {
        super(p1, p2, p3, p4, p5);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/g;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Lcom/facebook/ads/internal/view/a;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1, p2, p3, p4, p5);
        this.d = new RelativeLayout(getContext());
        RelativeLayout relativeLayout = this.d;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (relativeLayout != null) {
            addView(relativeLayout, layoutParams);
        }
        x.a((View) this.d, -1728053248);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                g.this.b.a(false);
            }
        });
    }

    private static RelativeLayout.LayoutParams b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->b(Z)Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->b(Z)Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_g_b_8d025e30ec908c0f458602d6ee293c08 = safedk_g_b_8d025e30ec908c0f458602d6ee293c08(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->b(Z)Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_g_b_8d025e30ec908c0f458602d6ee293c08;
    }

    private void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->f()V");
            safedk_g_f_4cbb44a87c2d6a71cce61134f5ec7077();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->f()V");
        }
    }

    private static RelativeLayout.LayoutParams safedk_g_b_8d025e30ec908c0f458602d6ee293c08(boolean p0) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, p0 ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    static void safedk_g_clinit_a707106861ed5c38ee8857e3f87b4c82() {
        c = (int) (8.0f * x.b);
    }

    private void safedk_g_f_4cbb44a87c2d6a71cce61134f5ec7077() {
        if (Build.VERSION.SDK_INT < 21) {
            x.a((ViewGroup) this);
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
        x.a(this, transitionSet);
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void a(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_g_a_5a6a81b754237c42b5d91dceb3d3a8d2(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void b(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_g_b_a61d243034a718c7f1e41b7815301f4d(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->c()V");
            safedk_g_c_871dd44ce14bb3fce40e9ef30f5806dd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->d()V");
            safedk_g_d_b28aa8c45e89e018cea5a40bf5dfc777();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->d()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/g;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/g;->e()Z");
        boolean zSafedk_g_e_c9fe11983653eb923cde39fde849c54f = safedk_g_e_c9fe11983653eb923cde39fde849c54f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/g;->e()Z");
        return zSafedk_g_e_c9fe11983653eb923cde39fde849c54f;
    }

    @Override // com.facebook.ads.internal.view.a.c, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_g_a_5a6a81b754237c42b5d91dceb3d3a8d2(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        boolean z = p1 == com.facebook.ads.internal.f.b.a.a;
        j jVar = new j(getContext(), p0, this.b, z ? com.facebook.ads.internal.f.a.e(getContext()) : com.facebook.ads.internal.f.a.b(getContext()), z ? com.facebook.ads.internal.w.c.b.k : com.facebook.ads.internal.w.c.b.j);
        jVar.setClickable(true);
        x.a((View) jVar, -1);
        jVar.setPadding(c * 2, c, c * 2, c);
        f();
        this.d.removeAllViews();
        RelativeLayout relativeLayout = this.d;
        RelativeLayout.LayoutParams layoutParamsB = b(false);
        if (jVar != null) {
            relativeLayout.addView(jVar, layoutParamsB);
        }
    }

    public void safedk_g_b_a61d243034a718c7f1e41b7815301f4d(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        if (p1 == com.facebook.ads.internal.f.b.a.c) {
            return;
        }
        boolean z = p1 == com.facebook.ads.internal.f.b.a.a;
        a aVarA = new a.C0056a(getContext()).a(this.b).a(z ? com.facebook.ads.internal.f.a.j(getContext()) : com.facebook.ads.internal.f.a.i(getContext())).b(com.facebook.ads.internal.f.a.k(getContext())).c(p0.b()).a(z ? com.facebook.ads.internal.w.c.b.k : com.facebook.ads.internal.w.c.b.j).a(z ? -552389 : -13272859).d(this.a).a();
        x.a((View) aVarA, -1);
        x.a((ViewGroup) this);
        this.d.removeAllViews();
        RelativeLayout relativeLayout = this.d;
        RelativeLayout.LayoutParams layoutParamsB = b(true);
        if (aVarA != null) {
            relativeLayout.addView(aVarA, layoutParamsB);
        }
    }

    public void safedk_g_c_871dd44ce14bb3fce40e9ef30f5806dd() {
        x.c(this);
        this.d.removeAllViews();
        x.b(this);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00cb  */
    public void safedk_g_d_b28aa8c45e89e018cea5a40bf5dfc777() {
        com.facebook.ads.internal.f.c cVarD = com.facebook.ads.internal.f.a.d(getContext());
        i iVar = new i(getContext());
        iVar.a(com.facebook.ads.internal.w.c.b.j, com.facebook.ads.internal.f.a.b(getContext()), com.facebook.ads.internal.f.a.c(getContext()));
        iVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.g.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                g.this.b.a(com.facebook.ads.internal.f.b.a.b);
            }
        });
        com.facebook.ads.internal.f.c cVarG = com.facebook.ads.internal.f.a.g(getContext());
        i iVar2 = new i(getContext());
        iVar2.a(com.facebook.ads.internal.w.c.b.k, com.facebook.ads.internal.f.a.e(getContext()), com.facebook.ads.internal.f.a.f(getContext()));
        iVar2.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.g.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                g.this.b.a(com.facebook.ads.internal.f.b.a.a);
            }
        });
        i iVar3 = new i(getContext());
        iVar3.a(com.facebook.ads.internal.w.c.b.f, com.facebook.ads.internal.f.a.l(getContext()), "");
        iVar3.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.g.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                g.this.b.d();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(c * 2, c, c * 2, c);
        x.a((View) linearLayout, -1);
        if (!cVarD.d().isEmpty() && iVar != null) {
            linearLayout.addView(iVar, layoutParams);
        }
        if (cVarG.d().isEmpty() || iVar2 == null) {
            linearLayout.addView(iVar3, layoutParams);
        } else {
            linearLayout.addView(iVar2, layoutParams);
            if (iVar3 != null) {
                linearLayout.addView(iVar3, layoutParams);
            }
        }
        f();
        this.d.removeAllViews();
        RelativeLayout relativeLayout = this.d;
        RelativeLayout.LayoutParams layoutParamsB = b(false);
        if (linearLayout != null) {
            relativeLayout.addView(linearLayout, layoutParamsB);
        }
    }

    boolean safedk_g_e_c9fe11983653eb923cde39fde849c54f() {
        return false;
    }
}
