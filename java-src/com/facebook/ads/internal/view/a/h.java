package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class h extends c {
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private final LinearLayout f;
    private final ImageView g;
    private final HorizontalScrollView h;
    private final LinearLayout i;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;-><clinit>()V");
            safedk_h_clinit_c077816e77bda0ae892583366f898623();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, com.facebook.ads.internal.s.c cVar, String str, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, str, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private h(Context p1, com.facebook.ads.internal.s.c p2, String p3, int p4, int p5, StartTimeStats p6) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;II)V")) {
            return;
        }
        super(p1, p2, p3);
        this.g = new ImageView(getContext());
        this.g.setPadding(d, d, d, d);
        this.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.g.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e, e);
        layoutParams.gravity = 16;
        this.i = new LinearLayout(getContext());
        this.i.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        this.h = new HorizontalScrollView(getContext());
        this.h.setHorizontalScrollBarEnabled(false);
        this.h.setLayoutParams(layoutParams2);
        HorizontalScrollView horizontalScrollView = this.h;
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            horizontalScrollView.addView(linearLayout, layoutParams2);
        }
        this.f = new LinearLayout(getContext());
        this.f.setOrientation(0);
        x.a((View) this.f, -218103809);
        this.f.setMotionEventSplittingEnabled(false);
        LinearLayout linearLayout2 = this.f;
        ImageView imageView = this.g;
        if (imageView != null) {
            linearLayout2.addView(imageView, layoutParams);
        }
        LinearLayout linearLayout3 = this.f;
        HorizontalScrollView horizontalScrollView2 = this.h;
        if (horizontalScrollView2 != null) {
            linearLayout3.addView(horizontalScrollView2, layoutParams2);
        }
        LinearLayout linearLayout4 = this.f;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(p4, p5);
        if (linearLayout4 != null) {
            addView(linearLayout4, layoutParams3);
        }
    }

    static void safedk_h_clinit_c077816e77bda0ae892583366f898623() {
        c = (int) (4.0f * x.b);
        d = (int) (10.0f * x.b);
        e = (int) (44.0f * x.b);
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void a(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_h_a_440784eb8a22e7a00dabc84c88fd73d3(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;->a(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void b(com.facebook.ads.internal.f.c cVar, com.facebook.ads.internal.f.b.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
            safedk_h_b_7c3e7e47f07d6b8bb0e4f556f25e0be6(cVar, aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;->b(Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/f/b$a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;->c()V");
            safedk_h_c_20297b7d78284858f894421defcfe51c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;->c()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;->d()V");
            safedk_h_d_fb3409bc6a88b35c3b22963fbb0ee6a2();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;->d()V");
        }
    }

    @Override // com.facebook.ads.internal.view.a.c
    boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/h;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/h;->e()Z");
        boolean zSafedk_h_e_28df77cb8341a12d45024354addf8c35 = safedk_h_e_28df77cb8341a12d45024354addf8c35();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/h;->e()Z");
        return zSafedk_h_e_28df77cb8341a12d45024354addf8c35;
    }

    @Override // com.facebook.ads.internal.view.a.c, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_h_a_440784eb8a22e7a00dabc84c88fd73d3(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        x.a((ViewGroup) this.f);
        this.g.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.m));
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.b.a();
            }
        });
        this.i.removeAllViews();
        this.h.fullScroll(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, c, c, c);
        for (final com.facebook.ads.internal.f.c cVar : p0.d()) {
            final f fVar = new f(getContext());
            fVar.a(cVar.b(), null);
            fVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    fVar.a();
                    h.this.b.a(cVar);
                }
            });
            LinearLayout linearLayout = this.i;
            if (fVar != null) {
                linearLayout.addView(fVar, layoutParams);
            }
        }
    }

    public void safedk_h_b_7c3e7e47f07d6b8bb0e4f556f25e0be6(com.facebook.ads.internal.f.c p0, com.facebook.ads.internal.f.b.a p1) {
        this.g.setOnClickListener(null);
        TextView textView = new TextView(getContext());
        x.a(textView, true, 14);
        textView.setText(com.facebook.ads.internal.f.a.k(getContext()));
        textView.setGravity(17);
        x.a((ViewGroup) this.f);
        this.f.removeAllViews();
        LinearLayout linearLayout = this.f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        if (textView != null) {
            linearLayout.addView(textView, layoutParams);
        }
        textView.setClickable(true);
    }

    void safedk_h_c_20297b7d78284858f894421defcfe51c() {
        x.c(this);
        x.b(this);
    }

    public void safedk_h_d_fb3409bc6a88b35c3b22963fbb0ee6a2() {
        this.g.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.q));
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.b.a();
            }
        });
        final f fVar = new f(getContext());
        fVar.a(com.facebook.ads.internal.f.a.b(getContext()), com.facebook.ads.internal.w.c.b.j);
        fVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.a();
                h.this.b.a(com.facebook.ads.internal.f.b.a.b);
            }
        });
        final f fVar2 = new f(getContext());
        fVar2.a(com.facebook.ads.internal.f.a.e(getContext()), com.facebook.ads.internal.w.c.b.k);
        fVar2.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar2.a();
                h.this.b.a(com.facebook.ads.internal.f.b.a.a);
            }
        });
        final f fVar3 = new f(getContext());
        fVar3.a(com.facebook.ads.internal.f.a.l(getContext()), com.facebook.ads.internal.w.c.b.f);
        fVar3.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.h.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar3.a();
                h.this.b.d();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, c, c, c);
        x.a((ViewGroup) this.f);
        this.i.removeAllViews();
        LinearLayout linearLayout = this.i;
        if (fVar != null) {
            linearLayout.addView(fVar, layoutParams);
        }
        LinearLayout linearLayout2 = this.i;
        if (fVar2 != null) {
            linearLayout2.addView(fVar2, layoutParams);
        }
        LinearLayout linearLayout3 = this.i;
        if (fVar3 != null) {
            linearLayout3.addView(fVar3, layoutParams);
        }
    }

    boolean safedk_h_e_28df77cb8341a12d45024354addf8c35() {
        return true;
    }
}
