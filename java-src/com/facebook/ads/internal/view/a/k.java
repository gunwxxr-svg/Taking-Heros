package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class k extends c {
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private final ScrollView f;
    private final LinearLayout g;
    private final ImageView h;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;-><clinit>()V");
            safedk_k_clinit_d056c1ee8d098d6479904fb2bd00a835();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context, com.facebook.ads.internal.s.c cVar, String str, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, str, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k(Context p1, com.facebook.ads.internal.s.c p2, String p3, int p4, int p5, StartTimeStats p6) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/k;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V")) {
            return;
        }
        super(p1, p2, p3);
        this.h = new ImageView(getContext());
        this.h.setPadding(d, d, d, d);
        this.h.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e, e);
        layoutParams.gravity = 3;
        this.h.setLayoutParams(layoutParams);
        this.f = new ScrollView(getContext());
        this.f.setFillViewport(true);
        x.a((View) this.f, -218103809);
        this.g = new LinearLayout(getContext());
        this.g.setOrientation(1);
        this.g.setPadding(c, c, c, c);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        ScrollView scrollView = this.f;
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            scrollView.addView(linearLayout, layoutParams2);
        }
        ScrollView scrollView2 = this.f;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(p4, p5);
        if (scrollView2 != null) {
            addView(scrollView2, layoutParams3);
        }
    }

    static void safedk_k_clinit_d056c1ee8d098d6479904fb2bd00a835() {
        c = (int) (8.0f * x.b);
        d = (int) (10.0f * x.b);
        e = (int) (44.0f * x.b);
    }

    @Override // com.facebook.ads.internal.view.a.c
    void a(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_k_a_0d15272c34dc6722a6dc5125bd6479d5(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    void b(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_k_b_30b75395f8a6e4cc08bb840b57843d97(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;->c()V");
            safedk_k_c_5b918fa18124c390a1937f94670ddf1b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;->d()V");
            safedk_k_d_9a22da0626eb3787a7a8c87a9036f6be();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;->d()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/k;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/k;->e()Z");
        boolean zSafedk_k_e_c65e1ef294a473ae344a7ae939fa62e9 = safedk_k_e_c65e1ef294a473ae344a7ae939fa62e9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/k;->e()Z");
        return zSafedk_k_e_c65e1ef294a473ae344a7ae939fa62e9;
    }

    @Override // com.facebook.ads.internal.view.a.c, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    void safedk_k_a_0d15272c34dc6722a6dc5125bd6479d5(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        j jVar = new j(getContext(), p0, this.b, p1 == com.facebook.ads.internal.f.b.a.a ? com.facebook.ads.internal.w.c.b.k : com.facebook.ads.internal.w.c.b.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.h.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.m));
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.k.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.this.b.a();
            }
        });
        x.a((ViewGroup) this.g);
        this.f.fullScroll(33);
        this.g.removeAllViews();
        LinearLayout linearLayout = this.g;
        ImageView imageView = this.h;
        if (imageView != null) {
            linearLayout.addView(imageView);
        }
        LinearLayout linearLayout2 = this.g;
        if (jVar != null) {
            linearLayout2.addView(jVar, layoutParams);
        }
    }

    void safedk_k_b_30b75395f8a6e4cc08bb840b57843d97(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        String strB;
        com.facebook.ads.internal.w.c.b bVar;
        int i;
        this.h.setOnClickListener(null);
        if (p1 == com.facebook.ads.internal.f.b.a.a) {
            strB = com.facebook.ads.internal.f.a.j(getContext());
            bVar = com.facebook.ads.internal.w.c.b.k;
            i = -552389;
        } else {
            strB = com.facebook.ads.internal.f.a.b(getContext());
            bVar = com.facebook.ads.internal.w.c.b.j;
            i = -13272859;
        }
        a aVarA = new a.C0056a(getContext()).a(this.b).a(strB).b(com.facebook.ads.internal.f.a.k(getContext())).c(p0.b()).a(false).a(bVar).a(i).b(false).c(false).a();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        x.a((ViewGroup) this.g);
        this.f.fullScroll(33);
        this.g.removeAllViews();
        LinearLayout linearLayout = this.g;
        if (aVarA != null) {
            linearLayout.addView(aVarA, layoutParams);
        }
    }

    void safedk_k_c_5b918fa18124c390a1937f94670ddf1b() {
        x.c(this);
        x.b(this);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x00bf  */
    void safedk_k_d_9a22da0626eb3787a7a8c87a9036f6be() {
        this.h.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.q));
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.this.b.a();
            }
        });
        final f fVar = new f(getContext());
        fVar.a(com.facebook.ads.internal.f.a.b(getContext()), com.facebook.ads.internal.w.c.b.j);
        fVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.k.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.a();
                k.this.b.a(com.facebook.ads.internal.f.b.a.b);
            }
        });
        final f fVar2 = new f(getContext());
        fVar2.a(com.facebook.ads.internal.f.a.e(getContext()), com.facebook.ads.internal.w.c.b.k);
        fVar2.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.k.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar2.a();
                k.this.b.a(com.facebook.ads.internal.f.b.a.a);
            }
        });
        final f fVar3 = new f(getContext());
        fVar3.a(com.facebook.ads.internal.f.a.l(getContext()), com.facebook.ads.internal.w.c.b.f);
        fVar3.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.k.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar3.a();
                k.this.b.d();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(c, c, c, c);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, 0);
        layoutParams2.gravity = 17;
        layoutParams2.weight = 1.0f;
        x.a((ViewGroup) this.g);
        this.g.removeAllViews();
        LinearLayout linearLayout2 = this.g;
        ImageView imageView = this.h;
        if (imageView != null) {
            linearLayout2.addView(imageView);
        }
        LinearLayout linearLayout3 = this.g;
        if (linearLayout != null) {
            linearLayout3.addView(linearLayout, layoutParams2);
            if (fVar != null) {
                linearLayout.addView(fVar, layoutParams);
                if (fVar2 != null) {
                    linearLayout.addView(fVar2, layoutParams);
                    if (fVar3 == null) {
                        return;
                    }
                }
            } else {
                linearLayout.addView(fVar2, layoutParams);
                if (fVar3 == null) {
                    return;
                }
            }
        } else {
            linearLayout.addView(fVar, layoutParams);
            if (fVar2 != null) {
                linearLayout.addView(fVar2, layoutParams);
                if (fVar3 == null) {
                    return;
                }
            }
        }
        linearLayout.addView(fVar3, layoutParams);
    }

    boolean safedk_k_e_c65e1ef294a473ae344a7ae939fa62e9() {
        return true;
    }
}
