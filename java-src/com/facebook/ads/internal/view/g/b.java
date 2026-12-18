package com.facebook.ads.internal.view.g;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.v4.view.animation.FastOutLinearInInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.adapters.b.q;
import com.facebook.ads.internal.view.component.g;
import com.facebook.ads.internal.view.component.k;
import com.facebook.ads.internal.view.i.c.l;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class b extends g {
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private q g;
    private final com.facebook.ads.internal.s.c h;
    private final com.facebook.ads.internal.x.a i;
    private final w j;
    private final Map<String, String> k;
    private RelativeLayout l;
    private k m;
    private ImageView n;
    private l o;
    private ObjectAnimator p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;

    @Nullable
    private com.facebook.ads.internal.f.c v;

    @Nullable
    private com.facebook.ads.internal.f.b.a w;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;-><clinit>()V");
            safedk_b_clinit_bd98882a0d190af3896411642609ab13();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, q qVar, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.x.a aVar, w wVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/q;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, qVar, cVar, aVar, wVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/q;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, q p2, com.facebook.ads.internal.s.c p3, com.facebook.ads.internal.x.a p4, w p5, com.facebook.ads.internal.view.a.InterfaceC0055a p6, StartTimeStats p7) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/q;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/g/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/q;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1);
        this.k = new HashMap();
        this.t = false;
        this.g = p2;
        this.h = p3;
        this.i = p4;
        this.j = p5;
        this.n = new com.facebook.ads.internal.view.component.f(p1);
        this.o = new l(p1, true);
        this.o.setClickable(false);
        this.n.setScaleType(ImageView.ScaleType.CENTER_CROP);
        View view = this.n;
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (view != null) {
            addView(view, layoutParams);
        }
        new com.facebook.ads.internal.view.c.d(this.n).a().a(new com.facebook.ads.internal.view.c.e() { // from class: com.facebook.ads.internal.view.g.b.1
            @Override // com.facebook.ads.internal.view.c.e
            public void a(boolean z) {
                b.a(b.this, z);
                b.a(b.this);
            }
        }).a(this.g.j().g());
        String strA = p2.a();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setPadding(d, d, d, d);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (relativeLayout != null) {
            addView(relativeLayout);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -872415232});
        gradientDrawable.setCornerRadius(0.0f);
        x.a(relativeLayout, gradientDrawable);
        this.l = new RelativeLayout(getContext());
        x.a((View) this.l);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(12);
        View view2 = this.l;
        if (view2 != null) {
            relativeLayout.addView(view2, layoutParams2);
        }
        this.m = new k(getContext(), strA, this.g.g().f(), p6);
        this.m.a(this.g.g().a(), true, 22, -1);
        this.m.b(this.g.g().d(), false, 14, -1);
        this.m.c(this.g.g().g(), false, 14, -1);
        this.m.d(this.g.g().e(), false, 14, -1);
        RelativeLayout relativeLayout2 = this.l;
        k kVar = this.m;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        if (kVar != null) {
            relativeLayout2.addView(kVar, layoutParams3);
        }
        com.facebook.ads.internal.view.component.f fVar = new com.facebook.ads.internal.view.component.f(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(b, b);
        layoutParams4.addRule(2, this.l.getId());
        fVar.setLayoutParams(layoutParams4);
        fVar.setFullCircleCorners(this.g.g().f().equals(com.facebook.ads.internal.adapters.b.e.a.b));
        if (fVar != null) {
            relativeLayout.addView(fVar);
        }
        new com.facebook.ads.internal.view.c.d(fVar).a(b, b).a(this.g.f().b());
        c(this.s);
    }

    static /* synthetic */ void a(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;)V");
            safedk_b_a_a68dc9fb4031794c124097d5f3bad5cf(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;)V");
        }
    }

    static /* synthetic */ boolean a(b bVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;Z)Z");
        boolean zSafedk_b_a_2937d2c764830c182d4a003f664f1c72 = safedk_b_a_2937d2c764830c182d4a003f664f1c72(bVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/view/g/b;Z)Z");
        return zSafedk_b_a_2937d2c764830c182d4a003f664f1c72;
    }

    private void b(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_b_b_ed371c7ee445c9075bb0941a45e9ee24(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    private void c(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->c(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->c(Z)V");
            safedk_b_c_11c28e3527dd068ce1d4918cbbea9cb7(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->c(Z)V");
        }
    }

    private void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->e()V");
            safedk_b_e_f87cbf6bf76dce20bde74f61ac30115a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->e()V");
        }
    }

    private View getAdHiddenViewTextOnly() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->getAdHiddenViewTextOnly()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->getAdHiddenViewTextOnly()Landroid/view/View;");
        View viewSafedk_b_getAdHiddenViewTextOnly_99e120d5fa57224e0c39569ae9c95675 = safedk_b_getAdHiddenViewTextOnly_99e120d5fa57224e0c39569ae9c95675();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->getAdHiddenViewTextOnly()Landroid/view/View;");
        return viewSafedk_b_getAdHiddenViewTextOnly_99e120d5fa57224e0c39569ae9c95675;
    }

    static boolean safedk_b_a_2937d2c764830c182d4a003f664f1c72(b p0, boolean p1) {
        p0.r = p1;
        return p1;
    }

    static void safedk_b_a_a68dc9fb4031794c124097d5f3bad5cf(b p0) {
        p0.e();
    }

    private void safedk_b_b_ed371c7ee445c9075bb0941a45e9ee24(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        View adHiddenViewTextOnly;
        String strI;
        com.facebook.ads.internal.w.c.b bVar;
        int i;
        if (getWidth() >= f && getHeight() >= f) {
            if (p1 == com.facebook.ads.internal.f.b.a.a) {
                strI = com.facebook.ads.internal.f.a.j(getContext());
                bVar = com.facebook.ads.internal.w.c.b.k;
                i = -552389;
            } else {
                strI = com.facebook.ads.internal.f.a.i(getContext());
                bVar = com.facebook.ads.internal.w.c.b.j;
                i = -13272859;
            }
            adHiddenViewTextOnly = new com.facebook.ads.internal.view.a.a.C0056a(getContext()).a(strI).b(com.facebook.ads.internal.f.a.k(getContext())).c(p0.b()).a(false).a(bVar).a(i).b(false).c(false).e(false).a();
        } else {
            adHiddenViewTextOnly = getAdHiddenViewTextOnly();
        }
        x.a(adHiddenViewTextOnly, -1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        adHiddenViewTextOnly.setLayoutParams(layoutParams);
        removeAllViews();
        if (adHiddenViewTextOnly != null) {
            addView(adHiddenViewTextOnly);
        }
    }

    private void safedk_b_c_11c28e3527dd068ce1d4918cbbea9cb7(boolean p0) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(c, c);
        if (!p0) {
            layoutParams.rightMargin = e;
            layoutParams2.addRule(15);
            layoutParams2.addRule(11);
            RelativeLayout relativeLayout = this.l;
            l lVar = this.o;
            if (lVar != null) {
                relativeLayout.addView(lVar, layoutParams2);
                return;
            }
            return;
        }
        layoutParams.rightMargin = 0;
        layoutParams2.topMargin = d;
        layoutParams2.rightMargin = d;
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        View view = this.o;
        if (view != null) {
            addView(view, layoutParams2);
        }
    }

    static void safedk_b_clinit_bd98882a0d190af3896411642609ab13() {
        b = (int) (48.0f * x.b);
        c = (int) (40.0f * x.b);
        d = (int) (16.0f * x.b);
        e = (int) (56.0f * x.b);
        f = (int) (200.0f * x.b);
    }

    private void safedk_b_e_f87cbf6bf76dce20bde74f61ac30115a() {
        if (this.q && this.r) {
            this.i.a(this.k);
            this.k.put("touch", com.facebook.ads.internal.w.b.k.a(this.j.e()));
            this.k.put("is_cyoa", Boolean.TRUE.toString());
            this.h.o(this.g.a(), this.k);
        }
    }

    private View safedk_b_getAdHiddenViewTextOnly_99e120d5fa57224e0c39569ae9c95675() {
        TextView textView = new TextView(getContext());
        x.a(textView, true, 14);
        textView.setText(com.facebook.ads.internal.f.a.k(getContext()));
        textView.setGravity(17);
        return textView;
    }

    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(I)V");
            safedk_b_a_fe55395e287eef178589139db2ce7573(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(I)V");
        }
    }

    public void a(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_b_a_30312df19be4347a6b40d4a590a8d4b7(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(Z)V");
            safedk_b_a_8ba9c130694cdda3a26ab2454d06c2ac(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(Z)V");
        }
    }

    public void a(boolean z, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a(ZI)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a(ZI)V");
            safedk_b_a_75cefbabdaaa41f4c6cdc7d807626ed0(z, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a(ZI)V");
        }
    }

    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->a()Z");
        boolean zSafedk_b_a_95ff255c6fee5b06a889deff8933d53a = safedk_b_a_95ff255c6fee5b06a889deff8933d53a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->a()Z");
        return zSafedk_b_a_95ff255c6fee5b06a889deff8933d53a;
    }

    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->b()V");
            safedk_b_b_5e39aa7378097431cea770ac593caaeb();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->b()V");
        }
    }

    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->b(Z)V");
            safedk_b_b_bfaf1c3ee2ea175e1bc15ae7b1a49394(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->b(Z)V");
        }
    }

    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->c()V");
            safedk_b_c_e923079e937f3a9c5c631131d43cd712();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->c()V");
        }
    }

    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->d()V");
            safedk_b_d_448bad5975d00862f466fcfdfb50dfd0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->d()V");
        }
    }

    public q getAdDataBundle() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->getAdDataBundle()Lcom/facebook/ads/internal/adapters/b/q;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (q) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/adapters/b/q;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->getAdDataBundle()Lcom/facebook/ads/internal/adapters/b/q;");
        q qVarSafedk_b_getAdDataBundle_0f4c2e199cc3ad24293928d2aeda8a87 = safedk_b_getAdDataBundle_0f4c2e199cc3ad24293928d2aeda8a87();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->getAdDataBundle()Lcom/facebook/ads/internal/adapters/b/q;");
        return qVarSafedk_b_getAdDataBundle_0f4c2e199cc3ad24293928d2aeda8a87;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->onLayout(ZIIII)V");
        safedk_b_onLayout_597394264bc7555bee599c64e13bb23b(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->onLayout(ZIIII)V");
    }

    @Override // com.facebook.ads.internal.view.component.g, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_b_a_30312df19be4347a6b40d4a590a8d4b7(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        this.t = true;
        this.v = p0;
        this.w = p1;
        b(p0, p1);
    }

    public void safedk_b_a_75cefbabdaaa41f4c6cdc7d807626ed0(boolean p0, int p1) {
        if (this.p != null) {
            this.p.cancel();
        }
        float f2 = p0 ? 1.01f : 0.99f;
        float f3 = p0 ? 0.99f : 1.01f;
        this.p = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("scaleX", f2, f3), PropertyValuesHolder.ofFloat("scaleY", f2, f3));
        this.p.setInterpolator(new FastOutLinearInInterpolator());
        this.p.setDuration(p1);
        this.p.setRepeatCount(-1);
        this.p.setRepeatMode(2);
        this.p.start();
        this.u = false;
    }

    public void safedk_b_a_8ba9c130694cdda3a26ab2454d06c2ac(boolean p0) {
        this.m.a(p0);
    }

    public boolean safedk_b_a_95ff255c6fee5b06a889deff8933d53a() {
        return this.t;
    }

    public void safedk_b_a_fe55395e287eef178589139db2ce7573(int p0) {
        this.k.put("ad_intro_position", String.valueOf(p0));
    }

    public void safedk_b_b_5e39aa7378097431cea770ac593caaeb() {
        if (this.p == null || this.u) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.p.pause();
        } else {
            this.p.cancel();
        }
    }

    public void safedk_b_b_bfaf1c3ee2ea175e1bc15ae7b1a49394(boolean p0) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
        layoutParams.width = p0 ? -1 : 0;
        layoutParams.height = p0 ? 0 : -1;
    }

    public void safedk_b_c_e923079e937f3a9c5c631131d43cd712() {
        if (this.p == null || this.u) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.p.resume();
        } else {
            this.p.start();
        }
    }

    public void safedk_b_d_448bad5975d00862f466fcfdfb50dfd0() {
        if (this.p != null) {
            this.p.cancel();
        }
        this.u = true;
    }

    public q safedk_b_getAdDataBundle_0f4c2e199cc3ad24293928d2aeda8a87() {
        return this.g;
    }

    protected void safedk_b_onLayout_597394264bc7555bee599c64e13bb23b(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        if (p0 && a()) {
            removeAllViews();
            b(this.v, this.w);
        }
    }

    public void safedk_b_setAdReportingFlowListener_39cd1c315813a6aac54c9826a819f212(com.facebook.ads.internal.view.a.b p0) {
        this.m.setAdReportingFlowListener(p0);
    }

    public void safedk_b_setShouldPlayButtonOnTop_e7c0e9cb1a1491702cbe6b7b6eef9b9b(boolean p0) {
        if (p0 != this.s) {
            this.s = p0;
            x.b(this.o);
            c(this.s);
        }
    }

    public void safedk_b_setViewability_5ebc75b97551c5f7aa258e40bcfbaef6(boolean p0) {
        this.q = p0;
        e();
    }

    public void setAdReportingFlowListener(com.facebook.ads.internal.view.a.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
            safedk_b_setAdReportingFlowListener_39cd1c315813a6aac54c9826a819f212(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        }
    }

    public void setShouldPlayButtonOnTop(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->setShouldPlayButtonOnTop(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->setShouldPlayButtonOnTop(Z)V");
            safedk_b_setShouldPlayButtonOnTop_e7c0e9cb1a1491702cbe6b7b6eef9b9b(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->setShouldPlayButtonOnTop(Z)V");
        }
    }

    public void setViewability(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/b;->setViewability(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/b;->setViewability(Z)V");
            safedk_b_setViewability_5ebc75b97551c5f7aa258e40bcfbaef6(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/b;->setViewability(Z)V");
        }
    }
}
